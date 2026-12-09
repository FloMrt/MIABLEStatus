package com.here.odnp.posclient.test;

import com.here.odnp.cell.ICellManager;
import com.here.odnp.gnss.IGnssManager;
import com.here.odnp.posclient.CloseableSession;
import com.here.odnp.posclient.PosClientManager;
import com.here.odnp.util.Log;
import com.here.odnp.wifi.IWifiManager;
import com.here.posclient.ClientConfiguration;
import com.here.posclient.PositioningFeature;
import com.here.posclient.Status;

/* JADX INFO: loaded from: classes4.dex */
public class PosClientTesterSession extends CloseableSession implements IPosClientTesterSession {
    private static final String TAG = "odnp.posclient.test.PosClientTesterSession";
    private ICellManager mSavedCellManager;
    private IGnssManager mSavedGnssManager;
    private IWifiManager mSavedWifiManager;

    public PosClientTesterSession(PosClientManager posClientManager) {
        super(posClientManager);
        Log.v(TAG, "PosClientTester.ctor", new Object[0]);
        this.mPosClientManager.addTesterSession(this);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean setCellManager(ICellManager iCellManager) {
        return this.mPosClientManager.setCellManager(iCellManager);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean setWifiManager(IWifiManager iWifiManager) {
        return this.mPosClientManager.setWifiManager(iWifiManager);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean setGnssManager(IGnssManager iGnssManager) {
        return this.mPosClientManager.setGnssManager(iGnssManager);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void storeMeasurementManagers() {
        if (this.mSavedCellManager == null) {
            this.mSavedCellManager = this.mPosClientManager.getCellManager();
        }
        if (this.mSavedWifiManager == null) {
            this.mSavedWifiManager = this.mPosClientManager.getWifiManager();
        }
        if (this.mSavedGnssManager == null) {
            this.mSavedGnssManager = this.mPosClientManager.getGnssManager();
        }
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean restoreMeasurementManagers() {
        boolean z;
        Log.v(TAG, "restoreMeasurementManagers", new Object[0]);
        try {
            ICellManager iCellManager = this.mSavedCellManager;
            if (iCellManager == null || iCellManager.equals(this.mPosClientManager.getCellManager())) {
                z = false;
            } else {
                Log.v(TAG, "restoreMeasurementManagers: restoring cell manager", new Object[0]);
                this.mPosClientManager.setCellManager(this.mSavedCellManager);
                z = true;
            }
            IWifiManager iWifiManager = this.mSavedWifiManager;
            if (iWifiManager != null && !iWifiManager.equals(this.mPosClientManager.getWifiManager())) {
                Log.v(TAG, "restoreMeasurementManagers: restoring Wi-Fi manager", new Object[0]);
                this.mPosClientManager.setWifiManager(this.mSavedWifiManager);
                z = true;
            }
            IGnssManager iGnssManager = this.mSavedGnssManager;
            if (iGnssManager == null || iGnssManager.equals(this.mPosClientManager.getGnssManager())) {
                return z;
            }
            Log.v(TAG, "restoreMeasurementManagers: restoring GNSS manager", new Object[0]);
            this.mPosClientManager.setGnssManager(this.mSavedGnssManager);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void clearData(int i) {
        this.mPosClientManager.clearData(i);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void setUsername(String str) {
        this.mPosClientManager.setUsername(str);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void overrideConfiguration(String str) {
        this.mPosClientManager.overrideConfiguration(str);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void toggleFeature(PositioningFeature positioningFeature, boolean z) {
        this.mPosClientManager.toggleFeature(positioningFeature, z);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public int availableFeatures() {
        return this.mPosClientManager.availableFeatures();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public int enabledFeatures() {
        return this.mPosClientManager.enabledFeatures();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void resetPositioningFilter() {
        this.mPosClientManager.resetPositioningFilter();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public Status getCollectionStats(IPosClientTesterSession.FingerprintStatsListener fingerprintStatsListener) {
        return this.mPosClientManager.getCollectionStats(fingerprintStatsListener);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean getCollectionStatus() {
        return this.mPosClientManager.getCollectionStatus();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void dumpFingerprints() {
        this.mPosClientManager.dumpFingerprints();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void sendFingerprints() {
        this.mPosClientManager.sendFingerprints();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean getActiveCollection() {
        return this.mPosClientManager.getActiveCollection();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean setActiveCollection(boolean z) {
        return this.mPosClientManager.setActiveCollection(z);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean getAutoUpload() {
        return this.mPosClientManager.getAutoUpload();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean setAutoUpload(boolean z) {
        return this.mPosClientManager.setAutoUpload(z);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public long getGnssFingerprintCount() {
        return this.mPosClientManager.getGnssFingerprintCount();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public long getNonGnssFingerprintCount() {
        return this.mPosClientManager.getNonGnssFingerprintCount();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void dumpCachedData() {
        this.mPosClientManager.dumpCachedData();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public ClientConfiguration getClientConfiguration() {
        return this.mPosClientManager.getClientConfiguration();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void logLta(String str) {
        this.mPosClientManager.logLta(str);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public boolean registerHDWifiStateListener(IPosClientTesterSession.HDWifiStateListener hDWifiStateListener) {
        return this.mPosClientManager.startHDWifiStateMonitoring(hDWifiStateListener);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void unregisterHDWifiStateListener(IPosClientTesterSession.HDWifiStateListener hDWifiStateListener) {
        this.mPosClientManager.stopHDWifiStateMonitoring(hDWifiStateListener);
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void refreshRemoteConfiguration() {
        this.mPosClientManager.refreshRemoteConfiguration();
    }

    @Override // com.here.odnp.posclient.test.IPosClientTesterSession
    public void dumpRemoteConfiguration() {
        this.mPosClientManager.dumpRemoteConfiguration();
    }

    @Override // com.here.odnp.posclient.CloseableSession
    protected void onOpen() {
        Log.v(TAG, "onOpen", new Object[0]);
    }

    @Override // com.here.odnp.posclient.CloseableSession
    protected void onClose() {
        Log.v(TAG, "onClose", new Object[0]);
        if (restoreMeasurementManagers()) {
            resetPositioningFilter();
        }
        this.mPosClientManager.removeTesterSession(this);
    }
}
