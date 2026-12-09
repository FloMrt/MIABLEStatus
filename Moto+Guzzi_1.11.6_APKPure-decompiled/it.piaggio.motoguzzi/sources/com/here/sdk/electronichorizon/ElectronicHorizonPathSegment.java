package com.here.sdk.electronichorizon;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ElectronicHorizonPathSegment {
    public double endOffsetInMeters;
    public int parentPathIndex;
    public ElectronicHorizonPathSegmentId segmentId;
    public List<Integer> sidePathIndexes = new ArrayList();
    public double startOffsetInMeters;

    public ElectronicHorizonPathSegment(ElectronicHorizonPathSegmentId electronicHorizonPathSegmentId, int i, double d, double d2) {
        this.segmentId = electronicHorizonPathSegmentId;
        this.parentPathIndex = i;
        this.startOffsetInMeters = d;
        this.endOffsetInMeters = d2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElectronicHorizonPathSegment)) {
            return false;
        }
        ElectronicHorizonPathSegment electronicHorizonPathSegment = (ElectronicHorizonPathSegment) obj;
        return Objects.equals(this.segmentId, electronicHorizonPathSegment.segmentId) && this.parentPathIndex == electronicHorizonPathSegment.parentPathIndex && Double.compare(this.startOffsetInMeters, electronicHorizonPathSegment.startOffsetInMeters) == 0 && Double.compare(this.endOffsetInMeters, electronicHorizonPathSegment.endOffsetInMeters) == 0 && Objects.equals(this.sidePathIndexes, electronicHorizonPathSegment.sidePathIndexes);
    }

    public int hashCode() {
        ElectronicHorizonPathSegmentId electronicHorizonPathSegmentId = this.segmentId;
        int iHashCode = (((((((217 + (electronicHorizonPathSegmentId != null ? electronicHorizonPathSegmentId.hashCode() : 0)) * 31) + this.parentPathIndex) * 31) + ((int) (Double.doubleToLongBits(this.startOffsetInMeters) ^ (Double.doubleToLongBits(this.startOffsetInMeters) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.endOffsetInMeters) ^ (Double.doubleToLongBits(this.endOffsetInMeters) >>> 32)))) * 31;
        List<Integer> list = this.sidePathIndexes;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }
}
