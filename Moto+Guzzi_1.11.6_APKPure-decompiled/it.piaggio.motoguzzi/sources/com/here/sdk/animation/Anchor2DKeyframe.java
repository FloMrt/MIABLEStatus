package com.here.sdk.animation;

import com.here.sdk.core.Anchor2D;
import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Anchor2DKeyframe {
    public final Duration duration;
    public final Anchor2D value;

    private static native Anchor2DKeyframe create(Anchor2D anchor2D, Duration duration);

    public Anchor2DKeyframe(Anchor2D anchor2D, Duration duration) {
        Anchor2DKeyframe anchor2DKeyframeCreate = create(anchor2D, duration);
        this.value = anchor2DKeyframeCreate.value;
        this.duration = anchor2DKeyframeCreate.duration;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Anchor2DKeyframe)) {
            return false;
        }
        Anchor2DKeyframe anchor2DKeyframe = (Anchor2DKeyframe) obj;
        return Objects.equals(this.value, anchor2DKeyframe.value) && Objects.equals(this.duration, anchor2DKeyframe.duration);
    }

    public int hashCode() {
        Anchor2D anchor2D = this.value;
        int iHashCode = (217 + (anchor2D != null ? anchor2D.hashCode() : 0)) * 31;
        Duration duration = this.duration;
        return iHashCode + (duration != null ? duration.hashCode() : 0);
    }
}
