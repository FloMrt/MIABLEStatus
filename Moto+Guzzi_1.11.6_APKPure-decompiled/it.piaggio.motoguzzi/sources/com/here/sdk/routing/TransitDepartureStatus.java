package com.here.sdk.routing;

/* JADX INFO: loaded from: classes4.dex */
public enum TransitDepartureStatus {
    SCHEDULED(0),
    CANCELLED(1),
    ADDITIONAL(2),
    REPLACED(3);

    public final int value;

    TransitDepartureStatus(int i) {
        this.value = i;
    }
}
