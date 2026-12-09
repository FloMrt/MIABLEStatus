package com.here.sdk.traffic;

import com.here.NativeBase;
import com.here.sdk.core.LocalizedText;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficIncident extends NativeBase implements TrafficIncidentBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native List<Integer> getCodes();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native LocalizedText getDescription();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native Date getEndTime();

    public native Date getEntryTime();

    public native String getId();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native TrafficIncidentImpact getImpact();

    public native JunctionsTraversability getJunctionsTraversability();

    public native TrafficLocation getLocation();

    public native String getOriginalId();

    public native String getParentId();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native Date getStartTime();

    public native LocalizedText getSummary();

    @Override // com.here.sdk.traffic.TrafficIncidentBase
    public native TrafficIncidentType getType();

    public native Map<RestrictedVehicleCategory, VehicleRestriction> getVehicleRestrictions();

    public native boolean isRoadClosed();

    public enum RestrictedVehicleCategory {
        BUS(0),
        CAR(1),
        HEAVY_GOODS_VEHICLE(2),
        TRUCK(3),
        MOTORCYCLE(4),
        MOTOR_VEHICLE(5),
        TAXI(6),
        TRAIN(7),
        TRANSPORTING_ABNORMAL_SIZE_LOAD(8),
        TRANSPORTING_HAZARDOUS_GOODS(9),
        VEHICLE_WITH_TRAILER(10),
        OTHER(11),
        ALL(12);

        public final int value;

        RestrictedVehicleCategory(int i) {
            this.value = i;
        }
    }

    public static final class VehicleRestriction {
        public boolean isRestrictedAlways = false;
        public boolean isDieselFuelRestricted = false;
        public boolean isPetrolFuelRestricted = false;
        public boolean isLpgFuelRestricted = false;
        public boolean isCaravanRestricted = false;
        public boolean isTrailerRestricted = false;
        public boolean isDrivingWithoutSnowChainsRestricted = false;
        public boolean isDrivingWithoutWinterTyresRestricted = false;
        public boolean isEvenNumberPlateRestricted = false;
        public boolean isOddNumberPlateRestricted = false;
        public boolean isThroughTrafficRestricted = false;
        public boolean isResidentsTrafficRestricted = false;
        public boolean isDestinationInIncidentAreaRestricted = false;
        public boolean isEuro3EmissionStandardRestricted = false;
        public boolean isEuro4EmissionStandardRestricted = false;
        public boolean isEuro5EmissionStandardRestricted = false;
        public Integer restrictedIfGrossWeightMoreThanInKilograms = null;
        public Integer restrictedIfGrossWeightLessThanInKilograms = null;
        public Integer restrictedIfAxleWeightMoreThanInKilograms = null;
        public Integer restrictedIfAxleWeightLessThanInKilograms = null;
        public Integer restrictedIfLongerThanInCentimeters = null;
        public Integer restrictedIfShorterThanInCentimeters = null;
        public Integer restrictedIfHigherThanInCentimeters = null;
        public Integer restrictedIfLowerThanInCentimeters = null;
        public Integer restrictedIfWiderThanInCentimeters = null;
        public Integer restrictedIfNarrowerThanInCentimeters = null;
        public Integer restrictedIfOccupantsMoreThan = null;
        public Integer restrictedIfOccupantsFewerThan = null;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof VehicleRestriction)) {
                return false;
            }
            VehicleRestriction vehicleRestriction = (VehicleRestriction) obj;
            return this.isRestrictedAlways == vehicleRestriction.isRestrictedAlways && this.isDieselFuelRestricted == vehicleRestriction.isDieselFuelRestricted && this.isPetrolFuelRestricted == vehicleRestriction.isPetrolFuelRestricted && this.isLpgFuelRestricted == vehicleRestriction.isLpgFuelRestricted && this.isCaravanRestricted == vehicleRestriction.isCaravanRestricted && this.isTrailerRestricted == vehicleRestriction.isTrailerRestricted && this.isDrivingWithoutSnowChainsRestricted == vehicleRestriction.isDrivingWithoutSnowChainsRestricted && this.isDrivingWithoutWinterTyresRestricted == vehicleRestriction.isDrivingWithoutWinterTyresRestricted && this.isEvenNumberPlateRestricted == vehicleRestriction.isEvenNumberPlateRestricted && this.isOddNumberPlateRestricted == vehicleRestriction.isOddNumberPlateRestricted && this.isThroughTrafficRestricted == vehicleRestriction.isThroughTrafficRestricted && this.isResidentsTrafficRestricted == vehicleRestriction.isResidentsTrafficRestricted && this.isDestinationInIncidentAreaRestricted == vehicleRestriction.isDestinationInIncidentAreaRestricted && this.isEuro3EmissionStandardRestricted == vehicleRestriction.isEuro3EmissionStandardRestricted && this.isEuro4EmissionStandardRestricted == vehicleRestriction.isEuro4EmissionStandardRestricted && this.isEuro5EmissionStandardRestricted == vehicleRestriction.isEuro5EmissionStandardRestricted && Objects.equals(this.restrictedIfGrossWeightMoreThanInKilograms, vehicleRestriction.restrictedIfGrossWeightMoreThanInKilograms) && Objects.equals(this.restrictedIfGrossWeightLessThanInKilograms, vehicleRestriction.restrictedIfGrossWeightLessThanInKilograms) && Objects.equals(this.restrictedIfAxleWeightMoreThanInKilograms, vehicleRestriction.restrictedIfAxleWeightMoreThanInKilograms) && Objects.equals(this.restrictedIfAxleWeightLessThanInKilograms, vehicleRestriction.restrictedIfAxleWeightLessThanInKilograms) && Objects.equals(this.restrictedIfLongerThanInCentimeters, vehicleRestriction.restrictedIfLongerThanInCentimeters) && Objects.equals(this.restrictedIfShorterThanInCentimeters, vehicleRestriction.restrictedIfShorterThanInCentimeters) && Objects.equals(this.restrictedIfHigherThanInCentimeters, vehicleRestriction.restrictedIfHigherThanInCentimeters) && Objects.equals(this.restrictedIfLowerThanInCentimeters, vehicleRestriction.restrictedIfLowerThanInCentimeters) && Objects.equals(this.restrictedIfWiderThanInCentimeters, vehicleRestriction.restrictedIfWiderThanInCentimeters) && Objects.equals(this.restrictedIfNarrowerThanInCentimeters, vehicleRestriction.restrictedIfNarrowerThanInCentimeters) && Objects.equals(this.restrictedIfOccupantsMoreThan, vehicleRestriction.restrictedIfOccupantsMoreThan) && Objects.equals(this.restrictedIfOccupantsFewerThan, vehicleRestriction.restrictedIfOccupantsFewerThan);
        }

        public int hashCode() {
            int i = (((((((((((((((((((((((((((((((217 + (this.isRestrictedAlways ? 79 : 97)) * 31) + (this.isDieselFuelRestricted ? 79 : 97)) * 31) + (this.isPetrolFuelRestricted ? 79 : 97)) * 31) + (this.isLpgFuelRestricted ? 79 : 97)) * 31) + (this.isCaravanRestricted ? 79 : 97)) * 31) + (this.isTrailerRestricted ? 79 : 97)) * 31) + (this.isDrivingWithoutSnowChainsRestricted ? 79 : 97)) * 31) + (this.isDrivingWithoutWinterTyresRestricted ? 79 : 97)) * 31) + (this.isEvenNumberPlateRestricted ? 79 : 97)) * 31) + (this.isOddNumberPlateRestricted ? 79 : 97)) * 31) + (this.isThroughTrafficRestricted ? 79 : 97)) * 31) + (this.isResidentsTrafficRestricted ? 79 : 97)) * 31) + (this.isDestinationInIncidentAreaRestricted ? 79 : 97)) * 31) + (this.isEuro3EmissionStandardRestricted ? 79 : 97)) * 31) + (this.isEuro4EmissionStandardRestricted ? 79 : 97)) * 31) + (this.isEuro5EmissionStandardRestricted ? 79 : 97)) * 31;
            Integer num = this.restrictedIfGrossWeightMoreThanInKilograms;
            int iHashCode = (i + (num != null ? num.hashCode() : 0)) * 31;
            Integer num2 = this.restrictedIfGrossWeightLessThanInKilograms;
            int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
            Integer num3 = this.restrictedIfAxleWeightMoreThanInKilograms;
            int iHashCode3 = (iHashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31;
            Integer num4 = this.restrictedIfAxleWeightLessThanInKilograms;
            int iHashCode4 = (iHashCode3 + (num4 != null ? num4.hashCode() : 0)) * 31;
            Integer num5 = this.restrictedIfLongerThanInCentimeters;
            int iHashCode5 = (iHashCode4 + (num5 != null ? num5.hashCode() : 0)) * 31;
            Integer num6 = this.restrictedIfShorterThanInCentimeters;
            int iHashCode6 = (iHashCode5 + (num6 != null ? num6.hashCode() : 0)) * 31;
            Integer num7 = this.restrictedIfHigherThanInCentimeters;
            int iHashCode7 = (iHashCode6 + (num7 != null ? num7.hashCode() : 0)) * 31;
            Integer num8 = this.restrictedIfLowerThanInCentimeters;
            int iHashCode8 = (iHashCode7 + (num8 != null ? num8.hashCode() : 0)) * 31;
            Integer num9 = this.restrictedIfWiderThanInCentimeters;
            int iHashCode9 = (iHashCode8 + (num9 != null ? num9.hashCode() : 0)) * 31;
            Integer num10 = this.restrictedIfNarrowerThanInCentimeters;
            int iHashCode10 = (iHashCode9 + (num10 != null ? num10.hashCode() : 0)) * 31;
            Integer num11 = this.restrictedIfOccupantsMoreThan;
            int iHashCode11 = (iHashCode10 + (num11 != null ? num11.hashCode() : 0)) * 31;
            Integer num12 = this.restrictedIfOccupantsFewerThan;
            return iHashCode11 + (num12 != null ? num12.hashCode() : 0);
        }
    }

    protected TrafficIncident(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.traffic.TrafficIncident.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficIncident.disposeNativeHandle(j2);
            }
        });
    }
}
