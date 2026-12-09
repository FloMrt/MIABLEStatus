package com.here.sdk.routing;

import com.here.NativeBase;
import com.here.sdk.core.Location;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class RoutingEngine extends NativeBase implements RoutingInterface {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine, RoutingConnectionSettings routingConnectionSettings) throws InstantiationErrorException;

    private static native long make(RoutingConnectionSettings routingConnectionSettings) throws InstantiationErrorException;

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

    public native TaskHandle calculateTrafficOnRoute(Route route, int i, int i2, double d, CalculateTrafficOnRouteCallback calculateTrafficOnRouteCallback);

    public native TaskHandle calculateTrafficOnRoute(Route route, int i, int i2, CalculateTrafficOnRouteCallback calculateTrafficOnRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native void dispose();

    native String getLocalJsonResponse();

    public native TaskHandle importRoute(RouteHandle routeHandle, RefreshRouteOptions refreshRouteOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(RouteHandle routeHandle, RoutingOptions routingOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, BicycleOptions bicycleOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, BusOptions busOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, CarOptions carOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, EVCarOptions eVCarOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, EVTruckOptions eVTruckOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, PedestrianOptions pedestrianOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, PrivateBusOptions privateBusOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, RoutingOptions routingOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, ScooterOptions scooterOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, TaxiOptions taxiOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, TruckOptions truckOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, BicycleOptions bicycleOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, BusOptions busOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, CarOptions carOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, EVCarOptions eVCarOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, EVTruckOptions eVTruckOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, PedestrianOptions pedestrianOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, PrivateBusOptions privateBusOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, RoutingOptions routingOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, ScooterOptions scooterOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, TaxiOptions taxiOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle importRoute(List<Location> list, List<RouteStop> list2, TruckOptions truckOptions, CalculateRouteCallback calculateRouteCallback);

    native boolean isTestEnv();

    public native TaskHandle refreshRoute(RouteHandle routeHandle, Waypoint waypoint, RefreshRouteOptions refreshRouteOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle refreshRoute(RouteHandle routeHandle, Waypoint waypoint, RoutingOptions routingOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle refreshRoute(RouteHandle routeHandle, Waypoint waypoint, Integer num, Integer num2, RefreshRouteOptions refreshRouteOptions, CalculateRouteCallback calculateRouteCallback);

    public native TaskHandle refreshRoute(RouteHandle routeHandle, Waypoint waypoint, Integer num, Integer num2, RoutingOptions routingOptions, CalculateRouteCallback calculateRouteCallback);

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle returnToRoute(Route route, Waypoint waypoint, int i, int i2, CalculateRouteCallback calculateRouteCallback);

    public native RoutingError setCustomOption(String str, String str2);

    native void setLocalJsonResponse(String str);

    native void setTestEnv(boolean z);

    public RoutingEngine() throws InstantiationErrorException {
        this(make(), (Object) null);
        cacheThisInstance();
    }

    public RoutingEngine(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), (Object) null);
        cacheThisInstance();
    }

    public RoutingEngine(RoutingConnectionSettings routingConnectionSettings) throws InstantiationErrorException {
        this(make(routingConnectionSettings), (Object) null);
        cacheThisInstance();
    }

    public RoutingEngine(SDKNativeEngine sDKNativeEngine, RoutingConnectionSettings routingConnectionSettings) throws InstantiationErrorException {
        this(make(sDKNativeEngine, routingConnectionSettings), (Object) null);
        cacheThisInstance();
    }

    protected RoutingEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.RoutingEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RoutingEngine.disposeNativeHandle(j2);
            }
        });
    }
}
