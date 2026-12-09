package com.here.sdk.core;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoOrientationUpdate {
    public final Double bearing;
    public final Double tilt;

    private static native GeoOrientationUpdate make(GeoOrientation geoOrientation);

    private static native GeoOrientationUpdate make(Double d, Double d2);

    public GeoOrientationUpdate(Double d, Double d2) {
        GeoOrientationUpdate geoOrientationUpdateMake = make(d, d2);
        this.bearing = geoOrientationUpdateMake.bearing;
        this.tilt = geoOrientationUpdateMake.tilt;
    }

    public GeoOrientationUpdate(GeoOrientation geoOrientation) {
        GeoOrientationUpdate geoOrientationUpdateMake = make(geoOrientation);
        this.bearing = geoOrientationUpdateMake.bearing;
        this.tilt = geoOrientationUpdateMake.tilt;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoOrientationUpdate)) {
            return false;
        }
        GeoOrientationUpdate geoOrientationUpdate = (GeoOrientationUpdate) obj;
        return Objects.equals(this.bearing, geoOrientationUpdate.bearing) && Objects.equals(this.tilt, geoOrientationUpdate.tilt);
    }

    public int hashCode() {
        Double d = this.bearing;
        int iHashCode = (217 + (d != null ? d.hashCode() : 0)) * 31;
        Double d2 = this.tilt;
        return iHashCode + (d2 != null ? d2.hashCode() : 0);
    }
}
