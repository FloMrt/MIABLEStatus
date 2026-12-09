package com.here.odnp.cell;

import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.ServiceState;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import com.here.odnp.util.Log;
import com.here.posclient.CellInfoParser;
import com.here.services.util.HereServicesUtil;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PlatformCellManagerApi31 extends PlatformCellManager {
    private static final int GC_AFTER_NUM_REQUESTS = 30;
    private static final String TAG = "odnp.cell.PlatformCellManagerApi31";
    private final ExplicitCellInfoListener mExplicitCellInfoListener;
    private final Runnable mExplicitCellReportTask;
    private final ImplicitCellInfoListener mImplicitCellInfoListener;
    private final Runnable mImplicitCellReportTask;
    private final boolean mIsRunningInNlpContext;
    private int mRequestCount;
    private boolean mScanRequested;
    private TelephonyCallback mTelephonyCallback;

    @Override // com.here.odnp.cell.ICellManager
    public boolean isCellNeighborSupported() {
        return true;
    }

    private class TelephonyCallbackApi31 extends TelephonyCallback implements TelephonyCallback.CellLocationListener, TelephonyCallback.DataActivityListener, TelephonyCallback.ServiceStateListener {
        private TelephonyCallbackApi31() {
        }

        public void onDataActivity(int i) {
            PlatformCellManagerApi31.this.updateDataActivityState(i);
        }

        public void onServiceStateChanged(ServiceState serviceState) {
            Log.v(PlatformCellManagerApi31.TAG, "TelephonyCallbackApi31.onServiceStateChanged: %s", serviceState);
            PlatformCellManagerApi31.this.pushCellularStatus(serviceState);
        }

        public void onCellLocationChanged(CellLocation cellLocation) {
            Log.v(PlatformCellManagerApi31.TAG, "TelephonyCallbackApi31.onCellLocationChanged: %s", cellLocation);
            PlatformCellManagerApi31.this.requestCellUpdate(false);
        }
    }

    private class ExplicitCellInfoListener extends TelephonyManager.CellInfoCallback {
        private ExplicitCellInfoListener() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (PlatformCellManagerApi31.this.mListener == null) {
                return;
            }
            PlatformCellManagerApi31.this.mHandler.post(PlatformCellManagerApi31.this.mExplicitCellReportTask);
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onError(int i, Throwable th) {
            if (PlatformCellManagerApi31.this.mListener == null) {
                return;
            }
            PlatformCellManagerApi31.this.mHandler.post(PlatformCellManagerApi31.this.mExplicitCellReportTask);
        }
    }

    private class ImplicitCellInfoListener extends TelephonyManager.CellInfoCallback {
        private ImplicitCellInfoListener() {
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onCellInfo(List<CellInfo> list) {
            if (PlatformCellManagerApi31.this.mListener == null) {
                return;
            }
            PlatformCellManagerApi31.this.mHandler.post(PlatformCellManagerApi31.this.mImplicitCellReportTask);
        }

        @Override // android.telephony.TelephonyManager.CellInfoCallback
        public void onError(int i, Throwable th) {
            ICellManager.ICellListener iCellListener = PlatformCellManagerApi31.this.mListener;
        }
    }

    PlatformCellManagerApi31(Context context) {
        super(context);
        this.mExplicitCellReportTask = new Runnable() { // from class: com.here.odnp.cell.PlatformCellManagerApi31.1
            @Override // java.lang.Runnable
            public void run() {
                if (PlatformCellManagerApi31.this.mScanRequested) {
                    PlatformCellManagerApi31 platformCellManagerApi31 = PlatformCellManagerApi31.this;
                    platformCellManagerApi31.pushCellularStatus(platformCellManagerApi31.mStoredServiceState);
                    PlatformCellManagerApi31.this.pushCellInfo(true);
                    PlatformCellManagerApi31.this.mScanRequested = false;
                }
            }
        };
        this.mImplicitCellReportTask = new Runnable() { // from class: com.here.odnp.cell.PlatformCellManagerApi31.2
            @Override // java.lang.Runnable
            public void run() {
                PlatformCellManagerApi31 platformCellManagerApi31 = PlatformCellManagerApi31.this;
                platformCellManagerApi31.pushCellularStatus(platformCellManagerApi31.mStoredServiceState);
                PlatformCellManagerApi31.this.pushCellInfo(false);
            }
        };
        this.mExplicitCellInfoListener = new ExplicitCellInfoListener();
        this.mImplicitCellInfoListener = new ImplicitCellInfoListener();
        this.mIsRunningInNlpContext = HereServicesUtil.isRunningInNlpContext(context);
    }

    @Override // com.here.odnp.cell.PlatformCellManager
    public void registerEventListener() {
        if (this.mTelephonyCallback == null) {
            this.mTelephonyCallback = new TelephonyCallbackApi31();
        }
        this.mTelephonyManager.registerTelephonyCallback(this.mContext.getMainExecutor(), this.mTelephonyCallback);
    }

    @Override // com.here.odnp.cell.PlatformCellManager
    public void unregisterEventListener() {
        if (this.mTelephonyCallback != null) {
            this.mTelephonyManager.unregisterTelephonyCallback(this.mTelephonyCallback);
            this.mTelephonyCallback = null;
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
        if (this.mTelephonyManager.getSupportedModemCount() > 0) {
            Log.v(TAG, "isCellSupported: true (phone count)", new Object[0]);
            return true;
        }
        Log.v(TAG, "isCellSupported: false", new Object[0]);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestCellUpdate(boolean z) {
        Log.v(TAG, "requestCellUpdate: explicit: %b", Boolean.valueOf(z));
        if (this.mIsRunningInNlpContext) {
            int i = this.mRequestCount + 1;
            this.mRequestCount = i;
            if (i > 30) {
                Log.v(TAG, "requestCellUpdate: triggering gc", new Object[0]);
                this.mRequestCount = 0;
                Runtime.getRuntime().gc();
            }
        }
        this.mTelephonyManager.requestCellInfoUpdate(this.mContext.getMainExecutor(), z ? this.mExplicitCellInfoListener : this.mImplicitCellInfoListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushCellInfo(boolean z) {
        Log.v(TAG, "pushCellInfo: explicit: %b", Boolean.valueOf(z));
        pushCellMeasurement(CellInfoParser.createCellMeasurement(this.mTelephonyManager.getAllCellInfo()), z);
    }
}
