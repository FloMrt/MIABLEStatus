package com.here.sdk.electronichorizon;

/* JADX INFO: loaded from: classes4.dex */
public final class ElectronicHorizonPathPosition {
    public int pathIndex;
    public int pathSegmentIndex;
    public double pathSegmentOffsetInMeters;

    public ElectronicHorizonPathPosition(int i, int i2, double d) {
        this.pathIndex = i;
        this.pathSegmentIndex = i2;
        this.pathSegmentOffsetInMeters = d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElectronicHorizonPathPosition)) {
            return false;
        }
        ElectronicHorizonPathPosition electronicHorizonPathPosition = (ElectronicHorizonPathPosition) obj;
        return this.pathIndex == electronicHorizonPathPosition.pathIndex && this.pathSegmentIndex == electronicHorizonPathPosition.pathSegmentIndex && Double.compare(this.pathSegmentOffsetInMeters, electronicHorizonPathPosition.pathSegmentOffsetInMeters) == 0;
    }

    public int hashCode() {
        return ((((217 + this.pathIndex) * 31) + this.pathSegmentIndex) * 31) + ((int) (Double.doubleToLongBits(this.pathSegmentOffsetInMeters) ^ (Double.doubleToLongBits(this.pathSegmentOffsetInMeters) >>> 32)));
    }
}
