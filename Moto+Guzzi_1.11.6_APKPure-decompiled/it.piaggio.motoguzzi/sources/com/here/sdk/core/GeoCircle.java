package com.here.sdk.core;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoCircle {
    public final GeoCoordinates center;
    public final double radiusInMeters;

    private static native GeoCircle make(GeoCoordinates geoCoordinates, double d);

    public GeoCircle(GeoCoordinates geoCoordinates, double d) {
        GeoCircle geoCircleMake = make(geoCoordinates, d);
        this.center = geoCircleMake.center;
        this.radiusInMeters = geoCircleMake.radiusInMeters;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoCircle)) {
            return false;
        }
        GeoCircle geoCircle = (GeoCircle) obj;
        return Objects.equals(this.center, geoCircle.center) && Double.compare(this.radiusInMeters, geoCircle.radiusInMeters) == 0;
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.center;
        return ((217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.radiusInMeters) ^ (Double.doubleToLongBits(this.radiusInMeters) >>> 32)));
    }
}
