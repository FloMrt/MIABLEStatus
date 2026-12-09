package com.here.sdk.routing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficOnRoute {
    public int lastTraveledSectionIndex = 0;
    public int traveledDistanceOnLastSectionInMeters = 0;
    public List<TrafficOnSection> trafficSections = new ArrayList();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrafficOnRoute)) {
            return false;
        }
        TrafficOnRoute trafficOnRoute = (TrafficOnRoute) obj;
        return this.lastTraveledSectionIndex == trafficOnRoute.lastTraveledSectionIndex && this.traveledDistanceOnLastSectionInMeters == trafficOnRoute.traveledDistanceOnLastSectionInMeters && Objects.equals(this.trafficSections, trafficOnRoute.trafficSections);
    }

    public int hashCode() {
        int i = (((217 + this.lastTraveledSectionIndex) * 31) + this.traveledDistanceOnLastSectionInMeters) * 31;
        List<TrafficOnSection> list = this.trafficSections;
        return i + (list != null ? list.hashCode() : 0);
    }
}
