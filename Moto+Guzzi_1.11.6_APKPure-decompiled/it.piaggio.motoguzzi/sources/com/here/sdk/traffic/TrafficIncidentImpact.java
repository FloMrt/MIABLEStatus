package com.here.sdk.traffic;

/* JADX INFO: loaded from: classes4.dex */
public enum TrafficIncidentImpact {
    CRITICAL(0),
    MAJOR(1),
    MINOR(2),
    LOW(3),
    UNKNOWN(4);

    public final int value;

    TrafficIncidentImpact(int i) {
        this.value = i;
    }
}
