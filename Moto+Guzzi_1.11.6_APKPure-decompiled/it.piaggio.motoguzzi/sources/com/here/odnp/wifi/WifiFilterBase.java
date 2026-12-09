package com.here.odnp.wifi;

import com.here.odnp.util.Log;
import com.here.odnp.util.TimeManager;
import com.here.posclient.WifiMeasurement;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public abstract class WifiFilterBase implements IWifiFilter {
    private static final String TAG = "odnp.wifi.WifiFilterBase";
    private final Map<String, CacheItem> mCache = new HashMap();
    private WifiMeasurement[] mFilteredMeasurements = new WifiMeasurement[0];

    protected abstract CacheItem createCacheItem(WifiMeasurement wifiMeasurement, boolean z);

    static abstract class CacheItem {
        public final WifiMeasurement mWifiMeasurement;

        protected abstract boolean onUpdate(WifiMeasurement wifiMeasurement);

        protected CacheItem(WifiMeasurement wifiMeasurement, boolean z) {
            this.mWifiMeasurement = wifiMeasurement;
            if (z) {
                wifiMeasurement.timeStamp = 0L;
                wifiMeasurement.elapsedRealtimeTimeStamp = 0L;
            } else {
                updateRealtimeAge();
                updateTimestamp();
            }
        }

        private void updateRealtimeAge() {
            this.mWifiMeasurement.elapsedRealtimeTimeStamp = TimeManager.timeSinceBoot();
        }

        private void updateTimestamp() {
            long jMax = Math.max(0L, TimeManager.timeSinceBoot() - this.mWifiMeasurement.elapsedRealtimeTimeStamp);
            this.mWifiMeasurement.timeStamp = TimeUnit.MILLISECONDS.toSeconds(Math.max(0L, TimeManager.currentTimeMillis() - jMax));
        }

        public boolean update(WifiMeasurement wifiMeasurement) {
            boolean zOnUpdate = onUpdate(wifiMeasurement);
            if (zOnUpdate) {
                updateRealtimeAge();
            }
            updateTimestamp();
            this.mWifiMeasurement.rxLevel = wifiMeasurement.rxLevel;
            return zOnUpdate;
        }
    }

    protected WifiFilterBase() {
    }

    @Override // com.here.odnp.wifi.IWifiFilter
    public synchronized void setInitialMeasurements(List<WifiMeasurement> list) {
        reset();
        if (list == null) {
            Log.w(TAG, "setInitialMeasurements: null measurements, ignored.", new Object[0]);
            return;
        }
        filterDuplicates(list);
        for (WifiMeasurement wifiMeasurement : list) {
            this.mCache.put(wifiMeasurement.bssid, createCacheItem(wifiMeasurement, true));
        }
        updateFilteredMeasurements();
    }

    @Override // com.here.odnp.wifi.IWifiFilter
    public synchronized void updateMeasurements(List<WifiMeasurement> list) {
        int size = 0;
        try {
            if (list == null) {
                Log.w(TAG, "updateMeasurements: null measurements, ignored.", new Object[0]);
                return;
            }
            filterDuplicates(list);
            HashSet hashSet = new HashSet(this.mCache.keySet());
            int i = 0;
            int i2 = 0;
            for (WifiMeasurement wifiMeasurement : list) {
                CacheItem cacheItem = this.mCache.get(wifiMeasurement.bssid);
                hashSet.remove(wifiMeasurement.bssid);
                if (cacheItem == null) {
                    this.mCache.put(wifiMeasurement.bssid, createCacheItem(wifiMeasurement, false));
                    i++;
                } else if (cacheItem.update(wifiMeasurement)) {
                    i2++;
                }
            }
            if (!hashSet.isEmpty()) {
                size = hashSet.size();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    this.mCache.remove((String) it2.next());
                }
            }
            if (i > 0 || size > 0) {
                updateFilteredMeasurements();
            }
            Log.v(TAG, "addScanResult: total: %d new: %d updated: %d removed: %d", Integer.valueOf(this.mFilteredMeasurements.length), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(size));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.here.odnp.wifi.IWifiFilter
    public synchronized WifiMeasurement[] getFilteredMeasurements() {
        return this.mFilteredMeasurements;
    }

    @Override // com.here.odnp.wifi.IWifiFilter
    public synchronized void reset() {
        this.mCache.clear();
        this.mFilteredMeasurements = new WifiMeasurement[0];
    }

    public static void filterDuplicates(List<WifiMeasurement> list) {
        if (list == null) {
            Log.w(TAG, "filterDuplicates: null measurements -> ignored.", new Object[0]);
            return;
        }
        int size = list.size();
        HashMap map = new HashMap(list.size());
        for (WifiMeasurement wifiMeasurement : list) {
            if (wifiMeasurement.bssid != null) {
                map.put(wifiMeasurement.bssid, wifiMeasurement);
            }
        }
        if (size != map.size()) {
            list.clear();
            list.addAll(map.values());
        }
    }

    private synchronized void updateFilteredMeasurements() {
        this.mFilteredMeasurements = new WifiMeasurement[this.mCache.size()];
        Iterator<CacheItem> it2 = this.mCache.values().iterator();
        int i = 0;
        while (it2.hasNext()) {
            int i2 = i + 1;
            this.mFilteredMeasurements[i] = it2.next().mWifiMeasurement;
            i = i2;
        }
    }
}
