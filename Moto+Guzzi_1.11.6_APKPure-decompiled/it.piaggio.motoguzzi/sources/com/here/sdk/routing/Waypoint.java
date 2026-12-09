package com.here.sdk.routing;

import com.here.sdk.core.GeoCoordinates;
import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Waypoint {
    public ChargingStop chargingStop;
    public GeoCoordinates coordinates;
    public Integer currentWeightChangeInKilograms;
    public GeoCoordinates displayLocation;
    public Duration duration;
    public Double headingInDegrees;
    public MatchSideOfStreet matchSideOfStreet;
    public Integer minCourseDistanceInMeters;
    public String nameHint;
    public Integer onRoadThresholdInMeters;
    public SegmentReference segmentHint;
    public GeoCoordinates sideOfStreetHint;
    public int transitRadiusInMeters;
    public WaypointType type;

    public Waypoint(GeoCoordinates geoCoordinates) {
        this.coordinates = geoCoordinates;
        this.type = WaypointType.STOPOVER;
        this.transitRadiusInMeters = 0;
        this.headingInDegrees = null;
        this.sideOfStreetHint = null;
        this.displayLocation = null;
        this.minCourseDistanceInMeters = null;
        this.nameHint = null;
        this.matchSideOfStreet = null;
        this.duration = Duration.ofSeconds(0L);
        this.segmentHint = null;
        this.onRoadThresholdInMeters = null;
        this.chargingStop = null;
        this.currentWeightChangeInKilograms = null;
    }

    public Waypoint(GeoCoordinates geoCoordinates, WaypointType waypointType, int i, Double d, GeoCoordinates geoCoordinates2, Integer num, Duration duration) {
        this.coordinates = geoCoordinates;
        this.type = waypointType;
        this.transitRadiusInMeters = i;
        this.headingInDegrees = d;
        this.sideOfStreetHint = geoCoordinates2;
        this.minCourseDistanceInMeters = num;
        this.duration = duration;
        this.displayLocation = null;
        this.nameHint = null;
        this.matchSideOfStreet = null;
        this.segmentHint = null;
        this.onRoadThresholdInMeters = null;
        this.chargingStop = null;
        this.currentWeightChangeInKilograms = null;
    }

    public Waypoint(GeoCoordinates geoCoordinates, WaypointType waypointType, int i, Double d, GeoCoordinates geoCoordinates2, Integer num, String str, Duration duration) {
        this.coordinates = geoCoordinates;
        this.type = waypointType;
        this.transitRadiusInMeters = i;
        this.headingInDegrees = d;
        this.sideOfStreetHint = geoCoordinates2;
        this.minCourseDistanceInMeters = num;
        this.nameHint = str;
        this.duration = duration;
        this.displayLocation = null;
        this.matchSideOfStreet = null;
        this.segmentHint = null;
        this.onRoadThresholdInMeters = null;
        this.chargingStop = null;
        this.currentWeightChangeInKilograms = null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Waypoint)) {
            return false;
        }
        Waypoint waypoint = (Waypoint) obj;
        return Objects.equals(this.coordinates, waypoint.coordinates) && Objects.equals(this.type, waypoint.type) && this.transitRadiusInMeters == waypoint.transitRadiusInMeters && Objects.equals(this.headingInDegrees, waypoint.headingInDegrees) && Objects.equals(this.sideOfStreetHint, waypoint.sideOfStreetHint) && Objects.equals(this.displayLocation, waypoint.displayLocation) && Objects.equals(this.minCourseDistanceInMeters, waypoint.minCourseDistanceInMeters) && Objects.equals(this.nameHint, waypoint.nameHint) && Objects.equals(this.matchSideOfStreet, waypoint.matchSideOfStreet) && Objects.equals(this.duration, waypoint.duration) && Objects.equals(this.segmentHint, waypoint.segmentHint) && Objects.equals(this.onRoadThresholdInMeters, waypoint.onRoadThresholdInMeters) && Objects.equals(this.chargingStop, waypoint.chargingStop) && Objects.equals(this.currentWeightChangeInKilograms, waypoint.currentWeightChangeInKilograms);
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.coordinates;
        int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        WaypointType waypointType = this.type;
        int iHashCode2 = (((iHashCode + (waypointType != null ? waypointType.hashCode() : 0)) * 31) + this.transitRadiusInMeters) * 31;
        Double d = this.headingInDegrees;
        int iHashCode3 = (iHashCode2 + (d != null ? d.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates2 = this.sideOfStreetHint;
        int iHashCode4 = (iHashCode3 + (geoCoordinates2 != null ? geoCoordinates2.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates3 = this.displayLocation;
        int iHashCode5 = (iHashCode4 + (geoCoordinates3 != null ? geoCoordinates3.hashCode() : 0)) * 31;
        Integer num = this.minCourseDistanceInMeters;
        int iHashCode6 = (iHashCode5 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.nameHint;
        int iHashCode7 = (iHashCode6 + (str != null ? str.hashCode() : 0)) * 31;
        MatchSideOfStreet matchSideOfStreet = this.matchSideOfStreet;
        int iHashCode8 = (iHashCode7 + (matchSideOfStreet != null ? matchSideOfStreet.hashCode() : 0)) * 31;
        Duration duration = this.duration;
        int iHashCode9 = (iHashCode8 + (duration != null ? duration.hashCode() : 0)) * 31;
        SegmentReference segmentReference = this.segmentHint;
        int iHashCode10 = (iHashCode9 + (segmentReference != null ? segmentReference.hashCode() : 0)) * 31;
        Integer num2 = this.onRoadThresholdInMeters;
        int iHashCode11 = (iHashCode10 + (num2 != null ? num2.hashCode() : 0)) * 31;
        ChargingStop chargingStop = this.chargingStop;
        int iHashCode12 = (iHashCode11 + (chargingStop != null ? chargingStop.hashCode() : 0)) * 31;
        Integer num3 = this.currentWeightChangeInKilograms;
        return iHashCode12 + (num3 != null ? num3.hashCode() : 0);
    }
}
