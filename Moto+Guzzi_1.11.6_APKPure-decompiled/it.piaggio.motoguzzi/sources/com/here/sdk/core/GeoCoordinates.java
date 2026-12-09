package com.here.sdk.core;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoCoordinates {
    public final Double altitude;
    public final double latitude;
    public final double longitude;

    public static native GeoCoordinates fromString(String str);

    private static native GeoCoordinates make(double d, double d2);

    private static native GeoCoordinates make(double d, double d2, double d3);

    public native double distanceTo(GeoCoordinates geoCoordinates);

    public native GeoCoordinates interpolate(GeoCoordinates geoCoordinates, double d);

    public GeoCoordinates(double d, double d2, double d3) {
        GeoCoordinates geoCoordinatesMake = make(d, d2, d3);
        this.latitude = geoCoordinatesMake.latitude;
        this.longitude = geoCoordinatesMake.longitude;
        this.altitude = geoCoordinatesMake.altitude;
    }

    public GeoCoordinates(double d, double d2) {
        GeoCoordinates geoCoordinatesMake = make(d, d2);
        this.latitude = geoCoordinatesMake.latitude;
        this.longitude = geoCoordinatesMake.longitude;
        this.altitude = geoCoordinatesMake.altitude;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoCoordinates)) {
            return false;
        }
        GeoCoordinates geoCoordinates = (GeoCoordinates) obj;
        return Double.compare(this.latitude, geoCoordinates.latitude) == 0 && Double.compare(this.longitude, geoCoordinates.longitude) == 0 && Objects.equals(this.altitude, geoCoordinates.altitude);
    }

    public int hashCode() {
        int iDoubleToLongBits = (((217 + ((int) (Double.doubleToLongBits(this.latitude) ^ (Double.doubleToLongBits(this.latitude) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.longitude) ^ (Double.doubleToLongBits(this.longitude) >>> 32)))) * 31;
        Double d = this.altitude;
        return iDoubleToLongBits + (d != null ? d.hashCode() : 0);
    }
}
