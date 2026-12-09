package com.here.sdk.routing;

/* JADX INFO: loaded from: classes4.dex */
public enum SectionTransportMode {
    CAR(0),
    TRUCK(1),
    PEDESTRIAN(2),
    FERRY(3),
    CAR_SHUTTLE_TRAIN(4),
    SCOOTER(5),
    BICYCLE(6),
    PUBLIC_TRANSIT(7),
    TAXI(8),
    BUS(9),
    PRIVATE_BUS(10);

    public final int value;

    SectionTransportMode(int i) {
        this.value = i;
    }
}
