package com.here.sdk.venue.routing;

import com.here.sdk.routing.Route;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface CalculateIndoorRouteCallback {
    void onIndoorRouteCalculated(IndoorRoutingError indoorRoutingError, List<Route> list);
}
