package com.here.sdk.core;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoOrientation {
    public final double bearing;
    public final double tilt;

    private static native GeoOrientation make(double d, double d2);

    public GeoOrientation(double d, double d2) {
        GeoOrientation geoOrientationMake = make(d, d2);
        this.bearing = geoOrientationMake.bearing;
        this.tilt = geoOrientationMake.tilt;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoOrientation)) {
            return false;
        }
        GeoOrientation geoOrientation = (GeoOrientation) obj;
        return Double.compare(this.bearing, geoOrientation.bearing) == 0 && Double.compare(this.tilt, geoOrientation.tilt) == 0;
    }

    public int hashCode() {
        return ((217 + ((int) (Double.doubleToLongBits(this.bearing) ^ (Double.doubleToLongBits(this.bearing) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.tilt) ^ (Double.doubleToLongBits(this.tilt) >>> 32)));
    }
}
