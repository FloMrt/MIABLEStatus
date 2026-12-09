package com.here.sdk.core;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoCoordinatesUpdate {
    public final Double altitude;
    public final Double latitude;
    public final Double longitude;

    private static native GeoCoordinatesUpdate make(GeoCoordinates geoCoordinates);

    private static native GeoCoordinatesUpdate make(Double d, Double d2);

    private static native GeoCoordinatesUpdate make(Double d, Double d2, Double d3);

    public GeoCoordinatesUpdate(Double d, Double d2) {
        GeoCoordinatesUpdate geoCoordinatesUpdateMake = make(d, d2);
        this.latitude = geoCoordinatesUpdateMake.latitude;
        this.longitude = geoCoordinatesUpdateMake.longitude;
        this.altitude = geoCoordinatesUpdateMake.altitude;
    }

    public GeoCoordinatesUpdate(Double d, Double d2, Double d3) {
        GeoCoordinatesUpdate geoCoordinatesUpdateMake = make(d, d2, d3);
        this.latitude = geoCoordinatesUpdateMake.latitude;
        this.longitude = geoCoordinatesUpdateMake.longitude;
        this.altitude = geoCoordinatesUpdateMake.altitude;
    }

    public GeoCoordinatesUpdate(GeoCoordinates geoCoordinates) {
        GeoCoordinatesUpdate geoCoordinatesUpdateMake = make(geoCoordinates);
        this.latitude = geoCoordinatesUpdateMake.latitude;
        this.longitude = geoCoordinatesUpdateMake.longitude;
        this.altitude = geoCoordinatesUpdateMake.altitude;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoCoordinatesUpdate)) {
            return false;
        }
        GeoCoordinatesUpdate geoCoordinatesUpdate = (GeoCoordinatesUpdate) obj;
        return Objects.equals(this.latitude, geoCoordinatesUpdate.latitude) && Objects.equals(this.longitude, geoCoordinatesUpdate.longitude) && Objects.equals(this.altitude, geoCoordinatesUpdate.altitude);
    }

    public int hashCode() {
        Double d = this.latitude;
        int iHashCode = (217 + (d != null ? d.hashCode() : 0)) * 31;
        Double d2 = this.longitude;
        int iHashCode2 = (iHashCode + (d2 != null ? d2.hashCode() : 0)) * 31;
        Double d3 = this.altitude;
        return iHashCode2 + (d3 != null ? d3.hashCode() : 0);
    }
}
