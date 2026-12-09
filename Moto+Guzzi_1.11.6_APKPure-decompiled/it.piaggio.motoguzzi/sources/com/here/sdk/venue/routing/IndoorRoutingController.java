package com.here.sdk.venue.routing;

import com.here.NativeBase;
import com.here.sdk.mapview.MapViewBase;
import com.here.sdk.routing.Route;
import com.here.sdk.venue.control.VenueMap;

/* JADX INFO: loaded from: classes4.dex */
public final class IndoorRoutingController extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(VenueMap venueMap, MapViewBase mapViewBase);

    public native void hideRoute();

    public native void showRoute(Route route, IndoorRouteStyle indoorRouteStyle);

    public IndoorRoutingController(VenueMap venueMap, MapViewBase mapViewBase) {
        this(make(venueMap, mapViewBase), (Object) null);
        cacheThisInstance();
    }

    protected IndoorRoutingController(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.routing.IndoorRoutingController.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                IndoorRoutingController.disposeNativeHandle(j2);
            }
        });
    }
}
