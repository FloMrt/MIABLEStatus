package com.here.sdk.navigation;

import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class LocationSimulatorOptions {
    public double speedFactor = 1.0d;
    public Duration notificationInterval = Duration.ofMillis(1000);

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocationSimulatorOptions)) {
            return false;
        }
        LocationSimulatorOptions locationSimulatorOptions = (LocationSimulatorOptions) obj;
        return Double.compare(this.speedFactor, locationSimulatorOptions.speedFactor) == 0 && Objects.equals(this.notificationInterval, locationSimulatorOptions.notificationInterval);
    }

    public int hashCode() {
        int iDoubleToLongBits = (217 + ((int) (Double.doubleToLongBits(this.speedFactor) ^ (Double.doubleToLongBits(this.speedFactor) >>> 32)))) * 31;
        Duration duration = this.notificationInterval;
        return iDoubleToLongBits + (duration != null ? duration.hashCode() : 0);
    }
}
