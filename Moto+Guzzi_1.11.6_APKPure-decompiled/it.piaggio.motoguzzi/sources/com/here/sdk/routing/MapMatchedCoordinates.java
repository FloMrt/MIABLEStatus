package com.here.sdk.routing;

import com.here.sdk.core.GeoCoordinates;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMatchedCoordinates {
    public GeoCoordinates matchedCoordinates;
    public GeoCoordinates originalCoordinates;

    public MapMatchedCoordinates(GeoCoordinates geoCoordinates, GeoCoordinates geoCoordinates2) {
        this.originalCoordinates = geoCoordinates;
        this.matchedCoordinates = geoCoordinates2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapMatchedCoordinates)) {
            return false;
        }
        MapMatchedCoordinates mapMatchedCoordinates = (MapMatchedCoordinates) obj;
        return Objects.equals(this.originalCoordinates, mapMatchedCoordinates.originalCoordinates) && Objects.equals(this.matchedCoordinates, mapMatchedCoordinates.matchedCoordinates);
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.originalCoordinates;
        int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates2 = this.matchedCoordinates;
        return iHashCode + (geoCoordinates2 != null ? geoCoordinates2.hashCode() : 0);
    }
}
