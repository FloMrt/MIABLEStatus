package com.here.sdk.trafficawarenavigation;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.navigation.MapMatchedLocation;
import com.here.sdk.routing.RefreshRouteOptions;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.RouteHandle;
import com.here.sdk.routing.RoutingOptions;
import com.here.sdk.routing.Waypoint;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class DynamicRoutingEngine extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(SDKNativeEngine sDKNativeEngine, DynamicRoutingEngineOptions dynamicRoutingEngineOptions) throws InstantiationErrorException;

    private static native long make(DynamicRoutingEngineOptions dynamicRoutingEngineOptions) throws InstantiationErrorException;

    public native void start(Route route, DynamicRoutingListener dynamicRoutingListener) throws StartException;

    public native void start(RouteHandle routeHandle, List<Waypoint> list, RefreshRouteOptions refreshRouteOptions, DynamicRoutingListener dynamicRoutingListener) throws StartException;

    public native void start(RouteHandle routeHandle, List<Waypoint> list, RoutingOptions routingOptions, DynamicRoutingListener dynamicRoutingListener) throws StartException;

    public native void stop();

    public native void updateCurrentLocation(MapMatchedLocation mapMatchedLocation, int i);

    public enum StartError {
        INTERNAL_ERROR(0),
        MISSING_ROUTE(1),
        MISSING_ROUTE_HANDLE(2),
        MISSING_LISTENER(3),
        TOO_FEW_WAYPOINTS(4),
        INVALID_REFRESH_ROUTE_OPTIONS(5);

        public final int value;

        StartError(int i) {
            this.value = i;
        }
    }

    public static final class StartException extends Exception {
        public final StartError error;

        public StartException(StartError startError) {
            super(startError.toString());
            this.error = startError;
        }
    }

    public DynamicRoutingEngine(DynamicRoutingEngineOptions dynamicRoutingEngineOptions) throws InstantiationErrorException {
        this(make(dynamicRoutingEngineOptions), (Object) null);
        cacheThisInstance();
    }

    public DynamicRoutingEngine(SDKNativeEngine sDKNativeEngine, DynamicRoutingEngineOptions dynamicRoutingEngineOptions) throws InstantiationErrorException {
        this(make(sDKNativeEngine, dynamicRoutingEngineOptions), (Object) null);
        cacheThisInstance();
    }

    protected DynamicRoutingEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.trafficawarenavigation.DynamicRoutingEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DynamicRoutingEngine.disposeNativeHandle(j2);
            }
        });
    }
}
