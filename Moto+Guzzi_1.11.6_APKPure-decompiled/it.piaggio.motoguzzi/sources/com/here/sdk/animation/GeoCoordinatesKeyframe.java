package com.here.sdk.animation;

import com.here.sdk.core.GeoCoordinates;
import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoCoordinatesKeyframe {
    public final Duration duration;
    public final GeoCoordinates value;

    private static native GeoCoordinatesKeyframe create(GeoCoordinates geoCoordinates, Duration duration);

    public GeoCoordinatesKeyframe(GeoCoordinates geoCoordinates, Duration duration) {
        GeoCoordinatesKeyframe geoCoordinatesKeyframeCreate = create(geoCoordinates, duration);
        this.value = geoCoordinatesKeyframeCreate.value;
        this.duration = geoCoordinatesKeyframeCreate.duration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoCoordinatesKeyframe)) {
            return false;
        }
        GeoCoordinatesKeyframe geoCoordinatesKeyframe = (GeoCoordinatesKeyframe) obj;
        return Objects.equals(this.value, geoCoordinatesKeyframe.value) && Objects.equals(this.duration, geoCoordinatesKeyframe.duration);
    }

    public int hashCode() {
        GeoCoordinates geoCoordinates = this.value;
        int iHashCode = (217 + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        Duration duration = this.duration;
        return iHashCode + (duration != null ? duration.hashCode() : 0);
    }
}
