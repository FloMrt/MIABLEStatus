package com.here.sdk.mapdata;

/* JADX INFO: loaded from: classes4.dex */
public final class MapDataLoaderException extends Exception {
    public final MapDataLoaderErrorCode error;

    public MapDataLoaderException(MapDataLoaderErrorCode mapDataLoaderErrorCode) {
        super(mapDataLoaderErrorCode.toString());
        this.error = mapDataLoaderErrorCode;
    }
}
