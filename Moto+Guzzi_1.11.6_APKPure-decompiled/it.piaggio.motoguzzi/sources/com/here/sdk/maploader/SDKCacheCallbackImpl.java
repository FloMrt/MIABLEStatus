package com.here.sdk.maploader;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class SDKCacheCallbackImpl extends NativeBase implements SDKCacheCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.SDKCacheCallback
    public native void onCompleted(MapLoaderError mapLoaderError);

    protected SDKCacheCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.SDKCacheCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SDKCacheCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
