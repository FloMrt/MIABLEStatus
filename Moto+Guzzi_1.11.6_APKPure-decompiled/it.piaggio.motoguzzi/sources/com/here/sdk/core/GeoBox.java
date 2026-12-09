package com.here.sdk.core;

import com.here.sdk.core.errors.InstantiationErrorException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoBox {
    public final GeoCoordinates northEastCorner;
    public final GeoCoordinates southWestCorner;

    public static native GeoBox containing(List<GeoCoordinates> list);

    public static native GeoBox envelopeGeoBoxes(List<GeoBox> list);

    public static native List<GeoBox> intersection(List<GeoBox> list);

    public native boolean contains(GeoBox geoBox);

    public native boolean contains(GeoCoordinates geoCoordinates);

    public native GeoBox envelope(GeoBox geoBox);

    public native GeoBox expandedBy(double d, double d2, double d3, double d4) throws InstantiationErrorException;

    public native List<GeoBox> intersection(GeoBox geoBox);

    public native boolean intersects(GeoBox geoBox);

    public GeoBox(GeoCoordinates geoCoordinates, GeoCoordinates geoCoordinates2) {
        this.southWestCorner = geoCoordinates;
        this.northEastCorner = geoCoordinates2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoBox)) {
            return false;
        }
        GeoBox geoBox = (GeoBox) obj;
        return Objects.equals(this.southWestCorner, geoBox.southWestCorner) && Objects.equals(this.northEastCorner, geoBox.northEastCorner);
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.southWestCorner;
        int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates2 = this.northEastCorner;
        return iHashCode + (geoCoordinates2 != null ? geoCoordinates2.hashCode() : 0);
    }
}
