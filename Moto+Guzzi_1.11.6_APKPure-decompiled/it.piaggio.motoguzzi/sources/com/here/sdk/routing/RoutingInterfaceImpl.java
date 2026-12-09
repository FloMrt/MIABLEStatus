package com.here.sdk.routing;

import com.here.NativeBase;
import com.here.sdk.core.threading.TaskHandle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class RoutingInterfaceImpl extends NativeBase implements RoutingInterface {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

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

    @Override // com.here.sdk.routing.RoutingInterface
    public native TaskHandle returnToRoute(Route route, Waypoint waypoint, int i, int i2, CalculateRouteCallback calculateRouteCallback);

    protected RoutingInterfaceImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.RoutingInterfaceImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RoutingInterfaceImpl.disposeNativeHandle(j2);
            }
        });
    }
}
