package com.here.sdk.animation;

import com.here.sdk.core.GeoOrientation;
import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoOrientationKeyframe {
    public final Duration duration;
    public final GeoOrientation value;

    private static native GeoOrientationKeyframe create(GeoOrientation geoOrientation, Duration duration);

    public GeoOrientationKeyframe(GeoOrientation geoOrientation, Duration duration) {
        GeoOrientationKeyframe geoOrientationKeyframeCreate = create(geoOrientation, duration);
        this.value = geoOrientationKeyframeCreate.value;
        this.duration = geoOrientationKeyframeCreate.duration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoOrientationKeyframe)) {
            return false;
        }
        GeoOrientationKeyframe geoOrientationKeyframe = (GeoOrientationKeyframe) obj;
        return Objects.equals(this.value, geoOrientationKeyframe.value) && Objects.equals(this.duration, geoOrientationKeyframe.duration);
    }

    public int hashCode() {
        GeoOrientation geoOrientation = this.value;
        int iHashCode = (217 + (geoOrientation != null ? geoOrientation.hashCode() : 0)) * 31;
        Duration duration = this.duration;
        return iHashCode + (duration != null ? duration.hashCode() : 0);
    }
}
