package com.here.sdk.prefetcher;

import com.here.sdk.maploader.MapLoaderError;

/* JADX INFO: loaded from: classes4.dex */
public interface MapDataSizeListener {
    void onSizeEstimated(MapLoaderError mapLoaderError, MapDataSize mapDataSize);
}
