package com.here.sdk.venue.routing;

import com.here.sdk.core.GeoCoordinates;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class VenueWaypoint {
    public GeoCoordinates coordinates;
    public String venueId = null;
    public String levelId = null;

    VenueWaypoint(GeoCoordinates geoCoordinates) {
        this.coordinates = geoCoordinates;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VenueWaypoint)) {
            return false;
        }
        VenueWaypoint venueWaypoint = (VenueWaypoint) obj;
        return Objects.equals(this.coordinates, venueWaypoint.coordinates) && Objects.equals(this.venueId, venueWaypoint.venueId) && Objects.equals(this.levelId, venueWaypoint.levelId);
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.coordinates;
        int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        String str = this.venueId;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.levelId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
