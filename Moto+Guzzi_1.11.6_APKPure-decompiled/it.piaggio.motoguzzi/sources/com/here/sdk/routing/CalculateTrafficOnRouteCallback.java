package com.here.sdk.routing;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface CalculateTrafficOnRouteCallback {
    void onTrafficOnRouteCalculated(RoutingError routingError, TrafficOnRoute trafficOnRoute);
}
