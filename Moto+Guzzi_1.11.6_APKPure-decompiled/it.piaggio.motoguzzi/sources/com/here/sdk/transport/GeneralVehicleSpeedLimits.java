package com.here.sdk.transport;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeneralVehicleSpeedLimits {
    public Double maxSpeedHighwaysInMetersPerSecond = null;
    public Double maxSpeedRuralInMetersPerSecond = null;
    public Double maxSpeedUrbanInMetersPerSecond = null;
    public Double maxSpeedRainingInMetersPerSecond = null;
    public Double maxSpeedSnowingInMetersPerSecond = null;
    public Double maxSpeedNightInMetersPerSecond = null;
    public Double minSpeedHighwaysInMetersPerSecond = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeneralVehicleSpeedLimits)) {
            return false;
        }
        GeneralVehicleSpeedLimits generalVehicleSpeedLimits = (GeneralVehicleSpeedLimits) obj;
        return Objects.equals(this.maxSpeedHighwaysInMetersPerSecond, generalVehicleSpeedLimits.maxSpeedHighwaysInMetersPerSecond) && Objects.equals(this.maxSpeedRuralInMetersPerSecond, generalVehicleSpeedLimits.maxSpeedRuralInMetersPerSecond) && Objects.equals(this.maxSpeedUrbanInMetersPerSecond, generalVehicleSpeedLimits.maxSpeedUrbanInMetersPerSecond) && Objects.equals(this.maxSpeedRainingInMetersPerSecond, generalVehicleSpeedLimits.maxSpeedRainingInMetersPerSecond) && Objects.equals(this.maxSpeedSnowingInMetersPerSecond, generalVehicleSpeedLimits.maxSpeedSnowingInMetersPerSecond) && Objects.equals(this.maxSpeedNightInMetersPerSecond, generalVehicleSpeedLimits.maxSpeedNightInMetersPerSecond) && Objects.equals(this.minSpeedHighwaysInMetersPerSecond, generalVehicleSpeedLimits.minSpeedHighwaysInMetersPerSecond);
    }

    public int hashCode() {
        Double d = this.maxSpeedHighwaysInMetersPerSecond;
        int iHashCode = (217 + (d != null ? d.hashCode() : 0)) * 31;
        Double d2 = this.maxSpeedRuralInMetersPerSecond;
        int iHashCode2 = (iHashCode + (d2 != null ? d2.hashCode() : 0)) * 31;
        Double d3 = this.maxSpeedUrbanInMetersPerSecond;
        int iHashCode3 = (iHashCode2 + (d3 != null ? d3.hashCode() : 0)) * 31;
        Double d4 = this.maxSpeedRainingInMetersPerSecond;
        int iHashCode4 = (iHashCode3 + (d4 != null ? d4.hashCode() : 0)) * 31;
        Double d5 = this.maxSpeedSnowingInMetersPerSecond;
        int iHashCode5 = (iHashCode4 + (d5 != null ? d5.hashCode() : 0)) * 31;
        Double d6 = this.maxSpeedNightInMetersPerSecond;
        int iHashCode6 = (iHashCode5 + (d6 != null ? d6.hashCode() : 0)) * 31;
        Double d7 = this.minSpeedHighwaysInMetersPerSecond;
        return iHashCode6 + (d7 != null ? d7.hashCode() : 0);
    }
}
