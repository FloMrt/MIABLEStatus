package com.here.sdk.maploader;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface DownloadRegionsStatusListener {
    void onDownloadRegionsComplete(MapLoaderError mapLoaderError, List<RegionId> list);

    void onPause(MapLoaderError mapLoaderError);

    void onProgress(RegionId regionId, int i);

    void onResume();
}
