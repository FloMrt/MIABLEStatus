package com.here.sdk.venue.routing;

import com.here.sdk.routing.RouteOptions;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class IndoorRouteOptions {
    public RouteOptions routeOptions = new RouteOptions();
    public VenueTransportMode transportMode = VenueTransportMode.PEDESTRIAN;
    public IndoorAvoidanceOptions indoorAvoidanceOptions = new IndoorAvoidanceOptions();
    public double speedInMetersPerSecond = 1.0d;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IndoorRouteOptions)) {
            return false;
        }
        IndoorRouteOptions indoorRouteOptions = (IndoorRouteOptions) obj;
        return Objects.equals(this.routeOptions, indoorRouteOptions.routeOptions) && Objects.equals(this.transportMode, indoorRouteOptions.transportMode) && Objects.equals(this.indoorAvoidanceOptions, indoorRouteOptions.indoorAvoidanceOptions) && Double.compare(this.speedInMetersPerSecond, indoorRouteOptions.speedInMetersPerSecond) == 0;
    }

    public int hashCode() {
        RouteOptions routeOptions = this.routeOptions;
        int iHashCode = (217 + (routeOptions != null ? routeOptions.hashCode() : 0)) * 31;
        VenueTransportMode venueTransportMode = this.transportMode;
        int iHashCode2 = (iHashCode + (venueTransportMode != null ? venueTransportMode.hashCode() : 0)) * 31;
        IndoorAvoidanceOptions indoorAvoidanceOptions = this.indoorAvoidanceOptions;
        return ((iHashCode2 + (indoorAvoidanceOptions != null ? indoorAvoidanceOptions.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.speedInMetersPerSecond) ^ (Double.doubleToLongBits(this.speedInMetersPerSecond) >>> 32)));
    }
}
