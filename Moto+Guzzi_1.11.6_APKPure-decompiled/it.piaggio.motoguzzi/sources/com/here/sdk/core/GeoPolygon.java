package com.here.sdk.core;

import com.here.sdk.core.errors.InstantiationErrorException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoPolygon {
    public final List<List<GeoCoordinates>> innerBoundaries;
    public final List<GeoCoordinates> vertices;

    private static native GeoPolygon make(GeoBox geoBox);

    private static native GeoPolygon make(GeoCircle geoCircle);

    private static native GeoPolygon make(List<GeoCoordinates> list) throws InstantiationErrorException;

    private static native GeoPolygon make(List<GeoCoordinates> list, List<List<GeoCoordinates>> list2) throws InstantiationErrorException;

    public GeoPolygon(List<GeoCoordinates> list) throws InstantiationErrorException {
        GeoPolygon geoPolygonMake = make(list);
        this.vertices = geoPolygonMake.vertices;
        this.innerBoundaries = geoPolygonMake.innerBoundaries;
    }

    public GeoPolygon(List<GeoCoordinates> list, List<List<GeoCoordinates>> list2) throws InstantiationErrorException {
        GeoPolygon geoPolygonMake = make(list, list2);
        this.vertices = geoPolygonMake.vertices;
        this.innerBoundaries = geoPolygonMake.innerBoundaries;
    }

    public GeoPolygon(GeoCircle geoCircle) {
        GeoPolygon geoPolygonMake = make(geoCircle);
        this.vertices = geoPolygonMake.vertices;
        this.innerBoundaries = geoPolygonMake.innerBoundaries;
    }

    public GeoPolygon(GeoBox geoBox) {
        GeoPolygon geoPolygonMake = make(geoBox);
        this.vertices = geoPolygonMake.vertices;
        this.innerBoundaries = geoPolygonMake.innerBoundaries;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoPolygon)) {
            return false;
        }
        GeoPolygon geoPolygon = (GeoPolygon) obj;
        return Objects.equals(this.vertices, geoPolygon.vertices) && Objects.equals(this.innerBoundaries, geoPolygon.innerBoundaries);
    }

    public int hashCode() {
        List<GeoCoordinates> list = this.vertices;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<List<GeoCoordinates>> list2 = this.innerBoundaries;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }
}
