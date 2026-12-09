package com.here.sdk.core;

/* JADX INFO: loaded from: classes4.dex */
public final class Anchor2D {
    public double horizontal;
    public double vertical;

    private static native Anchor2D make();

    private static native Anchor2D make(double d, double d2);

    public Anchor2D() {
        Anchor2D anchor2DMake = make();
        this.horizontal = anchor2DMake.horizontal;
        this.vertical = anchor2DMake.vertical;
    }

    public Anchor2D(double d, double d2) {
        Anchor2D anchor2DMake = make(d, d2);
        this.horizontal = anchor2DMake.horizontal;
        this.vertical = anchor2DMake.vertical;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Anchor2D)) {
            return false;
        }
        Anchor2D anchor2D = (Anchor2D) obj;
        return Double.compare(this.horizontal, anchor2D.horizontal) == 0 && Double.compare(this.vertical, anchor2D.vertical) == 0;
    }

    public int hashCode() {
        return ((217 + ((int) (Double.doubleToLongBits(this.horizontal) ^ (Double.doubleToLongBits(this.horizontal) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.vertical) ^ (Double.doubleToLongBits(this.vertical) >>> 32)));
    }
}
