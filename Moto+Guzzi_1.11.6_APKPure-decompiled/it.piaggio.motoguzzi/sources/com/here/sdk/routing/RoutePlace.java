package com.here.sdk.routing;

import com.here.sdk.core.GeoCoordinates;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RoutePlace {
    public Double chargeInKilowattHours;
    public ChargingStation chargingStation;
    public GeoCoordinates displayCoordinates;
    public String id;
    IndoorLocationDataInternal indoorLocation;
    public GeoCoordinates mapMatchedCoordinates;
    public String name;
    public GeoCoordinates originalCoordinates;
    public String platform;
    public SideOfDestination sideOfDestination;
    public RoutePlaceType type;
    public Integer waypointIndex;

    public native boolean isOffRoad();

    public RoutePlace(RoutePlaceType routePlaceType, GeoCoordinates geoCoordinates) {
        this.type = routePlaceType;
        this.mapMatchedCoordinates = geoCoordinates;
        this.waypointIndex = null;
        this.originalCoordinates = null;
        this.displayCoordinates = null;
        this.chargeInKilowattHours = null;
        this.chargingStation = null;
        this.name = null;
        this.id = null;
        this.platform = null;
        this.sideOfDestination = null;
        this.indoorLocation = null;
    }

    RoutePlace(RoutePlaceType routePlaceType, Integer num, GeoCoordinates geoCoordinates, GeoCoordinates geoCoordinates2, Double d, ChargingStation chargingStation, String str, String str2, String str3, SideOfDestination sideOfDestination, IndoorLocationDataInternal indoorLocationDataInternal) {
        this.type = routePlaceType;
        this.waypointIndex = num;
        this.originalCoordinates = geoCoordinates;
        this.mapMatchedCoordinates = geoCoordinates2;
        this.chargeInKilowattHours = d;
        this.chargingStation = chargingStation;
        this.name = str;
        this.id = str2;
        this.platform = str3;
        this.sideOfDestination = sideOfDestination;
        this.indoorLocation = indoorLocationDataInternal;
        this.displayCoordinates = null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RoutePlace)) {
            return false;
        }
        RoutePlace routePlace = (RoutePlace) obj;
        return Objects.equals(this.type, routePlace.type) && Objects.equals(this.waypointIndex, routePlace.waypointIndex) && Objects.equals(this.originalCoordinates, routePlace.originalCoordinates) && Objects.equals(this.mapMatchedCoordinates, routePlace.mapMatchedCoordinates) && Objects.equals(this.displayCoordinates, routePlace.displayCoordinates) && Objects.equals(this.chargeInKilowattHours, routePlace.chargeInKilowattHours) && Objects.equals(this.chargingStation, routePlace.chargingStation) && Objects.equals(this.name, routePlace.name) && Objects.equals(this.id, routePlace.id) && Objects.equals(this.platform, routePlace.platform) && Objects.equals(this.sideOfDestination, routePlace.sideOfDestination) && Objects.equals(this.indoorLocation, routePlace.indoorLocation);
    }

    public int hashCode() {
        RoutePlaceType routePlaceType = this.type;
        int iHashCode = (217 + (routePlaceType != null ? routePlaceType.hashCode() : 0)) * 31;
        Integer num = this.waypointIndex;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates = this.originalCoordinates;
        int iHashCode3 = (iHashCode2 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates2 = this.mapMatchedCoordinates;
        int iHashCode4 = (iHashCode3 + (geoCoordinates2 != null ? geoCoordinates2.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates3 = this.displayCoordinates;
        int iHashCode5 = (iHashCode4 + (geoCoordinates3 != null ? geoCoordinates3.hashCode() : 0)) * 31;
        Double d = this.chargeInKilowattHours;
        int iHashCode6 = (iHashCode5 + (d != null ? d.hashCode() : 0)) * 31;
        ChargingStation chargingStation = this.chargingStation;
        int iHashCode7 = (iHashCode6 + (chargingStation != null ? chargingStation.hashCode() : 0)) * 31;
        String str = this.name;
        int iHashCode8 = (iHashCode7 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.id;
        int iHashCode9 = (iHashCode8 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.platform;
        int iHashCode10 = (iHashCode9 + (str3 != null ? str3.hashCode() : 0)) * 31;
        SideOfDestination sideOfDestination = this.sideOfDestination;
        int iHashCode11 = (iHashCode10 + (sideOfDestination != null ? sideOfDestination.hashCode() : 0)) * 31;
        IndoorLocationDataInternal indoorLocationDataInternal = this.indoorLocation;
        return iHashCode11 + (indoorLocationDataInternal != null ? indoorLocationDataInternal.hashCode() : 0);
    }
}
