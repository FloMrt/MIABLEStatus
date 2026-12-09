package com.here.posclient;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public enum PositioningFeature {
    None(0),
    Online(2),
    Cache(4),
    Collector(256),
    ActiveStorage(512),
    SensorFusion(4096),
    HDWifiCollector(8192),
    HDWifiPositioning(16384),
    HDGnssPositioning(32768),
    RemoteConfiguration(65536),
    All(2147483647L);

    public final long value;

    public static Set<PositioningFeature> fromMask(long j) {
        HashSet hashSet = new HashSet();
        for (PositioningFeature positioningFeature : values()) {
            if ((((long) ((int) positioningFeature.value)) & j) != 0) {
                hashSet.add(positioningFeature);
            }
        }
        return hashSet;
    }

    public static boolean isFeatureSet(long j, PositioningFeature positioningFeature) {
        long j2 = positioningFeature.value;
        return (j & j2) == j2;
    }

    PositioningFeature(long j) {
        this.value = j;
    }
}
