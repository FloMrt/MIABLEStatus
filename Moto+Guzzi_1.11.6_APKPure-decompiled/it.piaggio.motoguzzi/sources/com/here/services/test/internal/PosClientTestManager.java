package com.here.services.test.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.here.odnp.debug.DebugFile;
import com.here.odnp.debug.DebugInfo;
import com.here.odnp.posclient.IPosClientManager;
import com.here.odnp.posclient.test.IPosClientTesterSession;
import com.here.odnp.util.Log;
import com.here.posclient.ClientConfiguration;
import com.here.posclient.FingerprintStats;
import com.here.posclient.PositioningFeature;
import com.here.posclient.Status;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class PosClientTestManager implements IPosClientTestManager {
    private static final String TAG = "services.test.internal.PosClientTestManager";
    private final Context mContext;
    private final Map<IBinder, IPosClientTesterSession.HDWifiStateListener> mListeners = new HashMap();
    private final IPosClientManager mPosClientManager;
    private final IPosClientTesterSession mPosClientTesterSession;

    @Override // com.here.services.test.internal.IPosClientTestManager
    public boolean startNetworkMeasurementPlayback(Bundle bundle) {
        return false;
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void stopNetworkMeasurementPlayback() {
    }

    private PosClientTestManager(IPosClientManager iPosClientManager) {
        Log.v(TAG, "PosClientTestManager", new Object[0]);
        this.mPosClientManager = iPosClientManager;
        this.mContext = iPosClientManager.getContext();
        this.mPosClientTesterSession = iPosClientManager.createTesterSession();
    }

    public static IPosClientTestManager create(IPosClientManager iPosClientManager) {
        return new PosClientTestManager(iPosClientManager);
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void dumpData() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "dumpData: PosClientTesterSession.open failed", new Object[0]);
        } else {
            DebugFile.dumpData(this.mContext);
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void dumpHeapData() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "dumpHeapData: PosClientTesterSession.open failed", new Object[0]);
        } else {
            DebugInfo.dumpHprofData(this.mContext);
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void clearData(int i) {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "clearData: PosClientTesterSession.open failed", new Object[0]);
        } else {
            this.mPosClientTesterSession.clearData(i);
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void dumpCachedData() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "dumpCachedData: PosClientTesterSession.open failed", new Object[0]);
        } else {
            this.mPosClientTesterSession.dumpCachedData();
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void setUsername(String str) {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "setUsername: PosClientTesterSession.open failed", new Object[0]);
        } else {
            this.mPosClientTesterSession.setUsername(str);
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void overrideConfiguration(String str) {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "overrideConfiguration: PosClientTesterSession.open failed", new Object[0]);
        } else {
            this.mPosClientTesterSession.overrideConfiguration(str);
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void toggleFeature(String str, boolean z) {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "toggleFeature: PosClientTesterSession.open failed", new Object[0]);
            return;
        }
        try {
            this.mPosClientTesterSession.toggleFeature(PositioningFeature.valueOf(str), z);
        } catch (Exception unused) {
            Log.e(TAG, "toggleFeature: unknown feature: '%s' -> ignored", str);
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public int availableFeatures() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "availableFeatures: PosClientTesterSession.open failed", new Object[0]);
            return 0;
        }
        return this.mPosClientTesterSession.availableFeatures();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public int enabledFeatures() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "enabledFeatures: PosClientTesterSession.open failed", new Object[0]);
            return 0;
        }
        return this.mPosClientTesterSession.enabledFeatures();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public int getCollectionStats(final FingerprintStatsListener fingerprintStatsListener) {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "getCollectionStats: PosClientTesterSession.open failed", new Object[0]);
            return Status.InternalError.toInt();
        }
        return this.mPosClientTesterSession.getCollectionStats(new IPosClientTesterSession.FingerprintStatsListener() { // from class: com.here.services.test.internal.PosClientTestManager.1
            @Override // com.here.odnp.posclient.test.IPosClientTesterSession.FingerprintStatsListener
            public void onGetStatsCompleted(Status status, FingerprintStats fingerprintStats) {
                try {
                    fingerprintStatsListener.onGetStatsCompleted(status.toInt(), fingerprintStats.asBundle());
                } catch (RemoteException unused) {
                    Log.e(PosClientTestManager.TAG, "getCollectionStats: onGetStatsCompleted call failed", new Object[0]);
                }
            }
        }).toInt();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public boolean getCollectionStatus() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "getCollectionStatus: PosClientTesterSession.open failed", new Object[0]);
            return false;
        }
        return this.mPosClientTesterSession.getCollectionStatus();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void dumpFingerprints() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "dumpFingerprints: PosClientTesterSession.open failed", new Object[0]);
        } else {
            this.mPosClientTesterSession.dumpFingerprints();
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void sendFingerprints() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "sendFingerprints: PosClientTesterSession.open failed", new Object[0]);
        } else {
            this.mPosClientTesterSession.sendFingerprints();
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public boolean getActiveCollection() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "getActiveCollection: PosClientTesterSession.open failed", new Object[0]);
            return false;
        }
        return this.mPosClientTesterSession.getActiveCollection();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public boolean setActiveCollection(boolean z) {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "setActiveCollection: PosClientTesterSession.open failed", new Object[0]);
            return false;
        }
        return this.mPosClientTesterSession.setActiveCollection(z);
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public boolean getAutoUpload() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "getAutoUpload: PosClientTesterSession.open failed", new Object[0]);
            return false;
        }
        return this.mPosClientTesterSession.getAutoUpload();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public boolean setAutoUpload(boolean z) {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "setAutoUpload: PosClientTesterSession.open failed", new Object[0]);
            return false;
        }
        return this.mPosClientTesterSession.setAutoUpload(z);
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public long getGnssFingerprintCount() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "getGnssFingerprintCount: PosClientTesterSession.open failed", new Object[0]);
            return 0L;
        }
        return this.mPosClientTesterSession.getGnssFingerprintCount();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public long getNonGnssFingerprintCount() {
        if (!this.mPosClientTesterSession.open()) {
            Log.w(TAG, "getNonGnssFingerprintCount: PosClientTesterSession.open failed", new Object[0]);
            return 0L;
        }
        return this.mPosClientTesterSession.getNonGnssFingerprintCount();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void close() {
        Log.v(TAG, "close", new Object[0]);
        IPosClientTesterSession iPosClientTesterSession = this.mPosClientTesterSession;
        if (iPosClientTesterSession == null) {
            return;
        }
        iPosClientTesterSession.close();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public ClientConfiguration getClientConfiguration() {
        Log.v(TAG, "close", new Object[0]);
        IPosClientTesterSession iPosClientTesterSession = this.mPosClientTesterSession;
        if (iPosClientTesterSession == null) {
            return null;
        }
        return iPosClientTesterSession.getClientConfiguration();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void logLta(String str) {
        IPosClientTesterSession iPosClientTesterSession = this.mPosClientTesterSession;
        if (iPosClientTesterSession == null) {
            return;
        }
        iPosClientTesterSession.logLta(str);
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public boolean registerHDWifiStateListener(final HdWifiStateListener hdWifiStateListener) {
        if (this.mListeners.containsKey(hdWifiStateListener.asBinder())) {
            Log.w(TAG, "registerHDWifiStateListener: already registered", new Object[0]);
            return true;
        }
        IPosClientTesterSession.HDWifiStateListener hDWifiStateListener = new IPosClientTesterSession.HDWifiStateListener() { // from class: com.here.services.test.internal.PosClientTestManager.2
            @Override // com.here.odnp.posclient.test.IPosClientTesterSession.HDWifiStateListener
            public void onStateUpdate(String str) {
                try {
                    hdWifiStateListener.onStateUpdate(str);
                } catch (RemoteException unused) {
                    Log.e(PosClientTestManager.TAG, "registerHDWifiStateListener: onStateUpdate call failed", new Object[0]);
                }
            }
        };
        this.mListeners.put(hdWifiStateListener.asBinder(), hDWifiStateListener);
        return this.mPosClientTesterSession.registerHDWifiStateListener(hDWifiStateListener);
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void unregisterHDWifiStateListener(HdWifiStateListener hdWifiStateListener) {
        if (!this.mListeners.containsKey(hdWifiStateListener.asBinder())) {
            Log.w(TAG, "unregisterHDWifiStateListener: not registered", new Object[0]);
        } else {
            this.mPosClientTesterSession.unregisterHDWifiStateListener(this.mListeners.remove(hdWifiStateListener.asBinder()));
        }
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void refreshRemoteConfiguration() {
        IPosClientTesterSession iPosClientTesterSession = this.mPosClientTesterSession;
        if (iPosClientTesterSession == null) {
            return;
        }
        iPosClientTesterSession.refreshRemoteConfiguration();
    }

    @Override // com.here.services.test.internal.IPosClientTestManager
    public void dumpRemoteConfiguration() {
        IPosClientTesterSession iPosClientTesterSession = this.mPosClientTesterSession;
        if (iPosClientTesterSession == null) {
            return;
        }
        iPosClientTesterSession.dumpRemoteConfiguration();
    }
}
