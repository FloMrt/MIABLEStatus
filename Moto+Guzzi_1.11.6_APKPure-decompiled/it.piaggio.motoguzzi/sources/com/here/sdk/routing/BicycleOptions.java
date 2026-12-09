package com.here.sdk.routing;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class BicycleOptions {
    public RouteOptions routeOptions = new RouteOptions();
    public RouteTextOptions textOptions = new RouteTextOptions();
    public AvoidanceOptions avoidanceOptions = new AvoidanceOptions();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BicycleOptions)) {
            return false;
        }
        BicycleOptions bicycleOptions = (BicycleOptions) obj;
        return Objects.equals(this.routeOptions, bicycleOptions.routeOptions) && Objects.equals(this.textOptions, bicycleOptions.textOptions) && Objects.equals(this.avoidanceOptions, bicycleOptions.avoidanceOptions);
    }

    public int hashCode() {
        RouteOptions routeOptions = this.routeOptions;
        int iHashCode = (217 + (routeOptions != null ? routeOptions.hashCode() : 0)) * 31;
        RouteTextOptions routeTextOptions = this.textOptions;
        int iHashCode2 = (iHashCode + (routeTextOptions != null ? routeTextOptions.hashCode() : 0)) * 31;
        AvoidanceOptions avoidanceOptions = this.avoidanceOptions;
        return iHashCode2 + (avoidanceOptions != null ? avoidanceOptions.hashCode() : 0);
    }
}
