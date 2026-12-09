package com.here.sdk.mapdata;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SegmentConnectivities {
    public List<Connectivity> sourceConnectivities;
    public List<Connectivity> targetConnectivities;

    public SegmentConnectivities(List<Connectivity> list, List<Connectivity> list2) {
        this.sourceConnectivities = list;
        this.targetConnectivities = list2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SegmentConnectivities)) {
            return false;
        }
        SegmentConnectivities segmentConnectivities = (SegmentConnectivities) obj;
        return Objects.equals(this.sourceConnectivities, segmentConnectivities.sourceConnectivities) && Objects.equals(this.targetConnectivities, segmentConnectivities.targetConnectivities);
    }

    public int hashCode() {
        List<Connectivity> list = this.sourceConnectivities;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<Connectivity> list2 = this.targetConnectivities;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }
}
