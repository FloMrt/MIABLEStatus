package com.here.odnp.wifi;

import android.os.SystemClock;
import com.here.odnp.util.Log;
import com.here.posclient.WifiMeasurement;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class WifiFilterTimestamp extends WifiFilterBase {
    private static final String TAG = "odnp.wifi.WifiFilterTimestamp";

    @Override // com.here.odnp.wifi.WifiFilterBase, com.here.odnp.wifi.IWifiFilter
    public /* bridge */ /* synthetic */ WifiMeasurement[] getFilteredMeasurements() {
        return super.getFilteredMeasurements();
    }

    @Override // com.here.odnp.wifi.WifiFilterBase, com.here.odnp.wifi.IWifiFilter
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // com.here.odnp.wifi.WifiFilterBase, com.here.odnp.wifi.IWifiFilter
    public /* bridge */ /* synthetic */ void setInitialMeasurements(List list) {
        super.setInitialMeasurements(list);
    }

    @Override // com.here.odnp.wifi.WifiFilterBase, com.here.odnp.wifi.IWifiFilter
    public /* bridge */ /* synthetic */ void updateMeasurements(List list) {
        super.updateMeasurements(list);
    }

    static class CacheItemTimestamp extends WifiFilterBase.CacheItem {
        CacheItemTimestamp(WifiMeasurement wifiMeasurement, boolean z) {
            super(wifiMeasurement, z);
        }

        @Override // com.here.odnp.wifi.WifiFilterBase.CacheItem
        public boolean onUpdate(WifiMeasurement wifiMeasurement) {
            if (wifiMeasurement.tsf == this.mWifiMeasurement.tsf) {
                return false;
            }
            this.mWifiMeasurement.tsf = wifiMeasurement.tsf;
            return true;
        }
    }

    public WifiFilterTimestamp() {
        Log.v(TAG, "WifiFilterTimestamp", new Object[0]);
    }

    @Override // com.here.odnp.wifi.WifiFilterBase
    protected WifiFilterBase.CacheItem createCacheItem(WifiMeasurement wifiMeasurement, boolean z) {
        return new CacheItemTimestamp(wifiMeasurement, z);
    }

    public static boolean updateTimestamps(List<WifiMeasurement> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (WifiMeasurement wifiMeasurement : list) {
            long millis = TimeUnit.MICROSECONDS.toMillis(wifiMeasurement.tsf);
            if (millis < 0 || millis > jElapsedRealtime) {
                Log.w(TAG, "updateTimestamps: Invalid timestamp detected: %d", Long.valueOf(millis));
                return false;
            }
            wifiMeasurement.elapsedRealtimeTimeStamp = millis;
            wifiMeasurement.timeStamp = ((System.currentTimeMillis() - jElapsedRealtime) + millis) / 1000;
        }
        return true;
    }
}
