package com.here.sdk.maploader;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface DownloadableRegionsCallback {
    void onCompleted(MapLoaderError mapLoaderError, List<Region> list);
}
