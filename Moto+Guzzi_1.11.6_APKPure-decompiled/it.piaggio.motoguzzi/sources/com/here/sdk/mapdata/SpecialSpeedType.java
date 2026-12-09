package com.here.sdk.mapdata;

/* JADX INFO: loaded from: classes4.dex */
public enum SpecialSpeedType {
    UNKNOWN(0),
    ADVISORY_SPEED(1),
    SPEED_BUMPS_PRESENT(2),
    SCHOOL(3),
    TIME_DEPENDENT(4),
    APPROXIMATE_SEASONAL_TIME(5),
    LANE_DEPENDENT(6),
    RAIN(7),
    SNOW(8),
    FOG(9);

    public final int value;

    SpecialSpeedType(int i) {
        this.value = i;
    }
}
