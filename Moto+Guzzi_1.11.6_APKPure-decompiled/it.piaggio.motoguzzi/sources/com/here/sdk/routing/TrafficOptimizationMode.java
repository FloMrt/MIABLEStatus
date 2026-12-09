package com.here.sdk.routing;

/* JADX INFO: loaded from: classes4.dex */
public enum TrafficOptimizationMode {
    TIME_DEPENDENT(0),
    LONG_TERM_CLOSURES_ONLY(1),
    DISABLED(2);

    public final int value;

    TrafficOptimizationMode(int i) {
        this.value = i;
    }
}
