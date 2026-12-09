package com.here.sdk.prefetcher;

import com.here.NativeBase;
import com.here.sdk.maploader.MapLoaderError;

/* JADX INFO: loaded from: classes4.dex */
class MapDataSizeListenerImpl extends NativeBase implements MapDataSizeListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.prefetcher.MapDataSizeListener
    public native void onSizeEstimated(MapLoaderError mapLoaderError, MapDataSize mapDataSize);

    protected MapDataSizeListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.prefetcher.MapDataSizeListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapDataSizeListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
