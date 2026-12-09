package com.here.sdk.routing;

import com.here.sdk.transport.BusSpecifications;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class PrivateBusOptions {
    public RouteOptions routeOptions = new RouteOptions();
    public RouteTextOptions textOptions = new RouteTextOptions();
    public AvoidanceOptions avoidanceOptions = new AvoidanceOptions();
    public TollOptions tollOptions = new TollOptions();
    public AllowOptions allowOptions = new AllowOptions();
    public int occupantsNumber = 1;
    public String lastCharacterOfLicensePlate = null;
    public List<MaxSpeedOnSegment> maxSpeedOnSegments = new ArrayList();
    public BusSpecifications busSpecifications = new BusSpecifications();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrivateBusOptions)) {
            return false;
        }
        PrivateBusOptions privateBusOptions = (PrivateBusOptions) obj;
        return Objects.equals(this.routeOptions, privateBusOptions.routeOptions) && Objects.equals(this.textOptions, privateBusOptions.textOptions) && Objects.equals(this.avoidanceOptions, privateBusOptions.avoidanceOptions) && Objects.equals(this.tollOptions, privateBusOptions.tollOptions) && Objects.equals(this.allowOptions, privateBusOptions.allowOptions) && this.occupantsNumber == privateBusOptions.occupantsNumber && Objects.equals(this.lastCharacterOfLicensePlate, privateBusOptions.lastCharacterOfLicensePlate) && Objects.equals(this.maxSpeedOnSegments, privateBusOptions.maxSpeedOnSegments) && Objects.equals(this.busSpecifications, privateBusOptions.busSpecifications);
    }

    public int hashCode() {
        RouteOptions routeOptions = this.routeOptions;
        int iHashCode = (217 + (routeOptions != null ? routeOptions.hashCode() : 0)) * 31;
        RouteTextOptions routeTextOptions = this.textOptions;
        int iHashCode2 = (iHashCode + (routeTextOptions != null ? routeTextOptions.hashCode() : 0)) * 31;
        AvoidanceOptions avoidanceOptions = this.avoidanceOptions;
        int iHashCode3 = (iHashCode2 + (avoidanceOptions != null ? avoidanceOptions.hashCode() : 0)) * 31;
        TollOptions tollOptions = this.tollOptions;
        int iHashCode4 = (iHashCode3 + (tollOptions != null ? tollOptions.hashCode() : 0)) * 31;
        AllowOptions allowOptions = this.allowOptions;
        int iHashCode5 = (((iHashCode4 + (allowOptions != null ? allowOptions.hashCode() : 0)) * 31) + this.occupantsNumber) * 31;
        String str = this.lastCharacterOfLicensePlate;
        int iHashCode6 = (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31;
        List<MaxSpeedOnSegment> list = this.maxSpeedOnSegments;
        int iHashCode7 = (iHashCode6 + (list != null ? list.hashCode() : 0)) * 31;
        BusSpecifications busSpecifications = this.busSpecifications;
        return iHashCode7 + (busSpecifications != null ? busSpecifications.hashCode() : 0);
    }
}
