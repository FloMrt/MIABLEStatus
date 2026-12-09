package com.here.sdk.navigation;

import com.here.sdk.core.CountryCode;
import com.here.sdk.mapdata.AdministrativeRules;
import com.here.sdk.transport.GeneralVehicleSpeedLimits;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class BorderCrossingWarning {
    public AdministrativeRules administrativeRules;
    public double distanceToBorderCrossingInMeters;
    public DistanceType distanceType;
    public BorderCrossingType type;

    @Deprecated
    public CountryCode countryCode = CountryCode.DEU;

    @Deprecated
    public String stateCode = null;

    @Deprecated
    public GeneralVehicleSpeedLimits speedLimits = new GeneralVehicleSpeedLimits();

    public BorderCrossingWarning(double d, BorderCrossingType borderCrossingType, AdministrativeRules administrativeRules, DistanceType distanceType) {
        this.distanceToBorderCrossingInMeters = d;
        this.type = borderCrossingType;
        this.administrativeRules = administrativeRules;
        this.distanceType = distanceType;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BorderCrossingWarning)) {
            return false;
        }
        BorderCrossingWarning borderCrossingWarning = (BorderCrossingWarning) obj;
        return Double.compare(this.distanceToBorderCrossingInMeters, borderCrossingWarning.distanceToBorderCrossingInMeters) == 0 && Objects.equals(this.type, borderCrossingWarning.type) && Objects.equals(this.countryCode, borderCrossingWarning.countryCode) && Objects.equals(this.stateCode, borderCrossingWarning.stateCode) && Objects.equals(this.speedLimits, borderCrossingWarning.speedLimits) && Objects.equals(this.administrativeRules, borderCrossingWarning.administrativeRules) && Objects.equals(this.distanceType, borderCrossingWarning.distanceType);
    }

    public int hashCode() {
        int iDoubleToLongBits = (217 + ((int) (Double.doubleToLongBits(this.distanceToBorderCrossingInMeters) ^ (Double.doubleToLongBits(this.distanceToBorderCrossingInMeters) >>> 32)))) * 31;
        BorderCrossingType borderCrossingType = this.type;
        int iHashCode = (iDoubleToLongBits + (borderCrossingType != null ? borderCrossingType.hashCode() : 0)) * 31;
        CountryCode countryCode = this.countryCode;
        int iHashCode2 = (iHashCode + (countryCode != null ? countryCode.hashCode() : 0)) * 31;
        String str = this.stateCode;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        GeneralVehicleSpeedLimits generalVehicleSpeedLimits = this.speedLimits;
        int iHashCode4 = (iHashCode3 + (generalVehicleSpeedLimits != null ? generalVehicleSpeedLimits.hashCode() : 0)) * 31;
        AdministrativeRules administrativeRules = this.administrativeRules;
        int iHashCode5 = (iHashCode4 + (administrativeRules != null ? administrativeRules.hashCode() : 0)) * 31;
        DistanceType distanceType = this.distanceType;
        return iHashCode5 + (distanceType != null ? distanceType.hashCode() : 0);
    }
}
