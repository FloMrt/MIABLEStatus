package com.here.sdk.routing;

import java.util.Date;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RouteOptions {
    public int alternatives;
    public Date arrivalTime;
    public Date departureTime;
    public boolean enableRouteHandle;
    public boolean enableRouteLabels;
    public boolean enableTolls;
    public OptimizationMode optimizationMode;
    public boolean optimizeWaypointsOrder;
    public Double speedCapInMetersPerSecond;
    public TrafficOptimizationMode trafficOptimizationMode;

    public RouteOptions() {
        this.optimizationMode = OptimizationMode.FASTEST;
        this.alternatives = 0;
        this.departureTime = null;
        this.arrivalTime = null;
        this.speedCapInMetersPerSecond = null;
        this.enableRouteHandle = false;
        this.trafficOptimizationMode = TrafficOptimizationMode.TIME_DEPENDENT;
        this.enableTolls = false;
        this.optimizeWaypointsOrder = false;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode) {
        this.optimizationMode = optimizationMode;
        this.alternatives = 0;
        this.departureTime = null;
        this.arrivalTime = null;
        this.speedCapInMetersPerSecond = null;
        this.enableRouteHandle = false;
        this.trafficOptimizationMode = TrafficOptimizationMode.TIME_DEPENDENT;
        this.enableTolls = false;
        this.optimizeWaypointsOrder = false;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode, int i) {
        this.optimizationMode = optimizationMode;
        this.alternatives = i;
        this.departureTime = null;
        this.arrivalTime = null;
        this.speedCapInMetersPerSecond = null;
        this.enableRouteHandle = false;
        this.trafficOptimizationMode = TrafficOptimizationMode.TIME_DEPENDENT;
        this.enableTolls = false;
        this.optimizeWaypointsOrder = false;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode, int i, Date date) {
        this.optimizationMode = optimizationMode;
        this.alternatives = i;
        this.departureTime = date;
        this.arrivalTime = null;
        this.speedCapInMetersPerSecond = null;
        this.enableRouteHandle = false;
        this.trafficOptimizationMode = TrafficOptimizationMode.TIME_DEPENDENT;
        this.enableTolls = false;
        this.optimizeWaypointsOrder = false;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode, int i, Date date, Date date2) {
        this.optimizationMode = optimizationMode;
        this.alternatives = i;
        this.departureTime = date;
        this.arrivalTime = date2;
        this.speedCapInMetersPerSecond = null;
        this.enableRouteHandle = false;
        this.trafficOptimizationMode = TrafficOptimizationMode.TIME_DEPENDENT;
        this.enableTolls = false;
        this.optimizeWaypointsOrder = false;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode, int i, Date date, Date date2, Double d) {
        this.optimizationMode = optimizationMode;
        this.alternatives = i;
        this.departureTime = date;
        this.arrivalTime = date2;
        this.speedCapInMetersPerSecond = d;
        this.enableRouteHandle = false;
        this.trafficOptimizationMode = TrafficOptimizationMode.TIME_DEPENDENT;
        this.enableTolls = false;
        this.optimizeWaypointsOrder = false;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode, int i, Date date, Date date2, Double d, boolean z) {
        this.optimizationMode = optimizationMode;
        this.alternatives = i;
        this.departureTime = date;
        this.arrivalTime = date2;
        this.speedCapInMetersPerSecond = d;
        this.enableRouteHandle = z;
        this.trafficOptimizationMode = TrafficOptimizationMode.TIME_DEPENDENT;
        this.enableTolls = false;
        this.optimizeWaypointsOrder = false;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode, int i, Date date, Date date2, Double d, boolean z, TrafficOptimizationMode trafficOptimizationMode) {
        this.optimizationMode = optimizationMode;
        this.alternatives = i;
        this.departureTime = date;
        this.arrivalTime = date2;
        this.speedCapInMetersPerSecond = d;
        this.enableRouteHandle = z;
        this.trafficOptimizationMode = trafficOptimizationMode;
        this.enableTolls = false;
        this.optimizeWaypointsOrder = false;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode, int i, Date date, Date date2, Double d, boolean z, TrafficOptimizationMode trafficOptimizationMode, boolean z2) {
        this.optimizationMode = optimizationMode;
        this.alternatives = i;
        this.departureTime = date;
        this.arrivalTime = date2;
        this.speedCapInMetersPerSecond = d;
        this.enableRouteHandle = z;
        this.trafficOptimizationMode = trafficOptimizationMode;
        this.enableTolls = z2;
        this.optimizeWaypointsOrder = false;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode, int i, Date date, Date date2, Double d, boolean z, TrafficOptimizationMode trafficOptimizationMode, boolean z2, boolean z3) {
        this.optimizationMode = optimizationMode;
        this.alternatives = i;
        this.departureTime = date;
        this.arrivalTime = date2;
        this.speedCapInMetersPerSecond = d;
        this.enableRouteHandle = z;
        this.trafficOptimizationMode = trafficOptimizationMode;
        this.enableTolls = z2;
        this.optimizeWaypointsOrder = z3;
        this.enableRouteLabels = false;
    }

    public RouteOptions(OptimizationMode optimizationMode, int i, Date date, Date date2, Double d, boolean z, TrafficOptimizationMode trafficOptimizationMode, boolean z2, boolean z3, boolean z4) {
        this.optimizationMode = optimizationMode;
        this.alternatives = i;
        this.departureTime = date;
        this.arrivalTime = date2;
        this.speedCapInMetersPerSecond = d;
        this.enableRouteHandle = z;
        this.trafficOptimizationMode = trafficOptimizationMode;
        this.enableTolls = z2;
        this.optimizeWaypointsOrder = z3;
        this.enableRouteLabels = z4;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RouteOptions)) {
            return false;
        }
        RouteOptions routeOptions = (RouteOptions) obj;
        return Objects.equals(this.optimizationMode, routeOptions.optimizationMode) && this.alternatives == routeOptions.alternatives && Objects.equals(this.departureTime, routeOptions.departureTime) && Objects.equals(this.arrivalTime, routeOptions.arrivalTime) && Objects.equals(this.speedCapInMetersPerSecond, routeOptions.speedCapInMetersPerSecond) && this.enableRouteHandle == routeOptions.enableRouteHandle && Objects.equals(this.trafficOptimizationMode, routeOptions.trafficOptimizationMode) && this.enableTolls == routeOptions.enableTolls && this.optimizeWaypointsOrder == routeOptions.optimizeWaypointsOrder && this.enableRouteLabels == routeOptions.enableRouteLabels;
    }

    public int hashCode() {
        OptimizationMode optimizationMode = this.optimizationMode;
        int iHashCode = (((217 + (optimizationMode != null ? optimizationMode.hashCode() : 0)) * 31) + this.alternatives) * 31;
        Date date = this.departureTime;
        int iHashCode2 = (iHashCode + (date != null ? date.hashCode() : 0)) * 31;
        Date date2 = this.arrivalTime;
        int iHashCode3 = (iHashCode2 + (date2 != null ? date2.hashCode() : 0)) * 31;
        Double d = this.speedCapInMetersPerSecond;
        int iHashCode4 = (((iHashCode3 + (d != null ? d.hashCode() : 0)) * 31) + (this.enableRouteHandle ? 79 : 97)) * 31;
        TrafficOptimizationMode trafficOptimizationMode = this.trafficOptimizationMode;
        return ((((((iHashCode4 + (trafficOptimizationMode != null ? trafficOptimizationMode.hashCode() : 0)) * 31) + (this.enableTolls ? 79 : 97)) * 31) + (this.optimizeWaypointsOrder ? 79 : 97)) * 31) + (this.enableRouteLabels ? 79 : 97);
    }
}
