package com.here.sdk.mapview.datasource;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class RasterDataSourceListenerImpl extends NativeBase implements RasterDataSourceListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.mapview.datasource.RasterDataSourceListener
    public native void onRasterDataSourceError(RasterDataSourceError rasterDataSourceError);

    @Override // com.here.sdk.mapview.datasource.RasterDataSourceListener
    public native void onRasterDataSourceReady();

    protected RasterDataSourceListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.RasterDataSourceListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RasterDataSourceListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
