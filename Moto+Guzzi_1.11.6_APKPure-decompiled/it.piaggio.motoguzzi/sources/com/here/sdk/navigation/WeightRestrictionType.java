package com.here.sdk.navigation;

/* JADX INFO: loaded from: classes4.dex */
public enum WeightRestrictionType {
    TRUCK_WEIGHT(0),
    WEIGHT_PER_AXLE(1),
    PAYLOAD_CAPACITY(2);

    public final int value;

    WeightRestrictionType(int i) {
        this.value = i;
    }
}
