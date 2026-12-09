package com.here.sdk.routing;

import com.here.sdk.transport.HazardousMaterial;
import com.here.sdk.transport.TruckRoadType;
import com.here.sdk.transport.TruckSpecifications;
import com.here.sdk.transport.TunnelCategory;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class EVTruckOptions {
    public RouteOptions routeOptions = new RouteOptions();
    public RouteTextOptions textOptions = new RouteTextOptions();
    public AvoidanceOptions avoidanceOptions = new AvoidanceOptions();
    public TollOptions tollOptions = new TollOptions();
    public AllowOptions allowOptions = new AllowOptions();
    public int occupantsNumber = 1;
    public String lastCharacterOfLicensePlate = null;
    public List<MaxSpeedOnSegment> maxSpeedOnSegments = new ArrayList();
    public TruckSpecifications truckSpecifications = new TruckSpecifications();
    public TunnelCategory linkTunnelCategory = null;
    public List<HazardousMaterial> hazardousMaterials = new ArrayList();
    public List<TruckRoadType> avoidedTruckRoadTypes = new ArrayList();
    public EVConsumptionModel consumptionModel = new EVConsumptionModel();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EVTruckOptions)) {
            return false;
        }
        EVTruckOptions eVTruckOptions = (EVTruckOptions) obj;
        return Objects.equals(this.routeOptions, eVTruckOptions.routeOptions) && Objects.equals(this.textOptions, eVTruckOptions.textOptions) && Objects.equals(this.avoidanceOptions, eVTruckOptions.avoidanceOptions) && Objects.equals(this.tollOptions, eVTruckOptions.tollOptions) && Objects.equals(this.allowOptions, eVTruckOptions.allowOptions) && this.occupantsNumber == eVTruckOptions.occupantsNumber && Objects.equals(this.lastCharacterOfLicensePlate, eVTruckOptions.lastCharacterOfLicensePlate) && Objects.equals(this.maxSpeedOnSegments, eVTruckOptions.maxSpeedOnSegments) && Objects.equals(this.truckSpecifications, eVTruckOptions.truckSpecifications) && Objects.equals(this.linkTunnelCategory, eVTruckOptions.linkTunnelCategory) && Objects.equals(this.hazardousMaterials, eVTruckOptions.hazardousMaterials) && Objects.equals(this.avoidedTruckRoadTypes, eVTruckOptions.avoidedTruckRoadTypes) && Objects.equals(this.consumptionModel, eVTruckOptions.consumptionModel);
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
        TruckSpecifications truckSpecifications = this.truckSpecifications;
        int iHashCode8 = (iHashCode7 + (truckSpecifications != null ? truckSpecifications.hashCode() : 0)) * 31;
        TunnelCategory tunnelCategory = this.linkTunnelCategory;
        int iHashCode9 = (iHashCode8 + (tunnelCategory != null ? tunnelCategory.hashCode() : 0)) * 31;
        List<HazardousMaterial> list2 = this.hazardousMaterials;
        int iHashCode10 = (iHashCode9 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<TruckRoadType> list3 = this.avoidedTruckRoadTypes;
        int iHashCode11 = (iHashCode10 + (list3 != null ? list3.hashCode() : 0)) * 31;
        EVConsumptionModel eVConsumptionModel = this.consumptionModel;
        return iHashCode11 + (eVConsumptionModel != null ? eVConsumptionModel.hashCode() : 0);
    }
}
