package com.here.odnp.wifi.util;

import android.net.wifi.WifiManager;
import com.here.odnp.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class WifiScanLock {
    private static final String TAG = "odnp.wifi.util.WifiScanLock";
    private static final String WIFILOCK_TAG = "com.here.odnp.wifi.util.WifiScanLock";
    private long mAcquiredAt;
    private WifiManager.WifiLock mWifiLock;

    public WifiScanLock(WifiManager wifiManager) {
        WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(2, WIFILOCK_TAG);
        this.mWifiLock = wifiLockCreateWifiLock;
        wifiLockCreateWifiLock.setReferenceCounted(false);
    }

    public synchronized void acquire() {
        WifiManager.WifiLock wifiLock = this.mWifiLock;
        if (wifiLock == null) {
            Log.w(TAG, "acquire: WifiLock is closed", new Object[0]);
        } else {
            if (!wifiLock.isHeld()) {
                this.mWifiLock.acquire();
            }
        }
    }

    public synchronized void release() {
        WifiManager.WifiLock wifiLock = this.mWifiLock;
        if (wifiLock == null) {
            Log.w(TAG, "release: WifiLock is closed", new Object[0]);
        } else {
            if (wifiLock.isHeld()) {
                this.mWifiLock.release();
            }
        }
    }

    public synchronized void close() {
        release();
        this.mWifiLock = null;
    }
}
