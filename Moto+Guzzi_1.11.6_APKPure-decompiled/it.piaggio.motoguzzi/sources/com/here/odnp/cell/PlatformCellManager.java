package com.here.odnp.cell;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import com.here.odnp.util.Log;
import com.here.odnp.util.MasterThread;
import com.here.posclient.CellMeasurement;
import com.here.posclient.CellularStatus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PlatformCellManager implements ICellManager {
    private static final String TAG = "odnp.cell.PlatformCellManager";
    protected final ConnectivityManager mConnectivityManager;
    protected final Context mContext;
    private long mCurrentCellularStatus;
    protected volatile ICellManager.ICellListener mListener;
    protected ServiceState mStoredServiceState;
    protected final TelephonyManager mTelephonyManager;
    private final DchTracker mDchTracker = new DchTracker();
    private final BroadcastReceiver mScreenStateReceiver = new BroadcastReceiver() { // from class: com.here.odnp.cell.PlatformCellManager.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.v(PlatformCellManager.TAG, "ScreenStateReceiver.onReceive: %s", intent);
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                PlatformCellManager.this.onScreenOff();
            } else if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                PlatformCellManager.this.onScreenOn();
            }
        }
    };
    protected final Handler mHandler = new Handler(MasterThread.getInstance().getLooper());

    private static boolean isCallActive(int i) {
        return i == 1 || i == 2;
    }

    private static boolean isDataActive(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    protected abstract void registerEventListener();

    protected abstract void unregisterEventListener();

    private static class DchTracker {
        final Tracker mCallTracker;
        final Tracker mDataTracker;
        private volatile boolean mScreenOn;

        private DchTracker() {
            this.mScreenOn = false;
            this.mCallTracker = new Tracker("Call.DCH");
            this.mDataTracker = new Tracker("Data.DCH");
        }

        private static class Tracker {
            Long mStarted;
            final String mTrackerName = "";

            Tracker(String str) {
            }

            synchronized void startTracking() {
                if (isActive()) {
                    return;
                }
                Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
                this.mStarted = lValueOf;
                Log.v(PlatformCellManager.TAG, "startTracking: %s at: %d", this.mTrackerName, lValueOf);
            }

            synchronized void stopTracking() {
                this.mStarted = null;
            }

            synchronized boolean isActive() {
                return this.mStarted != null;
            }
        }

        void reset() {
            this.mCallTracker.stopTracking();
            this.mDataTracker.stopTracking();
            this.mScreenOn = false;
        }

        boolean isDchModeOn(PlatformCellManager platformCellManager) {
            return this.mCallTracker.isActive() || this.mDataTracker.isActive() || !this.mScreenOn;
        }

        void startCallTracking() {
            this.mCallTracker.startTracking();
        }

        void stopCallTracking() {
            this.mCallTracker.stopTracking();
        }

        void startDataTracking() {
            this.mDataTracker.startTracking();
        }

        void stopDataTracking() {
            this.mDataTracker.stopTracking();
        }

        void setScreen(boolean z) {
            this.mScreenOn = z;
        }
    }

    public static ICellManager create(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            Log.v(TAG, "create: PlatformCellManagerApi31", new Object[0]);
            return new PlatformCellManagerApi31(context);
        }
        Log.v(TAG, "create: PlatformCellManagerApi29", new Object[0]);
        return new PlatformCellManagerApi29(context);
    }

    protected PlatformCellManager(Context context) {
        this.mContext = context;
        this.mTelephonyManager = (TelephonyManager) context.getSystemService("phone");
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
    }

    @Override // com.here.odnp.cell.ICellManager
    public synchronized void open(ICellManager.ICellListener iCellListener) {
        Log.v(TAG, "open: queuing", new Object[0]);
        if (iCellListener == null) {
            throw new IllegalArgumentException("listener is null");
        }
        close();
        this.mListener = iCellListener;
        this.mHandler.post(new Runnable() { // from class: com.here.odnp.cell.PlatformCellManager.2
            @Override // java.lang.Runnable
            public void run() {
                Log.v(PlatformCellManager.TAG, "open: executing", new Object[0]);
                PlatformCellManager.this.registerEventListener();
                PlatformCellManager.this.registerScreenEvents();
                if (Build.VERSION.SDK_INT < 31) {
                    PlatformCellManager platformCellManager = PlatformCellManager.this;
                    platformCellManager.updateCallState(platformCellManager.mTelephonyManager.getCallState());
                }
                PlatformCellManager platformCellManager2 = PlatformCellManager.this;
                platformCellManager2.updateDataActivityState(platformCellManager2.mTelephonyManager.getDataActivity());
            }
        });
    }

    @Override // com.here.odnp.cell.ICellManager
    public synchronized void close() {
        if (this.mListener == null) {
            return;
        }
        this.mListener = null;
        Log.v(TAG, "close: queuing", new Object[0]);
        this.mHandler.post(new Runnable() { // from class: com.here.odnp.cell.PlatformCellManager.3
            @Override // java.lang.Runnable
            public void run() {
                Log.v(PlatformCellManager.TAG, "close: executing", new Object[0]);
                PlatformCellManager.this.unregisterEventListener();
                PlatformCellManager.this.unregisterScreenEvents();
                PlatformCellManager.this.cancelCellScan();
            }
        });
    }

    protected synchronized void pushCellularStatus(ServiceState serviceState) {
        this.mStoredServiceState = serviceState;
        if (this.mListener != null && serviceState != null) {
            CellularStatus cellularStatus = new CellularStatus();
            cellularStatus.interfaceIndex = 0L;
            if (serviceState.getState() == 0) {
                if (serviceState.getRoaming()) {
                    cellularStatus.status = 4L;
                } else {
                    cellularStatus.status = 3L;
                }
            } else {
                cellularStatus.status = 1L;
            }
            if (this.mDchTracker.isDchModeOn(this)) {
                cellularStatus.status |= 4096;
            }
            if (isNrAvailable(serviceState)) {
                cellularStatus.status |= 8192;
            }
            if (this.mCurrentCellularStatus != cellularStatus.status) {
                this.mCurrentCellularStatus = cellularStatus.status;
                Log.v(TAG, "pushCellularStatus: %s", cellularStatus);
                this.mListener.onCellularStatusChanged(cellularStatus);
            }
        }
    }

    private boolean isNrAvailable(ServiceState serviceState) {
        boolean zContains = serviceState.toString().contains("isNrAvailable = true");
        Log.v(TAG, "isNrAvailable: %s", Boolean.valueOf(zContains));
        return zContains;
    }

    protected synchronized void pushCellMeasurement(CellMeasurement cellMeasurement, boolean z) {
        if (this.mListener == null) {
            return;
        }
        Log.v(TAG, "pushCellMeasurement: %s", cellMeasurement);
        if (cellMeasurement != null) {
            this.mListener.onCellMeasurementChanged(cellMeasurement);
        } else if (z) {
            this.mListener.onCellScanFailed();
        }
    }

    protected void updateDataActivityState(int i) {
        boolean zIsDchModeOn = this.mDchTracker.isDchModeOn(this);
        if (isDataActive(i) && getNetworkType() == CellMeasurement.RANType.UTRAFDD) {
            this.mDchTracker.startDataTracking();
        } else {
            this.mDchTracker.stopDataTracking();
        }
        if (zIsDchModeOn != this.mDchTracker.isDchModeOn(this)) {
            pushCellularStatus(this.mStoredServiceState);
        }
    }

    protected void updateCallState(int i) {
        boolean zIsDchModeOn = this.mDchTracker.isDchModeOn(this);
        if (isCallActive(i) && getNetworkType() == CellMeasurement.RANType.UTRAFDD) {
            this.mDchTracker.startCallTracking();
        } else {
            this.mDchTracker.stopCallTracking();
        }
        if (zIsDchModeOn != this.mDchTracker.isDchModeOn(this)) {
            pushCellularStatus(this.mStoredServiceState);
        }
    }

    protected CellMeasurement.RANType getNetworkType() {
        if (Build.VERSION.SDK_INT > 29) {
            return CellMeasurement.RANType.UNKNOWN;
        }
        int phoneType = this.mTelephonyManager.getPhoneType();
        int networkType = this.mTelephonyManager.getNetworkType();
        Log.v(TAG, "getNetworkType: PhoneType: %d NetworkType: %d", Integer.valueOf(phoneType), Integer.valueOf(networkType));
        if (phoneType == 1 || phoneType == 0) {
            if (networkType != 1 && networkType != 2) {
                if (networkType != 3) {
                    if (networkType == 13) {
                        return CellMeasurement.RANType.EUTRA;
                    }
                    if (networkType != 15) {
                        if (networkType != 16) {
                            switch (networkType) {
                            }
                        }
                    }
                }
                return CellMeasurement.RANType.UTRAFDD;
            }
            return CellMeasurement.RANType.GERAN;
        }
        if ((phoneType == 2 || phoneType == 0) && (networkType == 4 || networkType == 5 || networkType == 6 || networkType == 7 || networkType == 12 || networkType == 14)) {
            return CellMeasurement.RANType.CDMA;
        }
        return CellMeasurement.RANType.UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerScreenEvents() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        this.mContext.registerReceiver(this.mScreenStateReceiver, intentFilter);
        setScreen(((PowerManager) this.mContext.getSystemService("power")).isInteractive());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterScreenEvents() {
        try {
            this.mContext.unregisterReceiver(this.mScreenStateReceiver);
        } catch (IllegalArgumentException unused) {
            Log.w(TAG, "unregisterScreenEvents: Could not unregister screen state receiver", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenOn() {
        boolean zIsDchModeOn = this.mDchTracker.isDchModeOn(this);
        this.mDchTracker.setScreen(true);
        if (zIsDchModeOn != this.mDchTracker.isDchModeOn(this)) {
            pushCellularStatus(this.mStoredServiceState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenOff() {
        boolean zIsDchModeOn = this.mDchTracker.isDchModeOn(this);
        this.mDchTracker.setScreen(false);
        if (zIsDchModeOn != this.mDchTracker.isDchModeOn(this)) {
            pushCellularStatus(this.mStoredServiceState);
        }
    }

    private void setScreen(boolean z) {
        if (z) {
            onScreenOn();
        } else {
            onScreenOff();
        }
    }
}
