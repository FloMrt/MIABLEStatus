package com.here.sdk.routing;

import com.here.sdk.transport.CarSpecifications;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TaxiOptions {
    public boolean allowDriveThroughTaxiRoads;
    public AvoidanceOptions avoidanceOptions;
    public CarSpecifications carSpecifications;
    public String lastCharacterOfLicensePlate;
    public List<MaxSpeedOnSegment> maxSpeedOnSegments;
    public RouteOptions routeOptions;
    public RouteTextOptions textOptions;
    public TollOptions tollOptions;

    public TaxiOptions() {
        this.routeOptions = new RouteOptions();
        this.textOptions = new RouteTextOptions();
        this.avoidanceOptions = new AvoidanceOptions();
        this.tollOptions = new TollOptions();
        this.lastCharacterOfLicensePlate = null;
        this.maxSpeedOnSegments = new ArrayList();
        this.allowDriveThroughTaxiRoads = true;
        this.carSpecifications = new CarSpecifications();
    }

    public TaxiOptions(RouteOptions routeOptions, RouteTextOptions routeTextOptions, AvoidanceOptions avoidanceOptions) {
        this.routeOptions = routeOptions;
        this.textOptions = routeTextOptions;
        this.avoidanceOptions = avoidanceOptions;
        this.tollOptions = new TollOptions();
        this.lastCharacterOfLicensePlate = null;
        this.maxSpeedOnSegments = new ArrayList();
        this.allowDriveThroughTaxiRoads = true;
        this.carSpecifications = new CarSpecifications();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TaxiOptions)) {
            return false;
        }
        TaxiOptions taxiOptions = (TaxiOptions) obj;
        return Objects.equals(this.routeOptions, taxiOptions.routeOptions) && Objects.equals(this.textOptions, taxiOptions.textOptions) && Objects.equals(this.avoidanceOptions, taxiOptions.avoidanceOptions) && Objects.equals(this.tollOptions, taxiOptions.tollOptions) && Objects.equals(this.lastCharacterOfLicensePlate, taxiOptions.lastCharacterOfLicensePlate) && Objects.equals(this.maxSpeedOnSegments, taxiOptions.maxSpeedOnSegments) && this.allowDriveThroughTaxiRoads == taxiOptions.allowDriveThroughTaxiRoads && Objects.equals(this.carSpecifications, taxiOptions.carSpecifications);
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
        String str = this.lastCharacterOfLicensePlate;
        int iHashCode5 = (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31;
        List<MaxSpeedOnSegment> list = this.maxSpeedOnSegments;
        int iHashCode6 = (((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + (this.allowDriveThroughTaxiRoads ? 79 : 97)) * 31;
        CarSpecifications carSpecifications = this.carSpecifications;
        return iHashCode6 + (carSpecifications != null ? carSpecifications.hashCode() : 0);
    }
}
