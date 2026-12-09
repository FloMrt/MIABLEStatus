package com.here.sdk.core;

import com.here.sdk.core.errors.InstantiationErrorException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoPolyline {
    public final List<GeoCoordinates> vertices;

    private static native GeoPolyline make(GeoBox geoBox);

    private static native GeoPolyline make(List<GeoCoordinates> list) throws InstantiationErrorException;

    public native GeoCoordinates coordinatesAtOffsetInMeters(double d, GeoPolylineDirection geoPolylineDirection);

    public native long getNearestIndexTo(GeoCoordinates geoCoordinates);

    native GeoCoordinates getNearestTo(GeoCoordinates geoCoordinates);

    public GeoPolyline(List<GeoCoordinates> list) throws InstantiationErrorException {
        this.vertices = make(list).vertices;
    }

    public GeoPolyline(GeoBox geoBox) {
        this.vertices = make(geoBox).vertices;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GeoPolyline) {
            return Objects.equals(this.vertices, ((GeoPolyline) obj).vertices);
        }
        return false;
    }

    public int hashCode() {
        List<GeoCoordinates> list = this.vertices;
        return 217 + (list != null ? list.hashCode() : 0);
    }
}
