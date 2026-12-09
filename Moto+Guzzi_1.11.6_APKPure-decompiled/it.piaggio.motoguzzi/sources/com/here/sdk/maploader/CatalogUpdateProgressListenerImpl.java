package com.here.sdk.maploader;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class CatalogUpdateProgressListenerImpl extends NativeBase implements CatalogUpdateProgressListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.CatalogUpdateProgressListener
    public native void onComplete(MapLoaderError mapLoaderError);

    @Override // com.here.sdk.maploader.CatalogUpdateProgressListener
    public native void onPause(MapLoaderError mapLoaderError);

    @Override // com.here.sdk.maploader.CatalogUpdateProgressListener
    public native void onProgress(RegionId regionId, int i);

    @Override // com.here.sdk.maploader.CatalogUpdateProgressListener
    public native void onResume();

    protected CatalogUpdateProgressListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.CatalogUpdateProgressListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CatalogUpdateProgressListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
