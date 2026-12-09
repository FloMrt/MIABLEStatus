package com.here.sdk.maploader;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;

/* JADX INFO: loaded from: classes4.dex */
public final class SDKCache extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native SDKCache fromEngine(SDKNativeEngine sDKNativeEngine);

    private static native long make();

    public native void clearCache(SDKCacheCallback sDKCacheCallback);

    SDKCache() {
        this(make(), null);
        cacheThisInstance();
    }

    protected SDKCache(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.SDKCache.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SDKCache.disposeNativeHandle(j2);
            }
        });
    }
}
