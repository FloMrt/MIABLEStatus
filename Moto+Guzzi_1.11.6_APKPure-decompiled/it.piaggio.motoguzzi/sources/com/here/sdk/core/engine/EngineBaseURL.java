package com.here.sdk.core.engine;

/* JADX INFO: loaded from: classes4.dex */
public enum EngineBaseURL {
    SEARCH_ENGINE(0),
    ROUTING_ENGINE(1),
    AUTHENTICATION(2),
    DS_PROXY(3),
    TRAFFIC_DATA(4),
    TRAFFIC_VECTOR_TILE_SERVICE(5),
    RASTER_TILE_SERVICE(6),
    ISOLINE_ROUTING_ENGINE(7);

    public final int value;

    EngineBaseURL(int i) {
        this.value = i;
    }
}
