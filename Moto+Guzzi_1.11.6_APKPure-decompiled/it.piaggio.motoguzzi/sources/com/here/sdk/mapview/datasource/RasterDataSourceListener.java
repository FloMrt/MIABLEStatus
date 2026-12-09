package com.here.sdk.mapview.datasource;

/* JADX INFO: loaded from: classes4.dex */
public interface RasterDataSourceListener {
    void onRasterDataSourceError(RasterDataSourceError rasterDataSourceError);

    void onRasterDataSourceReady();
}
