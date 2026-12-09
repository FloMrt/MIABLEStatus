package com.here.sdk.maploader;

/* JADX INFO: loaded from: classes4.dex */
public interface MapUpdateProgressListener {
    void onComplete(MapLoaderError mapLoaderError);

    void onPause(MapLoaderError mapLoaderError);

    void onProgress(RegionId regionId, int i);

    void onResume();
}
