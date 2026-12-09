package com.here.sdk.gestures;

import com.here.sdk.core.Point2D;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class TouchPoint {
    public Point2D coordinates;
    public long id;
    public TouchPhase phase;

    TouchPoint(long j, Point2D point2D, TouchPhase touchPhase) {
        this.id = j;
        this.coordinates = point2D;
        this.phase = touchPhase;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TouchPoint)) {
            return false;
        }
        TouchPoint touchPoint = (TouchPoint) obj;
        return this.id == touchPoint.id && Objects.equals(this.coordinates, touchPoint.coordinates) && Objects.equals(this.phase, touchPoint.phase);
    }

    public int hashCode() {
        long j = this.id;
        int i = (217 + ((int) (j ^ (j >>> 32)))) * 31;
        Point2D point2D = this.coordinates;
        int iHashCode = (i + (point2D != null ? point2D.hashCode() : 0)) * 31;
        TouchPhase touchPhase = this.phase;
        return iHashCode + (touchPhase != null ? touchPhase.hashCode() : 0);
    }
}
