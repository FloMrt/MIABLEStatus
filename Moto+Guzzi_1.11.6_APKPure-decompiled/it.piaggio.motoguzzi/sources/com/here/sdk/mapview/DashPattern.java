package com.here.sdk.mapview;

/* JADX INFO: loaded from: classes4.dex */
public final class DashPattern {
    public final double firstDashLength;
    public final double firstGapLength;

    private static native DashPattern make(double d);

    private static native DashPattern make(double d, double d2);

    public DashPattern(double d) {
        DashPattern dashPatternMake = make(d);
        this.firstGapLength = dashPatternMake.firstGapLength;
        this.firstDashLength = dashPatternMake.firstDashLength;
    }

    public DashPattern(double d, double d2) {
        DashPattern dashPatternMake = make(d, d2);
        this.firstGapLength = dashPatternMake.firstGapLength;
        this.firstDashLength = dashPatternMake.firstDashLength;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DashPattern)) {
            return false;
        }
        DashPattern dashPattern = (DashPattern) obj;
        return Double.compare(this.firstGapLength, dashPattern.firstGapLength) == 0 && Double.compare(this.firstDashLength, dashPattern.firstDashLength) == 0;
    }

    public int hashCode() {
        return ((217 + ((int) (Double.doubleToLongBits(this.firstGapLength) ^ (Double.doubleToLongBits(this.firstGapLength) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.firstDashLength) ^ (Double.doubleToLongBits(this.firstDashLength) >>> 32)));
    }
}
