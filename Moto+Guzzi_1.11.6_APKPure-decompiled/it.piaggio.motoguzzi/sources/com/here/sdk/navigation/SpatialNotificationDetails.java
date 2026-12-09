package com.here.sdk.navigation;

import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SpatialNotificationDetails {
    public SpatialAudioCuePanning audioCuePanning;
    public Duration estimatedAudioCueDuration;
    public double initialAzimuthInDegrees;

    public SpatialNotificationDetails(double d, SpatialAudioCuePanning spatialAudioCuePanning, Duration duration) {
        this.initialAzimuthInDegrees = d;
        this.audioCuePanning = spatialAudioCuePanning;
        this.estimatedAudioCueDuration = duration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpatialNotificationDetails)) {
            return false;
        }
        SpatialNotificationDetails spatialNotificationDetails = (SpatialNotificationDetails) obj;
        return Double.compare(this.initialAzimuthInDegrees, spatialNotificationDetails.initialAzimuthInDegrees) == 0 && Objects.equals(this.audioCuePanning, spatialNotificationDetails.audioCuePanning) && Objects.equals(this.estimatedAudioCueDuration, spatialNotificationDetails.estimatedAudioCueDuration);
    }

    public int hashCode() {
        int iDoubleToLongBits = (217 + ((int) (Double.doubleToLongBits(this.initialAzimuthInDegrees) ^ (Double.doubleToLongBits(this.initialAzimuthInDegrees) >>> 32)))) * 31;
        SpatialAudioCuePanning spatialAudioCuePanning = this.audioCuePanning;
        int iHashCode = (iDoubleToLongBits + (spatialAudioCuePanning != null ? spatialAudioCuePanning.hashCode() : 0)) * 31;
        Duration duration = this.estimatedAudioCueDuration;
        return iHashCode + (duration != null ? duration.hashCode() : 0);
    }
}
