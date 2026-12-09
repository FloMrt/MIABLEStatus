package com.here.sdk.mapdata;

import com.here.sdk.transport.TransportType;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Connectivity {
    public List<TransportType> access;
    public DirectedOCMSegmentId directedSegmentId;

    public Connectivity(DirectedOCMSegmentId directedOCMSegmentId, List<TransportType> list) {
        this.directedSegmentId = directedOCMSegmentId;
        this.access = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Connectivity)) {
            return false;
        }
        Connectivity connectivity = (Connectivity) obj;
        return Objects.equals(this.directedSegmentId, connectivity.directedSegmentId) && Objects.equals(this.access, connectivity.access);
    }

    public int hashCode() {
        DirectedOCMSegmentId directedOCMSegmentId = this.directedSegmentId;
        int iHashCode = (217 + (directedOCMSegmentId != null ? directedOCMSegmentId.hashCode() : 0)) * 31;
        List<TransportType> list = this.access;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }
}
