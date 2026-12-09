package com.here.sdk.venue.routing;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;

/* JADX INFO: loaded from: classes4.dex */
public final class IndoorWaypoint extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(GeoCoordinates geoCoordinates);

    private static native long make(GeoCoordinates geoCoordinates, String str, String str2);

    public native GeoCoordinates getCoordinates();

    public native String getLevelId();

    public native String getVenueId();

    public IndoorWaypoint(GeoCoordinates geoCoordinates, String str, String str2) {
        this(make(geoCoordinates, str, str2), null);
        cacheThisInstance();
    }

    public IndoorWaypoint(GeoCoordinates geoCoordinates) {
        this(make(geoCoordinates), null);
        cacheThisInstance();
    }

    protected IndoorWaypoint(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.routing.IndoorWaypoint.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                IndoorWaypoint.disposeNativeHandle(j2);
            }
        });
    }
}
