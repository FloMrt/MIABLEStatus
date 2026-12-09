package com.here.sdk.routing;

import com.here.sdk.transport.CarSpecifications;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class EVCarOptions {
    public RouteOptions routeOptions = new RouteOptions();
    public RouteTextOptions textOptions = new RouteTextOptions();
    public AvoidanceOptions avoidanceOptions = new AvoidanceOptions();
    public TollOptions tollOptions = new TollOptions();
    public AllowOptions allowOptions = new AllowOptions();
    public int occupantsNumber = 1;
    public String lastCharacterOfLicensePlate = null;
    public List<MaxSpeedOnSegment> maxSpeedOnSegments = new ArrayList();
    public boolean ensureReachability = false;
    public EVConsumptionModel consumptionModel = new EVConsumptionModel();
    public BatterySpecifications batterySpecifications = new BatterySpecifications();
    public CarSpecifications carSpecifications = new CarSpecifications();
    public EVMobilityServiceProviderPreferences evMobilityServiceProviderPreferences = new EVMobilityServiceProviderPreferences();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EVCarOptions)) {
            return false;
        }
        EVCarOptions eVCarOptions = (EVCarOptions) obj;
        return Objects.equals(this.routeOptions, eVCarOptions.routeOptions) && Objects.equals(this.textOptions, eVCarOptions.textOptions) && Objects.equals(this.avoidanceOptions, eVCarOptions.avoidanceOptions) && Objects.equals(this.tollOptions, eVCarOptions.tollOptions) && Objects.equals(this.allowOptions, eVCarOptions.allowOptions) && this.occupantsNumber == eVCarOptions.occupantsNumber && Objects.equals(this.lastCharacterOfLicensePlate, eVCarOptions.lastCharacterOfLicensePlate) && Objects.equals(this.maxSpeedOnSegments, eVCarOptions.maxSpeedOnSegments) && this.ensureReachability == eVCarOptions.ensureReachability && Objects.equals(this.consumptionModel, eVCarOptions.consumptionModel) && Objects.equals(this.batterySpecifications, eVCarOptions.batterySpecifications) && Objects.equals(this.carSpecifications, eVCarOptions.carSpecifications) && Objects.equals(this.evMobilityServiceProviderPreferences, eVCarOptions.evMobilityServiceProviderPreferences);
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
        int iHashCode7 = (((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + (this.ensureReachability ? 79 : 97)) * 31;
        EVConsumptionModel eVConsumptionModel = this.consumptionModel;
        int iHashCode8 = (iHashCode7 + (eVConsumptionModel != null ? eVConsumptionModel.hashCode() : 0)) * 31;
        BatterySpecifications batterySpecifications = this.batterySpecifications;
        int iHashCode9 = (iHashCode8 + (batterySpecifications != null ? batterySpecifications.hashCode() : 0)) * 31;
        CarSpecifications carSpecifications = this.carSpecifications;
        int iHashCode10 = (iHashCode9 + (carSpecifications != null ? carSpecifications.hashCode() : 0)) * 31;
        EVMobilityServiceProviderPreferences eVMobilityServiceProviderPreferences = this.evMobilityServiceProviderPreferences;
        return iHashCode10 + (eVMobilityServiceProviderPreferences != null ? eVMobilityServiceProviderPreferences.hashCode() : 0);
    }
}
