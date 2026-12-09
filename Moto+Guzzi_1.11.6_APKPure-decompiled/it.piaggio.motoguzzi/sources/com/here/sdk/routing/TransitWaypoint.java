package com.here.sdk.routing;

import com.here.sdk.core.GeoCoordinates;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TransitWaypoint {
    public GeoCoordinates coordinates;
    public String placeName = null;

    public TransitWaypoint(GeoCoordinates geoCoordinates) {
        this.coordinates = geoCoordinates;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TransitWaypoint)) {
            return false;
        }
        TransitWaypoint transitWaypoint = (TransitWaypoint) obj;
        return Objects.equals(this.coordinates, transitWaypoint.coordinates) && Objects.equals(this.placeName, transitWaypoint.placeName);
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.coordinates;
        int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        String str = this.placeName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
