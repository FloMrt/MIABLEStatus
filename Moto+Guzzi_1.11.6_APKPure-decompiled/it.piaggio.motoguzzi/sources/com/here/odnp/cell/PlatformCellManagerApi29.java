package com.here.odnp.cell;

import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import com.here.odnp.util.Log;
import com.here.posclient.CellInfoParser;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PlatformCellManagerApi29 extends PlatformCellManager {
    private static final String TAG = "odnp.cell.PlatformCellManagerApi29";
    private final ExplicitCellInfoListener mExplicitCellInfoListener;
    private final Runnable mExplicitCellReportTask;
    private final ImplicitCellInfoListener mImplicitCellInfoListener;
    private final Runnable mImplicitCellReportTask;
    private PhoneStateListener mPhoneStateListener;
    private boolean mScanRequested;

    @Override // com.here.odnp.cell.ICellManager
    public boolean isCellNeighborSupported() {
        return true;
    }

    private class PhoneStateListenerApi18 extends PhoneStateListener {
        @Override // android.telephony.PhoneStateListener
        public void onCellInfoChanged(List<CellInfo> list) {
        }

        private PhoneStateListenerApi18() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i, String str) {
            Log.v(PlatformCellManagerApi29.TAG, "PhoneStateListenerApi18.onCallStateChanged: state: %d", Integer.valueOf(i));
            PlatformCellManagerApi29.this.updateCallState(i);
        }

        @Override // android.telephony.PhoneStateListener
        public void onDataActivity(int i) {
            PlatformCellManagerApi29.this.updateDataActivityState(i);
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            Log.v(PlatformCellManagerApi29.TAG, "PhoneStateListenerApi18.onServiceStateChanged: %s", serviceState);
            PlatformCellManagerApi29.this.pushCellularStatus(serviceState);
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellLocationChanged(CellLocation cellLocation) {
            Log.v(PlatformCellManagerApi29.TAG, "PhoneStateListenerApi18.onCellLocationChanged: %s", cellLocation);
            PlatformCellManagerApi29.this.requestCellUpdate(false);
        }
    }

    private class ExplicitCellInfoListener extends TelephonyManager.CellInfoCallback {
        private ExplicitCellInfoListener() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (PlatformCellManagerApi29.this.mListener == null) {
                return;
            }
            PlatformCellManagerApi29.this.mHandler.post(PlatformCellManagerApi29.this.mExplicitCellReportTask);
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onError(int i, Throwable th) {
            if (PlatformCellManagerApi29.this.mListener == null) {
                return;
            }
            PlatformCellManagerApi29.this.mHandler.post(PlatformCellManagerApi29.this.mExplicitCellReportTask);
        }
    }

    private class ImplicitCellInfoListener extends TelephonyManager.CellInfoCallback {
        private ImplicitCellInfoListener() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (PlatformCellManagerApi29.this.mListener == null) {
                return;
            }
            PlatformCellManagerApi29.this.mHandler.post(PlatformCellManagerApi29.this.mImplicitCellReportTask);
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onError(int i, Throwable th) {
            ICellManager.ICellListener iCellListener = PlatformCellManagerApi29.this.mListener;
        }
    }

    PlatformCellManagerApi29(Context context) {
        super(context);
        this.mExplicitCellReportTask = new Runnable() { // from class: com.here.odnp.cell.PlatformCellManagerApi29.1
            @Override // java.lang.Runnable
            public void run() {
                if (PlatformCellManagerApi29.this.mScanRequested) {
                    PlatformCellManagerApi29 platformCellManagerApi29 = PlatformCellManagerApi29.this;
                    platformCellManagerApi29.pushCellularStatus(platformCellManagerApi29.mStoredServiceState);
                    PlatformCellManagerApi29.this.pushCellInfo(true);
                    PlatformCellManagerApi29.this.mScanRequested = false;
                }
            }
        };
        this.mImplicitCellReportTask = new Runnable() { // from class: com.here.odnp.cell.PlatformCellManagerApi29.2
            @Override // java.lang.Runnable
            public void run() {
                PlatformCellManagerApi29 platformCellManagerApi29 = PlatformCellManagerApi29.this;
                platformCellManagerApi29.pushCellularStatus(platformCellManagerApi29.mStoredServiceState);
                PlatformCellManagerApi29.this.pushCellInfo(false);
            }
        };
        this.mExplicitCellInfoListener = new ExplicitCellInfoListener();
        this.mImplicitCellInfoListener = new ImplicitCellInfoListener();
    }

    @Override // com.here.odnp.cell.PlatformCellManager
    public void registerEventListener() {
        if (this.mPhoneStateListener == null) {
            this.mPhoneStateListener = new PhoneStateListenerApi18();
        }
        this.mTelephonyManager.listen(this.mPhoneStateListener, 1201);
    }

    @Override // com.here.odnp.cell.PlatformCellManager
    public void unregisterEventListener() {
        if (this.mPhoneStateListener != null) {
            this.mTelephonyManager.listen(this.mPhoneStateListener, 0);
            this.mPhoneStateListener = null;
        }
    }

    @Override // com.here.odnp.cell.ICellManager
    public synchronized boolean startCellScan() {
        if (this.mListener == null) {
            Log.v(TAG, "startCellScan: Skipping since there's no listener", new Object[0]);
            return false;
        }
        if (!isCellSupported()) {
            Log.v(TAG, "startCellScan: Skipping since device does not support", new Object[0]);
            return false;
        }
        cancelCellScan();
        Log.v(TAG, "startCellScan", new Object[0]);
        this.mScanRequested = true;
        requestCellUpdate(true);
        return true;
    }

    @Override // com.here.odnp.cell.ICellManager
    public synchronized void cancelCellScan() {
        if (this.mListener == null) {
            return;
        }
        this.mScanRequested = false;
        this.mHandler.removeCallbacks(this.mExplicitCellReportTask);
    }

    @Override // com.here.odnp.cell.ICellManager
    public boolean isCellSupported() {
        if (this.mContext.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            Log.v(TAG, "isCellSupported: true (telephony)", new Object[0]);
            return true;
        }
        if (this.mTelephonyManager.getPhoneCount() > 0) {
            Log.v(TAG, "isCellSupported: true (phone count)", new Object[0]);
            return true;
        }
        Log.v(TAG, "isCellSupported: false", new Object[0]);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestCellUpdate(boolean z) {
        Log.v(TAG, "requestCellUpdate: explicit: %b", Boolean.valueOf(z));
        this.mTelephonyManager.requestCellInfoUpdate(this.mContext.getMainExecutor(), z ? this.mExplicitCellInfoListener : this.mImplicitCellInfoListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushCellInfo(boolean z) {
        Log.v(TAG, "pushCellInfo: explicit: %b", Boolean.valueOf(z));
        pushCellMeasurement(CellInfoParser.createCellMeasurement(this.mTelephonyManager.getAllCellInfo()), z);
    }
}
