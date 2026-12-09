package com.here.sdk.routing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ScooterOptions {
    public RouteOptions routeOptions = new RouteOptions();
    public RouteTextOptions textOptions = new RouteTextOptions();
    public AvoidanceOptions avoidanceOptions = new AvoidanceOptions();
    public TollOptions tollOptions = new TollOptions();
    public int occupantsNumber = 1;
    public String lastCharacterOfLicensePlate = null;
    public List<MaxSpeedOnSegment> maxSpeedOnSegments = new ArrayList();
    public boolean allowHighway = false;
    public Integer engineSizeInCubicCentimeters = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScooterOptions)) {
            return false;
        }
        ScooterOptions scooterOptions = (ScooterOptions) obj;
        return Objects.equals(this.routeOptions, scooterOptions.routeOptions) && Objects.equals(this.textOptions, scooterOptions.textOptions) && Objects.equals(this.avoidanceOptions, scooterOptions.avoidanceOptions) && Objects.equals(this.tollOptions, scooterOptions.tollOptions) && this.occupantsNumber == scooterOptions.occupantsNumber && Objects.equals(this.lastCharacterOfLicensePlate, scooterOptions.lastCharacterOfLicensePlate) && Objects.equals(this.maxSpeedOnSegments, scooterOptions.maxSpeedOnSegments) && this.allowHighway == scooterOptions.allowHighway && Objects.equals(this.engineSizeInCubicCentimeters, scooterOptions.engineSizeInCubicCentimeters);
    }

    public int hashCode() {
        RouteOptions routeOptions = this.routeOptions;
        int iHashCode = (217 + (routeOptions != null ? routeOptions.hashCode() : 0)) * 31;
        RouteTextOptions routeTextOptions = this.textOptions;
        int iHashCode2 = (iHashCode + (routeTextOptions != null ? routeTextOptions.hashCode() : 0)) * 31;
        AvoidanceOptions avoidanceOptions = this.avoidanceOptions;
        int iHashCode3 = (iHashCode2 + (avoidanceOptions != null ? avoidanceOptions.hashCode() : 0)) * 31;
        TollOptions tollOptions = this.tollOptions;
        int iHashCode4 = (((iHashCode3 + (tollOptions != null ? tollOptions.hashCode() : 0)) * 31) + this.occupantsNumber) * 31;
        String str = this.lastCharacterOfLicensePlate;
        int iHashCode5 = (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31;
        List<MaxSpeedOnSegment> list = this.maxSpeedOnSegments;
        int iHashCode6 = (((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31) + (this.allowHighway ? 79 : 97)) * 31;
        Integer num = this.engineSizeInCubicCentimeters;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }
}
