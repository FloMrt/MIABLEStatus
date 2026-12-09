package com.here.sdk.core;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoCorridor {
    public final Integer halfWidthInMeters;
    public final List<GeoCoordinates> polyline;

    private static native GeoCorridor make(List<GeoCoordinates> list);

    private static native GeoCorridor make(List<GeoCoordinates> list, int i);

    public GeoCorridor(List<GeoCoordinates> list, int i) {
        GeoCorridor geoCorridorMake = make(list, i);
        this.polyline = geoCorridorMake.polyline;
        this.halfWidthInMeters = geoCorridorMake.halfWidthInMeters;
    }

    public GeoCorridor(List<GeoCoordinates> list) {
        GeoCorridor geoCorridorMake = make(list);
        this.polyline = geoCorridorMake.polyline;
        this.halfWidthInMeters = geoCorridorMake.halfWidthInMeters;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoCorridor)) {
            return false;
        }
        GeoCorridor geoCorridor = (GeoCorridor) obj;
        return Objects.equals(this.polyline, geoCorridor.polyline) && Objects.equals(this.halfWidthInMeters, geoCorridor.halfWidthInMeters);
    }

    public int hashCode() {
        List<GeoCoordinates> list = this.polyline;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        Integer num = this.halfWidthInMeters;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }
}
