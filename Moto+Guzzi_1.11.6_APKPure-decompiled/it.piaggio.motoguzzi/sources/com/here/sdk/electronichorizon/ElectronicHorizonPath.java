package com.here.sdk.electronichorizon;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ElectronicHorizonPath {
    public int level;
    public Integer parentPathIndex = null;
    public Integer parentSegmentIndex = null;
    public double probability;
    public List<ElectronicHorizonPathSegment> segments;

    public ElectronicHorizonPath(List<ElectronicHorizonPathSegment> list, double d, int i) {
        this.segments = list;
        this.probability = d;
        this.level = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElectronicHorizonPath)) {
            return false;
        }
        ElectronicHorizonPath electronicHorizonPath = (ElectronicHorizonPath) obj;
        return Objects.equals(this.parentPathIndex, electronicHorizonPath.parentPathIndex) && Objects.equals(this.parentSegmentIndex, electronicHorizonPath.parentSegmentIndex) && Objects.equals(this.segments, electronicHorizonPath.segments) && Double.compare(this.probability, electronicHorizonPath.probability) == 0 && this.level == electronicHorizonPath.level;
    }

    public int hashCode() {
        Integer num = this.parentPathIndex;
        int iHashCode = (217 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.parentSegmentIndex;
        int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
        List<ElectronicHorizonPathSegment> list = this.segments;
        return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.probability) ^ (Double.doubleToLongBits(this.probability) >>> 32)))) * 31) + this.level;
    }
}
