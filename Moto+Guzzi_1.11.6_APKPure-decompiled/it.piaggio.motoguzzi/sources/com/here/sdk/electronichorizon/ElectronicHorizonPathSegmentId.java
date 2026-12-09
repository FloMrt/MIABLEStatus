package com.here.sdk.electronichorizon;

import com.here.sdk.mapdata.DirectedOCMSegmentId;
import com.here.sdk.routing.SegmentReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ElectronicHorizonPathSegmentId {
    public DirectedOCMSegmentId ocmSegmentId = null;
    public SegmentReference segmentReference = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElectronicHorizonPathSegmentId)) {
            return false;
        }
        ElectronicHorizonPathSegmentId electronicHorizonPathSegmentId = (ElectronicHorizonPathSegmentId) obj;
        return Objects.equals(this.ocmSegmentId, electronicHorizonPathSegmentId.ocmSegmentId) && Objects.equals(this.segmentReference, electronicHorizonPathSegmentId.segmentReference);
    }

    public int hashCode() {
        DirectedOCMSegmentId directedOCMSegmentId = this.ocmSegmentId;
        int iHashCode = (217 + (directedOCMSegmentId != null ? directedOCMSegmentId.hashCode() : 0)) * 31;
        SegmentReference segmentReference = this.segmentReference;
        return iHashCode + (segmentReference != null ? segmentReference.hashCode() : 0);
    }
}
