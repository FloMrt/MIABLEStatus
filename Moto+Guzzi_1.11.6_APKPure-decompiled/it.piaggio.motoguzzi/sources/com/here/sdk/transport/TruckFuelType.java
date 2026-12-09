package com.here.sdk.transport;

/* JADX INFO: loaded from: classes4.dex */
public enum TruckFuelType {
    CNG(1),
    DIESEL(2),
    HYDROGEN(3),
    LNG(4);

    public final int value;

    TruckFuelType(int i) {
        this.value = i;
    }
}
