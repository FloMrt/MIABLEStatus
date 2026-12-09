package com.here.sdk.maploader;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface DeletedRegionsCallback {
    void onCompleted(MapLoaderError mapLoaderError, List<RegionId> list);
}
