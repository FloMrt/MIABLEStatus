package com.here.sdk.routing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CommonRouteOptions {
    public RouteOptions routeOptions = new RouteOptions();
    public RouteTextOptions textOptions = new RouteTextOptions();
    public AvoidanceOptions avoidanceOptions = new AvoidanceOptions();
    public AllowOptions allowOptions = new AllowOptions();
    public TollOptions tollOptions = new TollOptions();
    public List<MaxSpeedOnSegment> maxSpeedOnSegments = new ArrayList();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommonRouteOptions)) {
            return false;
        }
        CommonRouteOptions commonRouteOptions = (CommonRouteOptions) obj;
        return Objects.equals(this.routeOptions, commonRouteOptions.routeOptions) && Objects.equals(this.textOptions, commonRouteOptions.textOptions) && Objects.equals(this.avoidanceOptions, commonRouteOptions.avoidanceOptions) && Objects.equals(this.allowOptions, commonRouteOptions.allowOptions) && Objects.equals(this.tollOptions, commonRouteOptions.tollOptions) && Objects.equals(this.maxSpeedOnSegments, commonRouteOptions.maxSpeedOnSegments);
    }

    public int hashCode() {
        RouteOptions routeOptions = this.routeOptions;
        int iHashCode = (217 + (routeOptions != null ? routeOptions.hashCode() : 0)) * 31;
        RouteTextOptions routeTextOptions = this.textOptions;
        int iHashCode2 = (iHashCode + (routeTextOptions != null ? routeTextOptions.hashCode() : 0)) * 31;
        AvoidanceOptions avoidanceOptions = this.avoidanceOptions;
        int iHashCode3 = (iHashCode2 + (avoidanceOptions != null ? avoidanceOptions.hashCode() : 0)) * 31;
        AllowOptions allowOptions = this.allowOptions;
        int iHashCode4 = (iHashCode3 + (allowOptions != null ? allowOptions.hashCode() : 0)) * 31;
        TollOptions tollOptions = this.tollOptions;
        int iHashCode5 = (iHashCode4 + (tollOptions != null ? tollOptions.hashCode() : 0)) * 31;
        List<MaxSpeedOnSegment> list = this.maxSpeedOnSegments;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }
}
