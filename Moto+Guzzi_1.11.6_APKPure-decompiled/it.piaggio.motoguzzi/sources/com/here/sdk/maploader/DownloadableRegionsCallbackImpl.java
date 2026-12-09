package com.here.sdk.maploader;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class DownloadableRegionsCallbackImpl extends NativeBase implements DownloadableRegionsCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.DownloadableRegionsCallback
    public native void onCompleted(MapLoaderError mapLoaderError, List<Region> list);

    protected DownloadableRegionsCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.DownloadableRegionsCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DownloadableRegionsCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
