package com.here.sdk.mapdata;

/* JADX INFO: loaded from: classes4.dex */
public enum HeadlightsRequirement {
    ALWAYS_ON(0),
    HALF_HOUR_AFTER_SUNSET_HALF_HOUR_BEFORE_SUNRISE(1),
    WHEN_WINDSHIELD_VIPERS_ON(2),
    LOW_VISIBILITY(3);

    public final int value;

    HeadlightsRequirement(int i) {
        this.value = i;
    }
}
