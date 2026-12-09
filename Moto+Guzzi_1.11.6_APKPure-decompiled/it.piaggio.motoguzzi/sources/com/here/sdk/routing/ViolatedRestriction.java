package com.here.sdk.routing;

import com.here.sdk.core.IntegerRange;
import com.here.sdk.core.TimeRule;
import com.here.sdk.transport.HazardousMaterial;
import com.here.sdk.transport.TruckRoadType;
import com.here.sdk.transport.TruckType;
import com.here.sdk.transport.TunnelCategory;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ViolatedRestriction {
    public String cause;
    public Details details = null;
    public boolean timeDependent;

    public static final class Details {
        public Integer maxWeightPerAxleInKilograms = null;
        public MaxAxleGroupWeight maxWeightPerAxleGroupInKilograms = null;
        public Integer maxHeightInCentimeters = null;
        public Integer maxWidthInCentimeters = null;
        public Integer maxLengthInCentimeters = null;
        public IntegerRange forbiddenAxleCount = null;
        public IntegerRange forbiddenTrailerCount = null;
        public List<HazardousMaterial> forbiddenHazardousGoods = new ArrayList();
        public TunnelCategory maxTunnelCategory = null;
        public TruckType forbiddenTruckType = null;
        public List<TruckRoadType> forbiddenTruckRoadTypes = new ArrayList();
        public String routingZoneReference = null;
        public Integer maxPayloadCapacityInKilograms = null;
        public TimeRule timeRule = null;
        public VehicleRestrictionMaxWeight maxWeight = null;
        public Integer maxNumberOfTires = null;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Details)) {
                return false;
            }
            Details details = (Details) obj;
            return Objects.equals(this.maxWeightPerAxleInKilograms, details.maxWeightPerAxleInKilograms) && Objects.equals(this.maxWeightPerAxleGroupInKilograms, details.maxWeightPerAxleGroupInKilograms) && Objects.equals(this.maxHeightInCentimeters, details.maxHeightInCentimeters) && Objects.equals(this.maxWidthInCentimeters, details.maxWidthInCentimeters) && Objects.equals(this.maxLengthInCentimeters, details.maxLengthInCentimeters) && Objects.equals(this.forbiddenAxleCount, details.forbiddenAxleCount) && Objects.equals(this.forbiddenTrailerCount, details.forbiddenTrailerCount) && Objects.equals(this.forbiddenHazardousGoods, details.forbiddenHazardousGoods) && Objects.equals(this.maxTunnelCategory, details.maxTunnelCategory) && Objects.equals(this.forbiddenTruckType, details.forbiddenTruckType) && Objects.equals(this.forbiddenTruckRoadTypes, details.forbiddenTruckRoadTypes) && Objects.equals(this.routingZoneReference, details.routingZoneReference) && Objects.equals(this.maxPayloadCapacityInKilograms, details.maxPayloadCapacityInKilograms) && Objects.equals(this.timeRule, details.timeRule) && Objects.equals(this.maxWeight, details.maxWeight) && Objects.equals(this.maxNumberOfTires, details.maxNumberOfTires);
        }

        public int hashCode() {
            Integer num = this.maxWeightPerAxleInKilograms;
            int iHashCode = (217 + (num != null ? num.hashCode() : 0)) * 31;
            MaxAxleGroupWeight maxAxleGroupWeight = this.maxWeightPerAxleGroupInKilograms;
            int iHashCode2 = (iHashCode + (maxAxleGroupWeight != null ? maxAxleGroupWeight.hashCode() : 0)) * 31;
            Integer num2 = this.maxHeightInCentimeters;
            int iHashCode3 = (iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31;
            Integer num3 = this.maxWidthInCentimeters;
            int iHashCode4 = (iHashCode3 + (num3 != null ? num3.hashCode() : 0)) * 31;
            Integer num4 = this.maxLengthInCentimeters;
            int iHashCode5 = (iHashCode4 + (num4 != null ? num4.hashCode() : 0)) * 31;
            IntegerRange integerRange = this.forbiddenAxleCount;
            int iHashCode6 = (iHashCode5 + (integerRange != null ? integerRange.hashCode() : 0)) * 31;
            IntegerRange integerRange2 = this.forbiddenTrailerCount;
            int iHashCode7 = (iHashCode6 + (integerRange2 != null ? integerRange2.hashCode() : 0)) * 31;
            List<HazardousMaterial> list = this.forbiddenHazardousGoods;
            int iHashCode8 = (iHashCode7 + (list != null ? list.hashCode() : 0)) * 31;
            TunnelCategory tunnelCategory = this.maxTunnelCategory;
            int iHashCode9 = (iHashCode8 + (tunnelCategory != null ? tunnelCategory.hashCode() : 0)) * 31;
            TruckType truckType = this.forbiddenTruckType;
            int iHashCode10 = (iHashCode9 + (truckType != null ? truckType.hashCode() : 0)) * 31;
            List<TruckRoadType> list2 = this.forbiddenTruckRoadTypes;
            int iHashCode11 = (iHashCode10 + (list2 != null ? list2.hashCode() : 0)) * 31;
            String str = this.routingZoneReference;
            int iHashCode12 = (iHashCode11 + (str != null ? str.hashCode() : 0)) * 31;
            Integer num5 = this.maxPayloadCapacityInKilograms;
            int iHashCode13 = (iHashCode12 + (num5 != null ? num5.hashCode() : 0)) * 31;
            TimeRule timeRule = this.timeRule;
            int iHashCode14 = (iHashCode13 + (timeRule != null ? timeRule.hashCode() : 0)) * 31;
            VehicleRestrictionMaxWeight vehicleRestrictionMaxWeight = this.maxWeight;
            int iHashCode15 = (iHashCode14 + (vehicleRestrictionMaxWeight != null ? vehicleRestrictionMaxWeight.hashCode() : 0)) * 31;
            Integer num6 = this.maxNumberOfTires;
            return iHashCode15 + (num6 != null ? num6.hashCode() : 0);
        }
    }

    public ViolatedRestriction(String str, boolean z) {
        this.cause = str;
        this.timeDependent = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ViolatedRestriction)) {
            return false;
        }
        ViolatedRestriction violatedRestriction = (ViolatedRestriction) obj;
        return Objects.equals(this.cause, violatedRestriction.cause) && this.timeDependent == violatedRestriction.timeDependent && Objects.equals(this.details, violatedRestriction.details);
    }

    public int hashCode() {
        String str = this.cause;
        int iHashCode = (((217 + (str != null ? str.hashCode() : 0)) * 31) + (this.timeDependent ? 79 : 97)) * 31;
        Details details = this.details;
        return iHashCode + (details != null ? details.hashCode() : 0);
    }
}
