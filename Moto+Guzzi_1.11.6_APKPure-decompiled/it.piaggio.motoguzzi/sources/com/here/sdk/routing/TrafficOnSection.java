package com.here.sdk.routing;

import com.here.sdk.core.GeoCoordinates;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficOnSection {
    public RoutePlace arrivalPlace;
    public RoutePlace departurePlace;
    public List<GeoCoordinates> geometry = new ArrayList();
    public List<TrafficOnSpan> trafficSpans = new ArrayList();
    public List<TrafficIncidentOnRoute> trafficIncidents = new ArrayList();

    public TrafficOnSection(RoutePlace routePlace, RoutePlace routePlace2) {
        this.departurePlace = routePlace;
        this.arrivalPlace = routePlace2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrafficOnSection)) {
            return false;
        }
        TrafficOnSection trafficOnSection = (TrafficOnSection) obj;
        return Objects.equals(this.geometry, trafficOnSection.geometry) && Objects.equals(this.trafficSpans, trafficOnSection.trafficSpans) && Objects.equals(this.trafficIncidents, trafficOnSection.trafficIncidents) && Objects.equals(this.departurePlace, trafficOnSection.departurePlace) && Objects.equals(this.arrivalPlace, trafficOnSection.arrivalPlace);
    }

    public int hashCode() {
        List<GeoCoordinates> list = this.geometry;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<TrafficOnSpan> list2 = this.trafficSpans;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<TrafficIncidentOnRoute> list3 = this.trafficIncidents;
        int iHashCode3 = (iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31;
        RoutePlace routePlace = this.departurePlace;
        int iHashCode4 = (iHashCode3 + (routePlace != null ? routePlace.hashCode() : 0)) * 31;
        RoutePlace routePlace2 = this.arrivalPlace;
        return iHashCode4 + (routePlace2 != null ? routePlace2.hashCode() : 0);
    }
}
