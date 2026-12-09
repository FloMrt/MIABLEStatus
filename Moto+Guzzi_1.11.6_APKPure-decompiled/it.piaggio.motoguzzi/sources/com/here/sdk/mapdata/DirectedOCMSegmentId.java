package com.here.sdk.mapdata;

import com.here.sdk.routing.TravelDirection;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class DirectedOCMSegmentId {
    public OCMSegmentId id;
    public TravelDirection travelDirection = TravelDirection.BIDIRECTIONAL;

    public DirectedOCMSegmentId(OCMSegmentId oCMSegmentId) {
        this.id = oCMSegmentId;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DirectedOCMSegmentId)) {
            return false;
        }
        DirectedOCMSegmentId directedOCMSegmentId = (DirectedOCMSegmentId) obj;
        return Objects.equals(this.id, directedOCMSegmentId.id) && Objects.equals(this.travelDirection, directedOCMSegmentId.travelDirection);
    }

    public int hashCode() {
        OCMSegmentId oCMSegmentId = this.id;
        int iHashCode = (217 + (oCMSegmentId != null ? oCMSegmentId.hashCode() : 0)) * 31;
        TravelDirection travelDirection = this.travelDirection;
        return iHashCode + (travelDirection != null ? travelDirection.hashCode() : 0);
    }
}
