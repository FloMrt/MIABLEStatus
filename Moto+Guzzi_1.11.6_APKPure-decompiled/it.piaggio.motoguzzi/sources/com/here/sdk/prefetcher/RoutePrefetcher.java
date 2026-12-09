package com.here.sdk.prefetcher;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.GeoCorridor;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.threading.TaskHandle;
import com.here.sdk.navigation.NavigatorInterface;

/* JADX INFO: loaded from: classes4.dex */
public final class RoutePrefetcher extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(SDKNativeEngine sDKNativeEngine);

    public native int getPrefetchCorridorLengthMeters();

    @Deprecated
    public native void prefetchAroundLocationWithRadius(GeoCoordinates geoCoordinates, Double d);

    public native void prefetchAroundRouteOnIntervals(NavigatorInterface navigatorInterface);

    public native TaskHandle prefetchGeoCorridor(GeoCorridor geoCorridor, PrefetchStatusListener prefetchStatusListener);

    native void releaseAllProtectedTiles();

    public native void setPrefetchCorridorLengthMeters(int i);

    public native void stopPrefetchAroundRoute();

    public RoutePrefetcher(SDKNativeEngine sDKNativeEngine) {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected RoutePrefetcher(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.prefetcher.RoutePrefetcher.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RoutePrefetcher.disposeNativeHandle(j2);
            }
        });
    }
}
