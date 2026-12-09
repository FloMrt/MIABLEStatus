package com.here.sdk.animation;

import com.here.sdk.core.Point2D;
import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Point2DKeyframe {
    public final Duration duration;
    public final Point2D value;

    private static native Point2DKeyframe create(Point2D point2D, Duration duration);

    public Point2DKeyframe(Point2D point2D, Duration duration) {
        Point2DKeyframe point2DKeyframeCreate = create(point2D, duration);
        this.value = point2DKeyframeCreate.value;
        this.duration = point2DKeyframeCreate.duration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Point2DKeyframe)) {
            return false;
        }
        Point2DKeyframe point2DKeyframe = (Point2DKeyframe) obj;
        return Objects.equals(this.value, point2DKeyframe.value) && Objects.equals(this.duration, point2DKeyframe.duration);
    }

    public int hashCode() {
        Point2D point2D = this.value;
        int iHashCode = (217 + (point2D != null ? point2D.hashCode() : 0)) * 31;
        Duration duration = this.duration;
        return iHashCode + (duration != null ? duration.hashCode() : 0);
    }
}
