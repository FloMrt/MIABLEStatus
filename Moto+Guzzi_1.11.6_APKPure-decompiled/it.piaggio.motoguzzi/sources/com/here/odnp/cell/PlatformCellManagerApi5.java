package com.here.odnp.cell;

import android.content.Context;
import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.gsm.GsmCellLocation;
import com.here.odnp.util.Log;
import com.here.posclient.CellLocationParser;
import com.here.posclient.CellMeasurement;

/* JADX INFO: loaded from: classes4.dex */
public class PlatformCellManagerApi5 extends PlatformCellManager {
    private static final String TAG = "odnp.cell.PlatformCellManagerApi5";
    private final Runnable mCellScanTask;
    private PhoneStateListener mPhoneStateListener;

    @Override // com.here.odnp.cell.ICellManager
    public boolean isCellNeighborSupported() {
        return false;
    }

    private class PhoneStateListenerApi5 extends PhoneStateListener {
        private PhoneStateListenerApi5() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i, String str) {
            Log.v(PlatformCellManagerApi5.TAG, "onCallStateChanged: state: %d", Integer.valueOf(i));
            PlatformCellManagerApi5.this.updateCallState(i);
        }

        @Override // android.telephony.PhoneStateListener
        public void onDataActivity(int i) {
            PlatformCellManagerApi5 platformCellManagerApi5 = PlatformCellManagerApi5.this;
            platformCellManagerApi5.updateDataActivityState(platformCellManagerApi5.mTelephonyManager.getDataActivity());
        }

        @Override // android.telephony.PhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) {
            Log.v(PlatformCellManagerApi5.TAG, "onServiceStateChanged: %s", serviceState);
            PlatformCellManagerApi5.this.pushCellularStatus(serviceState);
            PlatformCellManagerApi5 platformCellManagerApi5 = PlatformCellManagerApi5.this;
            platformCellManagerApi5.pushCellLocation(platformCellManagerApi5.mTelephonyManager.getCellLocation(), false);
        }

        @Override // android.telephony.PhoneStateListener
        public void onCellLocationChanged(CellLocation cellLocation) {
            Log.v(PlatformCellManagerApi5.TAG, "onCellLocationChanged: %s", cellLocation);
            PlatformCellManagerApi5.this.pushCellLocation(cellLocation, false);
        }
    }

    PlatformCellManagerApi5(Context context) {
        super(context);
        this.mCellScanTask = new Runnable() { // from class: com.here.odnp.cell.PlatformCellManagerApi5.1
            @Override // java.lang.Runnable
            public void run() {
                PlatformCellManagerApi5 platformCellManagerApi5 = PlatformCellManagerApi5.this;
                platformCellManagerApi5.pushCellularStatus(platformCellManagerApi5.mStoredServiceState);
                PlatformCellManagerApi5 platformCellManagerApi6 = PlatformCellManagerApi5.this;
                platformCellManagerApi6.pushCellLocation(platformCellManagerApi6.mTelephonyManager.getCellLocation(), true);
            }
        };
    }

    @Override // com.here.odnp.cell.PlatformCellManager
    public void registerEventListener() {
        if (this.mPhoneStateListener == null) {
            this.mPhoneStateListener = new PhoneStateListenerApi5();
        }
        this.mTelephonyManager.listen(this.mPhoneStateListener, 177);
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
        Log.v(TAG, "startCellScan", new Object[0]);
        if (this.mListener == null) {
            return false;
        }
        if (!isCellSupported()) {
            return false;
        }
        cancelCellScan();
        return this.mHandler.post(this.mCellScanTask);
    }

    @Override // com.here.odnp.cell.ICellManager
    public synchronized void cancelCellScan() {
        if (this.mListener == null) {
            return;
        }
        this.mHandler.removeCallbacks(this.mCellScanTask);
    }

    @Override // com.here.odnp.cell.ICellManager
    public boolean isCellSupported() {
        if (this.mContext.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            Log.v(TAG, "isCellSupported: true (telephony)", new Object[0]);
            return true;
        }
        if (this.mConnectivityManager.getNetworkInfo(0) == null) {
            return false;
        }
        Log.v(TAG, "isCellSupported: true (network info)", new Object[0]);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushCellLocation(CellLocation cellLocation, boolean z) {
        CellMeasurement cellMeasurementCreateCellMeasurement;
        if (cellLocation == null) {
            cellMeasurementCreateCellMeasurement = null;
        } else if (cellLocation instanceof GsmCellLocation) {
            cellMeasurementCreateCellMeasurement = CellLocationParser.createCellMeasurement(getNetworkType(), this.mTelephonyManager.getNetworkOperator(), (GsmCellLocation) cellLocation);
        } else {
            Log.w(TAG, "pushCellLocation: Ignoring unsupported cell location: %s", cellLocation.getClass().getName());
            cellMeasurementCreateCellMeasurement = null;
        }
        pushCellMeasurement(cellMeasurementCreateCellMeasurement, z);
    }
}
