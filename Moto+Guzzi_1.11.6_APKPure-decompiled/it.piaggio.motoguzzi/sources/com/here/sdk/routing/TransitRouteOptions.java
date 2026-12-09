package com.here.sdk.routing;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TransitRouteOptions {
    public Date departureTime = null;
    public Date arrivalTime = null;
    public int alternatives = 0;
    public Integer changes = null;
    public TransitModeFilter modeFilter = TransitModeFilter.INCLUDE;
    public List<TransitMode> modes = new ArrayList();
    public double pedestrianSpeedInMetersPerSecond = 1.0d;
    public int pedestrianMaxDistanceInMeters = 2000;
    public RouteTextOptions textOptions = new RouteTextOptions();

    public static native TransitRouteOptions fromDefaultParameterConfiguration();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TransitRouteOptions)) {
            return false;
        }
        TransitRouteOptions transitRouteOptions = (TransitRouteOptions) obj;
        return Objects.equals(this.departureTime, transitRouteOptions.departureTime) && Objects.equals(this.arrivalTime, transitRouteOptions.arrivalTime) && this.alternatives == transitRouteOptions.alternatives && Objects.equals(this.changes, transitRouteOptions.changes) && Objects.equals(this.modeFilter, transitRouteOptions.modeFilter) && Objects.equals(this.modes, transitRouteOptions.modes) && Double.compare(this.pedestrianSpeedInMetersPerSecond, transitRouteOptions.pedestrianSpeedInMetersPerSecond) == 0 && this.pedestrianMaxDistanceInMeters == transitRouteOptions.pedestrianMaxDistanceInMeters && Objects.equals(this.textOptions, transitRouteOptions.textOptions);
    }

    public int hashCode() {
        Date date = this.departureTime;
        int iHashCode = (217 + (date != null ? date.hashCode() : 0)) * 31;
        Date date2 = this.arrivalTime;
        int iHashCode2 = (((iHashCode + (date2 != null ? date2.hashCode() : 0)) * 31) + this.alternatives) * 31;
        Integer num = this.changes;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        TransitModeFilter transitModeFilter = this.modeFilter;
        int iHashCode4 = (iHashCode3 + (transitModeFilter != null ? transitModeFilter.hashCode() : 0)) * 31;
        List<TransitMode> list = this.modes;
        int iHashCode5 = (((((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.pedestrianSpeedInMetersPerSecond) ^ (Double.doubleToLongBits(this.pedestrianSpeedInMetersPerSecond) >>> 32)))) * 31) + this.pedestrianMaxDistanceInMeters) * 31;
        RouteTextOptions routeTextOptions = this.textOptions;
        return iHashCode5 + (routeTextOptions != null ? routeTextOptions.hashCode() : 0);
    }
}
