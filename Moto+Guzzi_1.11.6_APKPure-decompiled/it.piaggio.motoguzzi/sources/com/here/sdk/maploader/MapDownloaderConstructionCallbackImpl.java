package com.here.sdk.maploader;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class MapDownloaderConstructionCallbackImpl extends NativeBase implements MapDownloaderConstructionCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.MapDownloaderConstructionCallback
    public native void onMapDownloaderConstructedCompleted(MapDownloader mapDownloader);

    protected MapDownloaderConstructionCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.MapDownloaderConstructionCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapDownloaderConstructionCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
