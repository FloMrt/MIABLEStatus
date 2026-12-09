package com.here.sdk.prefetcher;

import com.here.NativeBase;
import com.here.sdk.core.GeoPolygon;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.threading.TaskHandle;

/* JADX INFO: loaded from: classes4.dex */
public final class PolygonPrefetcher extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(SDKNativeEngine sDKNativeEngine);

    public native TaskHandle estimateMapDataSize(GeoPolygon geoPolygon, MapDataSizeListener mapDataSizeListener);

    public native TaskHandle prefetch(GeoPolygon geoPolygon, PrefetchStatusListener prefetchStatusListener);

    public PolygonPrefetcher(SDKNativeEngine sDKNativeEngine) {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected PolygonPrefetcher(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.prefetcher.PolygonPrefetcher.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PolygonPrefetcher.disposeNativeHandle(j2);
            }
        });
    }
}
