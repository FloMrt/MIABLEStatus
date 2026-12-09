package com.here.sdk.routing;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;
import com.here.sdk.traffic.TrafficDataProvider;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class OfflineRoutingEngine extends NativeBase implements RoutingInterface {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine, OfflineRoutingEngineOptions offlineRoutingEngineOptions) throws InstantiationErrorException;

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, BicycleOptions bicycleOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, BusOptions busOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, CarOptions carOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, EVCarOptions eVCarOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, EVTruckOptions eVTruckOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, PedestrianOptions pedestrianOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, PrivateBusOptions privateBusOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, RoutingOptions routingOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, ScooterOptions scooterOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, TaxiOptions taxiOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle calculateRoute(List<Waypoint> list, TruckOptions truckOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native void dispose();

    public native TrafficDataProvider getTrafficDataProvider();

    public native TaskHandle importRoute(RouteHandle routeHandle, RefreshRouteOptions refreshRouteOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(RouteHandle routeHandle, RoutingOptions routingOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle returnToRoute(Route route, Waypoint waypoint, int i, int i2, CalculateRouteCallback calculateRouteCallback);

    public native void setTrafficDataProvider(TrafficDataProvider trafficDataProvider);

    public OfflineRoutingEngine() throws InstantiationErrorException {
        this(make(), (Object) null);
        cacheThisInstance();
    }

    public OfflineRoutingEngine(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), (Object) null);
        cacheThisInstance();
    }

    public OfflineRoutingEngine(SDKNativeEngine sDKNativeEngine, OfflineRoutingEngineOptions offlineRoutingEngineOptions) throws InstantiationErrorException {
        this(make(sDKNativeEngine, offlineRoutingEngineOptions), (Object) null);
        cacheThisInstance();
    }

    protected OfflineRoutingEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.OfflineRoutingEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                OfflineRoutingEngine.disposeNativeHandle(j2);
            }
        });
    }
}
