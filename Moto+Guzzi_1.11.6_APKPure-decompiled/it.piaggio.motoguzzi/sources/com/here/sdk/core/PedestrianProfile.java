package com.here.sdk.core;

/* JADX INFO: loaded from: classes4.dex */
public final class PedestrianProfile {
    public double walkingSpeedInMetersPerSecond = 1.0d;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof PedestrianProfile) && Double.compare(this.walkingSpeedInMetersPerSecond, ((PedestrianProfile) obj).walkingSpeedInMetersPerSecond) == 0;
    }

    public int hashCode() {
        return 217 + ((int) (Double.doubleToLongBits(this.walkingSpeedInMetersPerSecond) ^ (Double.doubleToLongBits(this.walkingSpeedInMetersPerSecond) >>> 32)));
    }
}
