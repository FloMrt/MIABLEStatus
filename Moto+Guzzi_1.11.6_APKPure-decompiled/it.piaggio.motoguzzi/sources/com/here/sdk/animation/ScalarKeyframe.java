package com.here.sdk.animation;

import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ScalarKeyframe {
    public final Duration duration;
    public final double value;

    private static native ScalarKeyframe create(double d, Duration duration);

    public ScalarKeyframe(double d, Duration duration) {
        ScalarKeyframe scalarKeyframeCreate = create(d, duration);
        this.value = scalarKeyframeCreate.value;
        this.duration = scalarKeyframeCreate.duration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScalarKeyframe)) {
            return false;
        }
        ScalarKeyframe scalarKeyframe = (ScalarKeyframe) obj;
        return Double.compare(this.value, scalarKeyframe.value) == 0 && Objects.equals(this.duration, scalarKeyframe.duration);
    }

    public int hashCode() {
        int iDoubleToLongBits = (217 + ((int) (Double.doubleToLongBits(this.value) ^ (Double.doubleToLongBits(this.value) >>> 32)))) * 31;
        Duration duration = this.duration;
        return iDoubleToLongBits + (duration != null ? duration.hashCode() : 0);
    }
}
