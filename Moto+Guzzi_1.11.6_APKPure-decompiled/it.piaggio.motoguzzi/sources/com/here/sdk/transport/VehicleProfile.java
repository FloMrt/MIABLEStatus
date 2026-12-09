package com.here.sdk.transport;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class VehicleProfile {
    public VehicleType vehicleType;
    public TruckType truckType = null;
    public int trailerCount = 0;
    public List<HazardousMaterial> hazardousMaterials = new ArrayList();
    public TunnelCategory tunnelCategory = null;
    public Integer axleCount = null;
    public Integer grossWeightInKilograms = null;
    public Integer heightInCentimeters = null;
    public Integer lengthInCentimeters = null;
    public Integer widthInCentimeters = null;
    public Integer weightPerAxleInKilograms = null;

    public VehicleProfile(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VehicleProfile)) {
            return false;
        }
        VehicleProfile vehicleProfile = (VehicleProfile) obj;
        return Objects.equals(this.vehicleType, vehicleProfile.vehicleType) && Objects.equals(this.truckType, vehicleProfile.truckType) && this.trailerCount == vehicleProfile.trailerCount && Objects.equals(this.hazardousMaterials, vehicleProfile.hazardousMaterials) && Objects.equals(this.tunnelCategory, vehicleProfile.tunnelCategory) && Objects.equals(this.axleCount, vehicleProfile.axleCount) && Objects.equals(this.grossWeightInKilograms, vehicleProfile.grossWeightInKilograms) && Objects.equals(this.heightInCentimeters, vehicleProfile.heightInCentimeters) && Objects.equals(this.lengthInCentimeters, vehicleProfile.lengthInCentimeters) && Objects.equals(this.widthInCentimeters, vehicleProfile.widthInCentimeters) && Objects.equals(this.weightPerAxleInKilograms, vehicleProfile.weightPerAxleInKilograms);
    }

    public int hashCode() {
        VehicleType vehicleType = this.vehicleType;
        int iHashCode = (217 + (vehicleType != null ? vehicleType.hashCode() : 0)) * 31;
        TruckType truckType = this.truckType;
        int iHashCode2 = (((iHashCode + (truckType != null ? truckType.hashCode() : 0)) * 31) + this.trailerCount) * 31;
        List<HazardousMaterial> list = this.hazardousMaterials;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        TunnelCategory tunnelCategory = this.tunnelCategory;
        int iHashCode4 = (iHashCode3 + (tunnelCategory != null ? tunnelCategory.hashCode() : 0)) * 31;
        Integer num = this.axleCount;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.grossWeightInKilograms;
        int iHashCode6 = (iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.heightInCentimeters;
        int iHashCode7 = (iHashCode6 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.lengthInCentimeters;
        int iHashCode8 = (iHashCode7 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.widthInCentimeters;
        int iHashCode9 = (iHashCode8 + (num5 != null ? num5.hashCode() : 0)) * 31;
        Integer num6 = this.weightPerAxleInKilograms;
        return iHashCode9 + (num6 != null ? num6.hashCode() : 0);
    }
}
