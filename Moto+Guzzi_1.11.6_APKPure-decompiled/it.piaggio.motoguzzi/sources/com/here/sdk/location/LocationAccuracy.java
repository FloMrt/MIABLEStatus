package com.here.sdk.location;

/* JADX INFO: loaded from: classes4.dex */
public enum LocationAccuracy {
    BEST_AVAILABLE(0),
    SUB_METER_NAVIGATION(1),
    NAVIGATION(2),
    TENS_OF_METERS(3),
    HUNDREDS_OF_METERS(4),
    KILOMETERS(5);

    public final int value;

    LocationAccuracy(int i) {
        this.value = i;
    }
}
