package com.here.sdk.core;

import com.here.time.Duration;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Location {
    public GeoCoordinates coordinates;
    public Double bearingInDegrees = null;
    public Double speedInMetersPerSecond = null;
    public Date time = null;
    public Double horizontalAccuracyInMeters = null;
    public Double verticalAccuracyInMeters = null;
    public Double bearingAccuracyInDegrees = null;
    public Double speedAccuracyInMetersPerSecond = null;
    public Duration timestampSinceBoot = null;
    public LocationTechnology locationTechnology = null;
    public Duration gnssTime = null;
    public Double pitchInDegrees = null;

    public Location(GeoCoordinates geoCoordinates) {
        this.coordinates = geoCoordinates;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Location)) {
            return false;
        }
        Location location = (Location) obj;
        return Objects.equals(this.coordinates, location.coordinates) && Objects.equals(this.bearingInDegrees, location.bearingInDegrees) && Objects.equals(this.speedInMetersPerSecond, location.speedInMetersPerSecond) && Objects.equals(this.time, location.time) && Objects.equals(this.horizontalAccuracyInMeters, location.horizontalAccuracyInMeters) && Objects.equals(this.verticalAccuracyInMeters, location.verticalAccuracyInMeters) && Objects.equals(this.bearingAccuracyInDegrees, location.bearingAccuracyInDegrees) && Objects.equals(this.speedAccuracyInMetersPerSecond, location.speedAccuracyInMetersPerSecond) && Objects.equals(this.timestampSinceBoot, location.timestampSinceBoot) && Objects.equals(this.locationTechnology, location.locationTechnology) && Objects.equals(this.gnssTime, location.gnssTime) && Objects.equals(this.pitchInDegrees, location.pitchInDegrees);
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.coordinates;
        int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        Double d = this.bearingInDegrees;
        int iHashCode2 = (iHashCode + (d != null ? d.hashCode() : 0)) * 31;
        Double d2 = this.speedInMetersPerSecond;
        int iHashCode3 = (iHashCode2 + (d2 != null ? d2.hashCode() : 0)) * 31;
        Date date = this.time;
        int iHashCode4 = (iHashCode3 + (date != null ? date.hashCode() : 0)) * 31;
        Double d3 = this.horizontalAccuracyInMeters;
        int iHashCode5 = (iHashCode4 + (d3 != null ? d3.hashCode() : 0)) * 31;
        Double d4 = this.verticalAccuracyInMeters;
        int iHashCode6 = (iHashCode5 + (d4 != null ? d4.hashCode() : 0)) * 31;
        Double d5 = this.bearingAccuracyInDegrees;
        int iHashCode7 = (iHashCode6 + (d5 != null ? d5.hashCode() : 0)) * 31;
        Double d6 = this.speedAccuracyInMetersPerSecond;
        int iHashCode8 = (iHashCode7 + (d6 != null ? d6.hashCode() : 0)) * 31;
        Duration duration = this.timestampSinceBoot;
        int iHashCode9 = (iHashCode8 + (duration != null ? duration.hashCode() : 0)) * 31;
        LocationTechnology locationTechnology = this.locationTechnology;
        int iHashCode10 = (iHashCode9 + (locationTechnology != null ? locationTechnology.hashCode() : 0)) * 31;
        Duration duration2 = this.gnssTime;
        int iHashCode11 = (iHashCode10 + (duration2 != null ? duration2.hashCode() : 0)) * 31;
        Double d7 = this.pitchInDegrees;
        return iHashCode11 + (d7 != null ? d7.hashCode() : 0);
    }
}
