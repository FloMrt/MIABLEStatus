package com.here.sdk.maploader;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface CatalogsUpdateInfoCallback {
    void apply(MapLoaderError mapLoaderError, List<CatalogUpdateInfo> list);
}
