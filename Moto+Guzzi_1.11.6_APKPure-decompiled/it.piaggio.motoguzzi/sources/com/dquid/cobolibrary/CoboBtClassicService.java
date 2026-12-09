package com.dquid.cobolibrary;

import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothSocket;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.util.Log;
import com.dquid.sdk.core.DQUnit;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public class CoboBtClassicService extends Service {
    public static final String ACTION_CLASSIC_AUTHORIZED = "com.dquid.cobolibrary.ACTION_CLASSIC_AUTHORIZED";
    public static final String ACTION_CLASSIC_CONNECTED = "com.dquid.cobolibrary.ACTION_CLASSIC_CONNECTED";
    public static final String ACTION_CLASSIC_CONNECTION_FAILED = "com.dquid.cobolibrary.CONNECTION_FAILED";
    public static final String ACTION_CLASSIC_DISCONNECTED = "com.dquid.cobolibrary.ACTION_CLASSIC_DISCONNECTED";
    public static final String ACTION_DATA_AVAILABLE = "com.dquid.cobolibrary.ACTION_DATA_AVAILABLE";
    public static final String EXTRA_DATA = "com.dquid.cobolibrary.EXTRA_DATA";
    public static final int STATE_CONNECTED = 2;
    public static final int STATE_CONNECTING = 1;
    public static final int STATE_DISCONNECTING = 3;
    public static final int STATE_NONE = 0;
    private static final String TAG = "CoboBtClassicService";
    private int AuthState;
    private DQUnit connectingUnit;
    private BluetoothAdapter mBluetoothAdapter;
    private String mBluetoothDeviceAddress;
    private BluetoothManager mBluetoothManager;
    private ConnectThread mConnectThread;
    private ConnectedThread mConnectedThread;
    private Handler mConnectionHandler;
    private Context mContext;
    private HandlerThread mHandlerThread;
    private byte[] mKey;
    private int mState;
    ConcurrentLinkedQueue<byte[]> mBtDataToSendQueue = new ConcurrentLinkedQueue<>();
    boolean waitForCompletePacketToSend = false;
    boolean waitForAck = false;
    private final BroadcastReceiver bluetoothTurnedOnOff = new BroadcastReceiver() { // from class: com.dquid.cobolibrary.CoboBtClassicService.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(intent.getAction()) || "android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED".equals(intent.getAction())) {
                CoboBtClassicService.this.disconnect();
                CoboBtClassicService.this.broadcastUpdate(CoboBtClassicService.ACTION_CLASSIC_DISCONNECTED);
            }
        }
    };
    private final IBinder mBinder = new LocalBinder();
    private Runnable mConnectionFailedRunnable = new Runnable() { // from class: com.dquid.cobolibrary.CoboBtClassicService.2
        @Override // java.lang.Runnable
        public void run() {
        }
    };

    private static int unsignedToBytes(int i) {
        return i & 255;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread("com.dquid.cobolibrary.CoboBtClassicService.mHandlerThread");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mConnectionHandler = new Handler(this.mHandlerThread.getLooper());
        this.mContext = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.bluetoothTurnedOnOff);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }

    private synchronized void setState(int i) {
        this.mState = i;
    }

    public void disconnect() {
        setState(3);
        ConnectedThread connectedThread = this.mConnectedThread;
        if (connectedThread != null) {
            if (connectedThread.isReading()) {
                this.mConnectedThread.stopReading();
            }
            this.mConnectedThread.cancel();
            this.mConnectedThread = null;
        }
    }

    public boolean authenticateWithDevice(BluetoothDevice bluetoothDevice, DQUnit dQUnit) {
        ConnectThread connectThread;
        if (this.mBluetoothAdapter == null && !initializeBluetooth()) {
            return false;
        }
        if (bluetoothDevice == null || bluetoothDevice.getAddress() == null) {
            Log.w(TAG, "BluetoothAdapter not initialized or wrong devices.");
            return false;
        }
        this.mKey = new byte[0];
        this.connectingUnit = dQUnit;
        if ((getState() == 1 || getState() == 2) && (connectThread = this.mConnectThread) != null) {
            connectThread.cancel();
            this.mConnectThread = null;
        }
        ConnectedThread connectedThread = this.mConnectedThread;
        if (connectedThread != null) {
            if (connectedThread.isReading()) {
                this.mConnectedThread.stopReading();
            }
            this.mConnectedThread.cancel();
            this.mConnectedThread = null;
        }
        Log.d(TAG, "Trying to create a new connection.");
        this.mConnectionHandler.postDelayed(this.mConnectionFailedRunnable, 100000L);
        ConnectThread connectThread2 = new ConnectThread(bluetoothDevice);
        this.mConnectThread = connectThread2;
        connectThread2.start();
        setState(1);
        return true;
    }

    private boolean initializeBluetooth() {
        if (!this.mContext.getPackageManager().hasSystemFeature("android.hardware.bluetooth")) {
            Log.e(TAG, "Bluetooth LE not supported.");
            return false;
        }
        if (this.mBluetoothManager == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) this.mContext.getSystemService("bluetooth");
            this.mBluetoothManager = bluetoothManager;
            if (bluetoothManager == null) {
                Log.e(TAG, "Unable to initialize BluetoothManager.");
                return false;
            }
        }
        BluetoothAdapter adapter = this.mBluetoothManager.getAdapter();
        this.mBluetoothAdapter = adapter;
        if (adapter == null) {
            Log.e(TAG, "Unable to obtain a BluetoothAdapter.");
            return false;
        }
        if (!adapter.isEnabled()) {
            Log.e(TAG, "Bluetooth not enabled.");
            return false;
        }
        Log.e(TAG, "Bluetooth initializeBluetooth.");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED");
        registerReceiver(this.bluetoothTurnedOnOff, intentFilter);
        return true;
    }

    public class LocalBinder extends Binder {
        public LocalBinder() {
        }

        CoboBtClassicService getService() {
            return CoboBtClassicService.this;
        }
    }

    public synchronized int getState() {
        return this.mState;
    }

    public synchronized void connected(BluetoothSocket bluetoothSocket) {
        ConnectThread connectThread;
        if ((getState() == 1 || getState() == 2) && (connectThread = this.mConnectThread) != null) {
            connectThread.cancel();
            this.mConnectThread = null;
        }
        ConnectedThread connectedThread = this.mConnectedThread;
        if (connectedThread != null) {
            if (connectedThread.isReading()) {
                this.mConnectedThread.stopReading();
            }
            this.mConnectedThread.cancel();
            this.mConnectedThread = null;
        }
        setState(2);
        broadcastUpdate(ACTION_CLASSIC_CONNECTED);
        Log.d(TAG, "Connection done");
        this.AuthState = 0;
        ConnectedThread connectedThread2 = new ConnectedThread(bluetoothSocket);
        this.mConnectedThread = connectedThread2;
        connectedThread2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectionFailed() {
        if (getState() == 3) {
            return;
        }
        ConnectedThread connectedThread = this.mConnectedThread;
        if (connectedThread != null) {
            if (connectedThread.isReading()) {
                this.mConnectedThread.stopReading();
            }
            this.mConnectedThread.cancel();
        }
        setState(0);
        broadcastUpdate(ACTION_CLASSIC_CONNECTION_FAILED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectionLost() {
        if (getState() == 3) {
            return;
        }
        ConnectedThread connectedThread = this.mConnectedThread;
        if (connectedThread != null) {
            if (connectedThread.isReading()) {
                this.mConnectedThread.stopReading();
            }
            this.mConnectedThread.cancel();
        }
        setState(0);
        broadcastUpdate(ACTION_CLASSIC_CONNECTION_FAILED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] generateKey(byte[] bArr) {
        return new byte[]{(byte) unsignedToBytes(bArr[1] ^ CoboUtils.MASK[0]), (byte) unsignedToBytes((bArr[0] ^ bArr[1]) & CoboUtils.MASK[1]), (byte) unsignedToBytes(~((bArr[3] ^ bArr[2]) & CoboUtils.MASK[2])), (byte) unsignedToBytes(bArr[2] ^ CoboUtils.MASK[3])};
    }

    public static BluetoothSocket createRfcommSocket(BluetoothDevice bluetoothDevice) {
        try {
            return (BluetoothSocket) bluetoothDevice.getClass().getMethod("createRfcommSocket", Integer.TYPE).invoke(bluetoothDevice, 1);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
            return null;
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public class ConnectThread extends Thread {
        private static final boolean D = false;
        private static final String TAG = "ConnectThread";
        private final BluetoothDevice mmDevice;
        private final BluetoothSocket mmSocket;

        public ConnectThread(BluetoothDevice bluetoothDevice) {
            Log.d(TAG, "create ConnectThread");
            this.mmDevice = bluetoothDevice;
            this.mmSocket = CoboBtClassicService.createRfcommSocket(bluetoothDevice);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Log.d(TAG, "ConnectThread run");
            CoboBtClassicService.this.mBluetoothAdapter.cancelDiscovery();
            if (this.mmSocket == null) {
                Log.d(TAG, "unable to connect to device, socket isn't created");
                CoboBtClassicService.this.connectionFailed();
                return;
            }
            try {
                Log.d(TAG, "mmSocket.connecting");
                this.mmSocket.connect();
                Log.d(TAG, "mmSocket.connect");
                synchronized (CoboBtClassicService.this) {
                    CoboBtClassicService.this.mConnectThread = null;
                }
                CoboBtClassicService.this.connected(this.mmSocket);
            } catch (IOException e) {
                try {
                    this.mmSocket.close();
                    Log.d(TAG, "mmSocket.close" + e.toString());
                } catch (IOException unused) {
                    Log.d(TAG, "mmSocket.exception");
                }
                CoboBtClassicService.this.connectionFailed();
            }
        }

        public void cancel() {
            BluetoothSocket bluetoothSocket = this.mmSocket;
            if (bluetoothSocket == null) {
                return;
            }
            try {
                bluetoothSocket.close();
            } catch (IOException unused) {
            }
        }
    }

    public boolean sendNotification(byte[] bArr, int i, int i2) {
        if (bArr == null || this.mConnectedThread == null) {
            return false;
        }
        this.mBtDataToSendQueue.add(bArr);
        this.waitForCompletePacketToSend = true;
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b : bArr) {
            sb.append(String.format("%02X ", Byte.valueOf(b)));
        }
        Log.d(TAG, "sendNotification " + bArr.length + " bytes: " + sb.toString());
        if (i >= i2 - 1) {
            Log.d(TAG, "sendFirstPacket ");
            ConnectedThread connectedThread = this.mConnectedThread;
            if (connectedThread != null) {
                connectedThread.writeQueueData();
            }
            this.waitForCompletePacketToSend = false;
        }
        return true;
    }

    public class ConnectedThread extends Thread {
        private static final boolean D = false;
        private static final String TAG = "ConnectedThread";
        private InputStream mmInStream;
        private OutputStream mmOutStream;
        private final BluetoothSocket mmSocket;
        private boolean reading = true;

        public ConnectedThread(BluetoothSocket bluetoothSocket) {
            InputStream inputStream;
            Log.d(TAG, TAG);
            this.mmSocket = bluetoothSocket;
            OutputStream outputStream = null;
            try {
                inputStream = bluetoothSocket.getInputStream();
                try {
                    outputStream = bluetoothSocket.getOutputStream();
                } catch (IOException unused) {
                }
            } catch (IOException unused2) {
                inputStream = null;
            }
            this.mmInStream = inputStream;
            this.mmOutStream = outputStream;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Log.d(TAG, "ConnectedThread run");
            byte[] bArr = new byte[127];
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(this.mmInStream));
            while (true) {
                try {
                    int i = dataInputStream.read(bArr);
                    if (i <= 0) {
                        return;
                    }
                    StringBuilder sb = new StringBuilder(i);
                    for (int i2 = 0; i2 < i; i2++) {
                        sb.append(String.format("%02X ", Byte.valueOf(bArr[i2])));
                    }
                    Log.d(TAG, "Received " + i + " bytes: " + sb.toString());
                    if (CoboBtClassicService.this.AuthState != 0 || bArr[0] != -1 || i != 16) {
                        if (CoboBtClassicService.this.AuthState != 1 || i != 16) {
                            if (CoboBtClassicService.this.AuthState == 2) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Received FirstByte - 0.0.17 version ");
                                sb2.append(String.format("%02X ", Byte.valueOf(bArr[0])));
                                Log.d(TAG, sb2.toString());
                                byte b = bArr[0];
                                if (b == -16) {
                                    CoboBtClassicService.this.waitForAck = false;
                                    Log.d(TAG, "TX1 ack " + Math.abs((int) bArr[1]) + "  Millisec: " + Long.valueOf(System.currentTimeMillis()).toString() + " Ack value: " + CoboBtClassicService.this.waitForAck);
                                    if (CoboBtClassicService.this.mBtDataToSendQueue.size() > 0 && !CoboBtClassicService.this.waitForCompletePacketToSend) {
                                        writeQueueData();
                                    }
                                } else if (b == -64) {
                                    Log.d(TAG, "Received Single Send");
                                    CoboBtClassicService.this.broadcastUpdate("com.dquid.cobolibrary.ACTION_DATA_AVAILABLE", Arrays.copyOfRange(bArr, 0, i));
                                    writeData(new byte[]{-16, (byte) i, 0}, i);
                                    Log.d(TAG, "TX2 ack " + Math.abs((int) bArr[1]));
                                } else if (b == -63) {
                                    Log.d(TAG, "Received Multiple Send start");
                                    CoboBtClassicService.this.broadcastUpdate("com.dquid.cobolibrary.ACTION_DATA_AVAILABLE", Arrays.copyOfRange(bArr, 0, i));
                                    writeData(new byte[]{-16, (byte) i, 0}, i);
                                } else if (b >= -48 && b <= -33) {
                                    Log.d(TAG, "Received Multiple Send sequence " + (15 & bArr[0]));
                                    CoboBtClassicService.this.broadcastUpdate("com.dquid.cobolibrary.ACTION_DATA_AVAILABLE", Arrays.copyOfRange(bArr, 0, i));
                                    writeData(new byte[]{-16, (byte) i, 0}, i);
                                } else if (b >= -32 && b <= -17) {
                                    Log.d(TAG, "Received Multiple Send end " + (15 & bArr[0]));
                                    CoboBtClassicService.this.broadcastUpdate("com.dquid.cobolibrary.ACTION_DATA_AVAILABLE", Arrays.copyOfRange(bArr, 0, i));
                                    writeData(new byte[]{-16, (byte) i, 0}, i);
                                } else {
                                    Log.d(TAG, "Received Custom data");
                                    CoboBtClassicService.this.broadcastUpdate("com.dquid.cobolibrary.ACTION_DATA_AVAILABLE", Arrays.copyOfRange(bArr, 0, i));
                                }
                            }
                        } else {
                            Log.d(TAG, "Auth success first");
                            if (bArr[0] == 0) {
                                CoboBtClassicService.this.AuthState = 2;
                                Log.d(TAG, "Auth success");
                                CoboBtClassicService.this.mConnectionHandler.removeCallbacks(CoboBtClassicService.this.mConnectionFailedRunnable);
                                CoboBtClassicService.this.broadcastUpdate(CoboBtClassicService.ACTION_CLASSIC_AUTHORIZED);
                            } else {
                                CoboBtClassicService.this.AuthState = 0;
                                Log.d(TAG, "Auth fail");
                            }
                        }
                    } else {
                        Log.d(TAG, "Received Auth request");
                        CoboBtClassicService coboBtClassicService = CoboBtClassicService.this;
                        coboBtClassicService.mKey = coboBtClassicService.generateKey(Arrays.copyOfRange(bArr, 6, 10));
                        byte b2 = CoboBtClassicService.this.mKey[3];
                        int i3 = bArr[6] + 255 + bArr[7] + bArr[8] + b2;
                        Log.d(TAG, "Checksum:" + i3);
                        byte[] bArr2 = {-1, 0, 0, 0, 0, 0, CoboBtClassicService.this.mKey[0], CoboBtClassicService.this.mKey[1], CoboBtClassicService.this.mKey[2], b2, 0, 0, 0, 0, 0, (byte) (i3 & 255)};
                        CoboBtClassicService.this.mBtDataToSendQueue.add(bArr2);
                        writeQueueDataNoAck();
                        CoboBtClassicService.this.AuthState = 1;
                    }
                } catch (IOException unused) {
                    CoboBtClassicService.this.connectionLost();
                    return;
                }
            }
        }

        public void stopReading() {
            this.reading = false;
            try {
                InputStream inputStream = this.mmInStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                OutputStream outputStream = this.mmOutStream;
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (IOException unused) {
            }
        }

        public boolean isReading() {
            return this.reading;
        }

        public void startReading() {
            BluetoothSocket bluetoothSocket = this.mmSocket;
            if (bluetoothSocket != null) {
                try {
                    this.mmInStream = bluetoothSocket.getInputStream();
                    this.mmOutStream = this.mmSocket.getOutputStream();
                } catch (IOException unused) {
                }
            }
            this.reading = false;
        }

        public void writeData(byte[] bArr, int i) {
            try {
                StringBuilder sb = new StringBuilder(bArr.length);
                for (byte b : bArr) {
                    sb.append(String.format("%02X ", Byte.valueOf(b)));
                }
                Log.d(TAG, "Sent " + bArr.length + " bytes: " + sb.toString());
                this.mmOutStream.write(bArr);
                this.mmOutStream.flush();
            } catch (IOException e) {
                Log.d(TAG, "Exception during write" + e.toString());
            }
        }

        public void writeQueueData() {
            Log.d(TAG, "writeQueueData: size: " + CoboBtClassicService.this.mBtDataToSendQueue.size() + "Ack value: " + CoboBtClassicService.this.waitForAck);
            if (CoboBtClassicService.this.mBtDataToSendQueue.size() <= 0) {
                return;
            }
            CoboBtClassicService.this.waitForAck = true;
            byte[] bArrPoll = CoboBtClassicService.this.mBtDataToSendQueue.poll();
            try {
                StringBuilder sb = new StringBuilder(bArrPoll.length);
                for (byte b : bArrPoll) {
                    sb.append(String.format("%02X ", Byte.valueOf(b)));
                }
                Log.d(TAG, "writeQueueData Sent " + bArrPoll.length + " bytes: " + sb.toString());
                this.mmOutStream.write(bArrPoll);
                this.mmOutStream.flush();
            } catch (IOException e) {
                CoboBtClassicService.this.waitForAck = false;
                Log.d(TAG, "Exception during write" + e.toString());
            }
        }

        public void writeQueueDataNoAck() {
            Log.d(TAG, "writeQueueData No Ack: size: " + CoboBtClassicService.this.mBtDataToSendQueue.size());
            if (CoboBtClassicService.this.mBtDataToSendQueue.size() <= 0) {
                return;
            }
            byte[] bArrPoll = CoboBtClassicService.this.mBtDataToSendQueue.poll();
            try {
                StringBuilder sb = new StringBuilder(bArrPoll.length);
                for (byte b : bArrPoll) {
                    sb.append(String.format("%02X ", Byte.valueOf(b)));
                }
                Log.d(TAG, "writeQueueData No Ack Sent " + bArrPoll.length + " bytes: " + sb.toString());
                this.mmOutStream.write(bArrPoll);
                this.mmOutStream.flush();
            } catch (IOException e) {
                Log.d(TAG, "Exception during write" + e.toString());
            }
        }

        public void write(byte b) {
            try {
                this.mmOutStream.write(new byte[]{b});
            } catch (IOException unused) {
            }
        }

        public void cancel() {
            try {
                this.mmSocket.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void broadcastUpdate(String str) {
        this.mContext.sendBroadcast(new Intent(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void broadcastUpdate(String str, byte[] bArr) {
        Intent intent = new Intent(str);
        Log.d(TAG, "BroadcastUpdate " + bArr.length);
        intent.putExtra("com.dquid.cobolibrary.EXTRA_DATA", bArr);
        this.mContext.sendBroadcast(intent);
    }
}
