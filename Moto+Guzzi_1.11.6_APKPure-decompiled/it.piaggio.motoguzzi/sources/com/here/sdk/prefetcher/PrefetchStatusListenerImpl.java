package com.here.sdk.prefetcher;

import com.here.NativeBase;
import com.here.sdk.maploader.MapLoaderError;

/* JADX INFO: loaded from: classes4.dex */
class PrefetchStatusListenerImpl extends NativeBase implements PrefetchStatusListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.prefetcher.PrefetchStatusListener
    public native void onComplete(MapLoaderError mapLoaderError);

    @Override // com.here.sdk.prefetcher.PrefetchStatusListener
    public native void onProgress(int i);

    protected PrefetchStatusListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.prefetcher.PrefetchStatusListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PrefetchStatusListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
