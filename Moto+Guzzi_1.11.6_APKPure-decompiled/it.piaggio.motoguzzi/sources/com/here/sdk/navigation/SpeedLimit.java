package com.here.sdk.navigation;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SpeedLimit {
    public Double speedLimitInMetersPerSecond = null;
    public Double advisorySpeedLimitInMetersPerSecond = null;
    public Double snowSpeedLimitInMetersPerSecond = null;
    public Double rainSpeedLimitInMetersPerSecond = null;
    public Double fogSpeedLimitInMetersPerSecond = null;
    public Double optimalWeatherSpeedLimitInMetersPerSecond = null;
    public Double schoolZoneSpeedLimitInMetersPerSecond = null;
    public Double timeDependentSpeedLimitInMetersPerSecond = null;

    public native Double effectiveSpeedLimitInMetersPerSecond();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpeedLimit)) {
            return false;
        }
        SpeedLimit speedLimit = (SpeedLimit) obj;
        return Objects.equals(this.speedLimitInMetersPerSecond, speedLimit.speedLimitInMetersPerSecond) && Objects.equals(this.advisorySpeedLimitInMetersPerSecond, speedLimit.advisorySpeedLimitInMetersPerSecond) && Objects.equals(this.snowSpeedLimitInMetersPerSecond, speedLimit.snowSpeedLimitInMetersPerSecond) && Objects.equals(this.rainSpeedLimitInMetersPerSecond, speedLimit.rainSpeedLimitInMetersPerSecond) && Objects.equals(this.fogSpeedLimitInMetersPerSecond, speedLimit.fogSpeedLimitInMetersPerSecond) && Objects.equals(this.optimalWeatherSpeedLimitInMetersPerSecond, speedLimit.optimalWeatherSpeedLimitInMetersPerSecond) && Objects.equals(this.schoolZoneSpeedLimitInMetersPerSecond, speedLimit.schoolZoneSpeedLimitInMetersPerSecond) && Objects.equals(this.timeDependentSpeedLimitInMetersPerSecond, speedLimit.timeDependentSpeedLimitInMetersPerSecond);
    }

    public int hashCode() {
        Double d = this.speedLimitInMetersPerSecond;
        int iHashCode = (217 + (d != null ? d.hashCode() : 0)) * 31;
        Double d2 = this.advisorySpeedLimitInMetersPerSecond;
        int iHashCode2 = (iHashCode + (d2 != null ? d2.hashCode() : 0)) * 31;
        Double d3 = this.snowSpeedLimitInMetersPerSecond;
        int iHashCode3 = (iHashCode2 + (d3 != null ? d3.hashCode() : 0)) * 31;
        Double d4 = this.rainSpeedLimitInMetersPerSecond;
        int iHashCode4 = (iHashCode3 + (d4 != null ? d4.hashCode() : 0)) * 31;
        Double d5 = this.fogSpeedLimitInMetersPerSecond;
        int iHashCode5 = (iHashCode4 + (d5 != null ? d5.hashCode() : 0)) * 31;
        Double d6 = this.optimalWeatherSpeedLimitInMetersPerSecond;
        int iHashCode6 = (iHashCode5 + (d6 != null ? d6.hashCode() : 0)) * 31;
        Double d7 = this.schoolZoneSpeedLimitInMetersPerSecond;
        int iHashCode7 = (iHashCode6 + (d7 != null ? d7.hashCode() : 0)) * 31;
        Double d8 = this.timeDependentSpeedLimitInMetersPerSecond;
        return iHashCode7 + (d8 != null ? d8.hashCode() : 0);
    }
}
