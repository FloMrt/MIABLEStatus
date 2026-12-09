package com.dquid.cobolibrary;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.util.Log;
import com.dquid.cobolibrary.interfaces.CoboHardwareModuleListener;
import com.dquid.cobolibrary.interfaces.CoboParserListener;
import com.dquid.sdk.core.DQError;
import com.dquid.sdk.core.DQUnit;
import java.util.ArrayList;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class CoboHardwareModule implements CoboParserListener {
    private static final String TAG = "CoboHardwareModule";
    private DQUnit connectingUnit;
    private CoboParser mCoboParser;
    private Context mContext;
    BluetoothDevice mDevice;
    private CoboHardwareModuleListener mListener;
    private Handler mListenerHandler;
    private HandlerThread mListenerHandlerThread;
    private CoboBtClassicService mCoboClassicService = null;
    private boolean mIsClassicServiceRunning = false;
    private final BroadcastReceiver mClassicUpdateReceiver = new BroadcastReceiver() { // from class: com.dquid.cobolibrary.CoboHardwareModule.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            action.hashCode();
            switch (action) {
                case "com.dquid.cobolibrary.ACTION_DATA_AVAILABLE":
                    if (CoboHardwareModule.this.mCoboParser != null) {
                        CoboHardwareModule.this.mCoboParser.appendData(intent.getByteArrayExtra("com.dquid.cobolibrary.EXTRA_DATA"));
                        break;
                    }
                    break;
                case "com.dquid.cobolibrary.ACTION_CLASSIC_AUTHORIZED":
                    CoboHardwareModule.this.mCoboParser = new CoboParser(CoboHardwareModule.this);
                    CoboHardwareModule.this.postToListener(new Runnable() { // from class: com.dquid.cobolibrary.CoboHardwareModule.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CoboHardwareModule.this.mListener.onCoboHardwareModuleConnection();
                        }
                    });
                    break;
                case "com.dquid.cobolibrary.CONNECTION_FAILED":
                    if (CoboHardwareModule.this.mCoboParser != null) {
                        CoboHardwareModule.this.mCoboParser.destroy();
                        CoboHardwareModule.this.mCoboParser = null;
                    }
                    CoboHardwareModule.this.mListener.onCoboHardwareModuleError(new DQError("Connection Failed"));
                    CoboHardwareModule.this.disconnect(true);
                    break;
                case "com.dquid.cobolibrary.ACTION_CLASSIC_DISCONNECTED":
                    if (CoboHardwareModule.this.mCoboParser != null) {
                        CoboHardwareModule.this.mCoboParser.destroy();
                        CoboHardwareModule.this.mCoboParser = null;
                    }
                    CoboHardwareModule.this.mListener.onCoboHardwareModuleDisconnection();
                    break;
            }
        }
    };
    private final ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.dquid.cobolibrary.CoboHardwareModule.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            CoboHardwareModule.this.mCoboClassicService = ((CoboBtClassicService.LocalBinder) iBinder).getService();
            if (Build.VERSION.SDK_INT >= 33) {
                CoboHardwareModule.this.mContext.registerReceiver(CoboHardwareModule.this.mClassicUpdateReceiver, CoboHardwareModule.makeClassicUpdateIntentFilter(), 2);
            } else {
                CoboHardwareModule.this.mContext.registerReceiver(CoboHardwareModule.this.mClassicUpdateReceiver, CoboHardwareModule.makeClassicUpdateIntentFilter());
            }
            CoboHardwareModule.this.mCoboClassicService.authenticateWithDevice(CoboHardwareModule.this.mDevice, CoboHardwareModule.this.connectingUnit);
            CoboHardwareModule.this.mIsClassicServiceRunning = true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CoboHardwareModule.this.mCoboClassicService = null;
            CoboHardwareModule.this.mIsClassicServiceRunning = false;
        }
    };

    public boolean connectToDevice(BluetoothDevice bluetoothDevice, DQUnit dQUnit) {
        Context context;
        if (bluetoothDevice == null || (context = this.mContext) == null) {
            return false;
        }
        this.connectingUnit = dQUnit;
        this.mDevice = bluetoothDevice;
        CoboBtClassicService coboBtClassicService = this.mCoboClassicService;
        if (coboBtClassicService == null) {
            boolean zBindService = context.bindService(new Intent(this.mContext, (Class<?>) CoboBtClassicService.class), this.mServiceConnection, 1);
            this.mIsClassicServiceRunning = zBindService;
            if (zBindService) {
                Log.d(TAG, "bindService true");
                return true;
            }
            Log.d(TAG, "bindService false");
            return false;
        }
        coboBtClassicService.authenticateWithDevice(bluetoothDevice, dQUnit);
        return true;
    }

    public CoboHardwareModule(Context context, CoboHardwareModuleListener coboHardwareModuleListener) {
        this.mContext = context;
        this.mListener = coboHardwareModuleListener;
        HandlerThread handlerThread = new HandlerThread("com.dquid.cobolibrary.CoboHardwareModule.mListenerHandlerThread");
        this.mListenerHandlerThread = handlerThread;
        handlerThread.start();
        this.mListenerHandler = new Handler(this.mListenerHandlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IntentFilter makeClassicUpdateIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(CoboBtClassicService.ACTION_CLASSIC_DISCONNECTED);
        intentFilter.addAction("com.dquid.cobolibrary.ACTION_DATA_AVAILABLE");
        intentFilter.addAction(CoboBtClassicService.ACTION_CLASSIC_AUTHORIZED);
        intentFilter.addAction(CoboBtClassicService.ACTION_CLASSIC_CONNECTION_FAILED);
        return intentFilter;
    }

    public boolean disconnect(boolean z) {
        CoboBtClassicService coboBtClassicService = this.mCoboClassicService;
        if (coboBtClassicService == null || !this.mIsClassicServiceRunning) {
            return false;
        }
        coboBtClassicService.disconnect();
        this.mContext.unbindService(this.mServiceConnection);
        this.mContext.stopService(new Intent(this.mContext, (Class<?>) CoboBtClassicService.class));
        this.mCoboClassicService = null;
        if (z) {
            return true;
        }
        this.mListener.onCoboHardwareModuleDisconnection();
        return true;
    }

    public boolean sendData(byte[] bArr) {
        Vector<byte[]> vectorCreatePacketForCustomDataOut;
        CoboBtClassicService coboBtClassicService;
        if (this.mCoboClassicService == null) {
            return false;
        }
        Log.i(TAG, "Sendata To Socket");
        new Vector();
        if (!CoboParser.isCustomDataOut(bArr)) {
            vectorCreatePacketForCustomDataOut = CoboParser.createPacketForData(bArr);
        } else {
            vectorCreatePacketForCustomDataOut = CoboParser.createPacketForCustomDataOut(bArr);
        }
        if (vectorCreatePacketForCustomDataOut == null || vectorCreatePacketForCustomDataOut.size() <= 0) {
            return false;
        }
        int i = 0;
        for (byte[] bArr2 : vectorCreatePacketForCustomDataOut) {
            StringBuilder sb = new StringBuilder(bArr2.length);
            for (byte b : bArr2) {
                sb.append(String.format("%02X ", Byte.valueOf(b)));
            }
            Log.d(TAG, "Notifying " + bArr2.length + " bytes: " + sb.toString());
            if (this.mIsClassicServiceRunning && (coboBtClassicService = this.mCoboClassicService) != null && !coboBtClassicService.sendNotification(bArr2, i, vectorCreatePacketForCustomDataOut.size())) {
                Log.e(TAG, "sendNotification returns false");
            }
            i++;
        }
        return true;
    }

    @Override // com.dquid.cobolibrary.interfaces.CoboParserListener
    public void onPacketReceived(final byte[] bArr) {
        postToListener(new Runnable() { // from class: com.dquid.cobolibrary.CoboHardwareModule.3
            @Override // java.lang.Runnable
            public void run() {
                CoboHardwareModule.this.mListener.onCoboHardwareModuleReceiveData(bArr);
            }
        });
    }

    @Override // com.dquid.cobolibrary.interfaces.CoboParserListener
    public void onCustomPacketReceived(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = {68, 81, 0, 48, (byte) (bArr.length + 3), 1, 10, (byte) bArr.length};
        for (int i = 0; i < 8; i++) {
            arrayList.add(Byte.valueOf(bArr2[i]));
        }
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
        }
        int iByteValue = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            iByteValue += ((Byte) arrayList.get(i2)).byteValue() & 255;
        }
        arrayList.add(Byte.valueOf((byte) (iByteValue & 255)));
        int size = arrayList.size();
        final byte[] bArr3 = new byte[size];
        for (int i3 = 0; i3 < size; i3++) {
            bArr3[i3] = ((Byte) arrayList.get(i3)).byteValue();
        }
        postToListener(new Runnable() { // from class: com.dquid.cobolibrary.CoboHardwareModule.4
            @Override // java.lang.Runnable
            public void run() {
                CoboHardwareModule.this.mListener.onCoboHardwareModuleReceiveData(bArr3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postToListener(Runnable runnable) {
        Handler handler = this.mListenerHandler;
        if (handler == null || this.mListener == null) {
            return;
        }
        handler.post(runnable);
    }
}
