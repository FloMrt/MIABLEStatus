package com.here.sdk.core;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ParameterConfiguration {
    public Pedestrian pedestrian = new Pedestrian();

    public static final class Pedestrian {
        public double walkingSpeedInMetersPerSecond = 1.0d;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return (obj instanceof Pedestrian) && Double.compare(this.walkingSpeedInMetersPerSecond, ((Pedestrian) obj).walkingSpeedInMetersPerSecond) == 0;
        }

        public int hashCode() {
            return 217 + ((int) (Double.doubleToLongBits(this.walkingSpeedInMetersPerSecond) ^ (Double.doubleToLongBits(this.walkingSpeedInMetersPerSecond) >>> 32)));
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ParameterConfiguration) {
            return Objects.equals(this.pedestrian, ((ParameterConfiguration) obj).pedestrian);
        }
        return false;
    }

    public int hashCode() {
        Pedestrian pedestrian = this.pedestrian;
        return 217 + (pedestrian != null ? pedestrian.hashCode() : 0);
    }
}
