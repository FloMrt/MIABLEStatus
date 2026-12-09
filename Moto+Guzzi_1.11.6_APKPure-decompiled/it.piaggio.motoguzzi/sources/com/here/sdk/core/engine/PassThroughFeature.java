package com.here.sdk.core.engine;

/* JADX INFO: loaded from: classes4.dex */
public enum PassThroughFeature {
    TRAFFIC_DATA(0),
    TRAFFIC_TILES_FLOW(1),
    TRAFFIC_TILES_INCIDENTS(2),
    ONLINE_ROUTING(3),
    ONLINE_SEARCH(4);

    public final int value;

    PassThroughFeature(int i) {
        this.value = i;
    }
}
