package com.here.sdk.routing;

import com.here.sdk.transport.TruckType;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class VehicleSpecification {
    public Integer heightInCentimeters = null;
    public Integer widthInCentimeters = null;
    public Integer lengthInCentimeters = null;
    public Integer axleCount = null;
    public Integer trailerCount = null;
    public TruckType truckType = TruckType.STRAIGHT;
    public boolean isTruckLight = false;
    public boolean isCommercial = false;
    public Integer payloadCapacityInKilograms = null;
    public Integer trailerAxleCount = null;
    public String lastCharacterOfLicensePlate = null;
    public boolean allowDriveThroughTaxiRoads = true;
    public boolean allowScooterOnHighway = false;
    public Integer engineSizeInCubicCentimeters = null;
    public Integer tiresCount = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VehicleSpecification)) {
            return false;
        }
        VehicleSpecification vehicleSpecification = (VehicleSpecification) obj;
        return Objects.equals(this.heightInCentimeters, vehicleSpecification.heightInCentimeters) && Objects.equals(this.widthInCentimeters, vehicleSpecification.widthInCentimeters) && Objects.equals(this.lengthInCentimeters, vehicleSpecification.lengthInCentimeters) && Objects.equals(this.axleCount, vehicleSpecification.axleCount) && Objects.equals(this.trailerCount, vehicleSpecification.trailerCount) && Objects.equals(this.truckType, vehicleSpecification.truckType) && this.isTruckLight == vehicleSpecification.isTruckLight && this.isCommercial == vehicleSpecification.isCommercial && Objects.equals(this.payloadCapacityInKilograms, vehicleSpecification.payloadCapacityInKilograms) && Objects.equals(this.trailerAxleCount, vehicleSpecification.trailerAxleCount) && Objects.equals(this.lastCharacterOfLicensePlate, vehicleSpecification.lastCharacterOfLicensePlate) && this.allowDriveThroughTaxiRoads == vehicleSpecification.allowDriveThroughTaxiRoads && this.allowScooterOnHighway == vehicleSpecification.allowScooterOnHighway && Objects.equals(this.engineSizeInCubicCentimeters, vehicleSpecification.engineSizeInCubicCentimeters) && Objects.equals(this.tiresCount, vehicleSpecification.tiresCount);
    }

    public int hashCode() {
        Integer num = this.heightInCentimeters;
        int iHashCode = (217 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.widthInCentimeters;
        int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.lengthInCentimeters;
        int iHashCode3 = (iHashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.axleCount;
        int iHashCode4 = (iHashCode3 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.trailerCount;
        int iHashCode5 = (iHashCode4 + (num5 != null ? num5.hashCode() : 0)) * 31;
        TruckType truckType = this.truckType;
        int iHashCode6 = (((((iHashCode5 + (truckType != null ? truckType.hashCode() : 0)) * 31) + (this.isTruckLight ? 79 : 97)) * 31) + (this.isCommercial ? 79 : 97)) * 31;
        Integer num6 = this.payloadCapacityInKilograms;
        int iHashCode7 = (iHashCode6 + (num6 != null ? num6.hashCode() : 0)) * 31;
        Integer num7 = this.trailerAxleCount;
        int iHashCode8 = (iHashCode7 + (num7 != null ? num7.hashCode() : 0)) * 31;
        String str = this.lastCharacterOfLicensePlate;
        int iHashCode9 = (((((iHashCode8 + (str != null ? str.hashCode() : 0)) * 31) + (this.allowDriveThroughTaxiRoads ? 79 : 97)) * 31) + (this.allowScooterOnHighway ? 79 : 97)) * 31;
        Integer num8 = this.engineSizeInCubicCentimeters;
        int iHashCode10 = (iHashCode9 + (num8 != null ? num8.hashCode() : 0)) * 31;
        Integer num9 = this.tiresCount;
        return iHashCode10 + (num9 != null ? num9.hashCode() : 0);
    }
}
