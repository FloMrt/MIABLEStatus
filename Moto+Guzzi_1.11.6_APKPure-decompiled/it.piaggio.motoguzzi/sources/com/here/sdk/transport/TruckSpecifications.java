package com.here.sdk.transport;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TruckSpecifications {
    public Integer grossWeightInKilograms = null;
    public Integer currentWeightInKilograms = null;
    public Integer weightPerAxleInKilograms = null;
    public WeightPerAxleGroup weightPerAxleGroup = null;
    public Integer heightInCentimeters = null;
    public Integer widthInCentimeters = null;
    public Integer lengthInCentimeters = null;
    public Integer axleCount = null;
    public Integer trailerCount = null;
    public TruckType truckType = TruckType.STRAIGHT;
    public boolean isTruckLight = false;
    public Integer payloadCapacityInKilograms = null;
    public Integer trailerAxleCount = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TruckSpecifications)) {
            return false;
        }
        TruckSpecifications truckSpecifications = (TruckSpecifications) obj;
        return Objects.equals(this.grossWeightInKilograms, truckSpecifications.grossWeightInKilograms) && Objects.equals(this.currentWeightInKilograms, truckSpecifications.currentWeightInKilograms) && Objects.equals(this.weightPerAxleInKilograms, truckSpecifications.weightPerAxleInKilograms) && Objects.equals(this.weightPerAxleGroup, truckSpecifications.weightPerAxleGroup) && Objects.equals(this.heightInCentimeters, truckSpecifications.heightInCentimeters) && Objects.equals(this.widthInCentimeters, truckSpecifications.widthInCentimeters) && Objects.equals(this.lengthInCentimeters, truckSpecifications.lengthInCentimeters) && Objects.equals(this.axleCount, truckSpecifications.axleCount) && Objects.equals(this.trailerCount, truckSpecifications.trailerCount) && Objects.equals(this.truckType, truckSpecifications.truckType) && this.isTruckLight == truckSpecifications.isTruckLight && Objects.equals(this.payloadCapacityInKilograms, truckSpecifications.payloadCapacityInKilograms) && Objects.equals(this.trailerAxleCount, truckSpecifications.trailerAxleCount);
    }

    public int hashCode() {
        Integer num = this.grossWeightInKilograms;
        int iHashCode = (217 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.currentWeightInKilograms;
        int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.weightPerAxleInKilograms;
        int iHashCode3 = (iHashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31;
        WeightPerAxleGroup weightPerAxleGroup = this.weightPerAxleGroup;
        int iHashCode4 = (iHashCode3 + (weightPerAxleGroup != null ? weightPerAxleGroup.hashCode() : 0)) * 31;
        Integer num4 = this.heightInCentimeters;
        int iHashCode5 = (iHashCode4 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.widthInCentimeters;
        int iHashCode6 = (iHashCode5 + (num5 != null ? num5.hashCode() : 0)) * 31;
        Integer num6 = this.lengthInCentimeters;
        int iHashCode7 = (iHashCode6 + (num6 != null ? num6.hashCode() : 0)) * 31;
        Integer num7 = this.axleCount;
        int iHashCode8 = (iHashCode7 + (num7 != null ? num7.hashCode() : 0)) * 31;
        Integer num8 = this.trailerCount;
        int iHashCode9 = (iHashCode8 + (num8 != null ? num8.hashCode() : 0)) * 31;
        TruckType truckType = this.truckType;
        int iHashCode10 = (((iHashCode9 + (truckType != null ? truckType.hashCode() : 0)) * 31) + (this.isTruckLight ? 79 : 97)) * 31;
        Integer num9 = this.payloadCapacityInKilograms;
        int iHashCode11 = (iHashCode10 + (num9 != null ? num9.hashCode() : 0)) * 31;
        Integer num10 = this.trailerAxleCount;
        return iHashCode11 + (num10 != null ? num10.hashCode() : 0);
    }
}
