package com.here.sdk.venue.routing;

import com.here.NativeBase;
import com.here.sdk.venue.service.VenueService;

/* JADX INFO: loaded from: classes4.dex */
public final class IndoorRoutingEngine extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(VenueService venueService);

    public native void calculateRoute(IndoorWaypoint indoorWaypoint, IndoorWaypoint indoorWaypoint2, IndoorRouteOptions indoorRouteOptions, CalculateIndoorRouteCallback calculateIndoorRouteCallback);

    public IndoorRoutingEngine(VenueService venueService) {
        this(make(venueService), null);
        cacheThisInstance();
    }

    protected IndoorRoutingEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.routing.IndoorRoutingEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                IndoorRoutingEngine.disposeNativeHandle(j2);
            }
        });
    }
}
