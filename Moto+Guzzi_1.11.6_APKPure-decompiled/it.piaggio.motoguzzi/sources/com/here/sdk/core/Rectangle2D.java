package com.here.sdk.core;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Rectangle2D {
    public Point2D origin;
    public Size2D size;

    public Rectangle2D(Point2D point2D, Size2D size2D) {
        this.origin = point2D;
        this.size = size2D;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Rectangle2D)) {
            return false;
        }
        Rectangle2D rectangle2D = (Rectangle2D) obj;
        return Objects.equals(this.origin, rectangle2D.origin) && Objects.equals(this.size, rectangle2D.size);
    }

    public int hashCode() {
        Point2D point2D = this.origin;
        int iHashCode = (217 + (point2D != null ? point2D.hashCode() : 0)) * 31;
        Size2D size2D = this.size;
        return iHashCode + (size2D != null ? size2D.hashCode() : 0);
    }
}
