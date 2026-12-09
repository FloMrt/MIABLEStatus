package com.here.sdk.routing;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SegmentReference {
    public Long localId;
    public double offsetEnd;
    public double offsetStart;
    public String segmentId;
    public long tilePartitionId;
    public TravelDirection travelDirection;

    public static native SegmentReference fromString(String str);

    public SegmentReference() {
        this.segmentId = "";
        this.travelDirection = TravelDirection.BIDIRECTIONAL;
        this.offsetStart = 0.0d;
        this.offsetEnd = 1.0d;
        this.tilePartitionId = 0L;
        this.localId = 0L;
    }

    public SegmentReference(String str) {
        this.segmentId = str;
        this.travelDirection = TravelDirection.BIDIRECTIONAL;
        this.offsetStart = 0.0d;
        this.offsetEnd = 1.0d;
        this.tilePartitionId = 0L;
        this.localId = 0L;
    }

    public SegmentReference(String str, TravelDirection travelDirection) {
        this.segmentId = str;
        this.travelDirection = travelDirection;
        this.offsetStart = 0.0d;
        this.offsetEnd = 1.0d;
        this.tilePartitionId = 0L;
        this.localId = 0L;
    }

    public SegmentReference(String str, TravelDirection travelDirection, double d) {
        this.segmentId = str;
        this.travelDirection = travelDirection;
        this.offsetStart = d;
        this.offsetEnd = 1.0d;
        this.tilePartitionId = 0L;
        this.localId = 0L;
    }

    public SegmentReference(String str, TravelDirection travelDirection, double d, double d2) {
        this.segmentId = str;
        this.travelDirection = travelDirection;
        this.offsetStart = d;
        this.offsetEnd = d2;
        this.tilePartitionId = 0L;
        this.localId = 0L;
    }

    public SegmentReference(String str, TravelDirection travelDirection, double d, double d2, long j) {
        this.segmentId = str;
        this.travelDirection = travelDirection;
        this.offsetStart = d;
        this.offsetEnd = d2;
        this.tilePartitionId = j;
        this.localId = 0L;
    }

    public SegmentReference(String str, TravelDirection travelDirection, double d, double d2, long j, Long l) {
        this.segmentId = str;
        this.travelDirection = travelDirection;
        this.offsetStart = d;
        this.offsetEnd = d2;
        this.tilePartitionId = j;
        this.localId = l;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SegmentReference)) {
            return false;
        }
        SegmentReference segmentReference = (SegmentReference) obj;
        return Objects.equals(this.segmentId, segmentReference.segmentId) && Objects.equals(this.travelDirection, segmentReference.travelDirection) && Double.compare(this.offsetStart, segmentReference.offsetStart) == 0 && Double.compare(this.offsetEnd, segmentReference.offsetEnd) == 0 && this.tilePartitionId == segmentReference.tilePartitionId && Objects.equals(this.localId, segmentReference.localId);
    }

    public int hashCode() {
        String str = this.segmentId;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        TravelDirection travelDirection = this.travelDirection;
        int iHashCode2 = (((((iHashCode + (travelDirection != null ? travelDirection.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.offsetStart) ^ (Double.doubleToLongBits(this.offsetStart) >>> 32)))) * 31) + ((int) (Double.doubleToLongBits(this.offsetEnd) ^ (Double.doubleToLongBits(this.offsetEnd) >>> 32)))) * 31;
        long j = this.tilePartitionId;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.localId;
        return i + (l != null ? l.hashCode() : 0);
    }
}
