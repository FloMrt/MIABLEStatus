package com.here.sdk.maploader;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class MapUpdateProgressListenerImpl extends NativeBase implements MapUpdateProgressListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.MapUpdateProgressListener
    public native void onComplete(MapLoaderError mapLoaderError);

    @Override // com.here.sdk.maploader.MapUpdateProgressListener
    public native void onPause(MapLoaderError mapLoaderError);

    @Override // com.here.sdk.maploader.MapUpdateProgressListener
    public native void onProgress(RegionId regionId, int i);

    @Override // com.here.sdk.maploader.MapUpdateProgressListener
    public native void onResume();

    protected MapUpdateProgressListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.MapUpdateProgressListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapUpdateProgressListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
