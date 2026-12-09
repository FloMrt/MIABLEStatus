package com.here.sdk.navigation;

/* JADX INFO: loaded from: classes4.dex */
public final class GPXOptions {
    public double speedInMetersPerSecond = 10.0d;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof GPXOptions) && Double.compare(this.speedInMetersPerSecond, ((GPXOptions) obj).speedInMetersPerSecond) == 0;
    }

    public int hashCode() {
        return 217 + ((int) (Double.doubleToLongBits(this.speedInMetersPerSecond) ^ (Double.doubleToLongBits(this.speedInMetersPerSecond) >>> 32)));
    }
}
