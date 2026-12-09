package com.here.sdk.electronichorizon;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ElectronicHorizonUpdate {
    public List<ElectronicHorizonPathSegment> addedSegments;
    public List<ElectronicHorizonPath> electronicHorizonPaths;
    public List<ElectronicHorizonPathSegmentId> removedSegmentIds;

    public ElectronicHorizonUpdate(List<ElectronicHorizonPath> list, List<ElectronicHorizonPathSegment> list2, List<ElectronicHorizonPathSegmentId> list3) {
        this.electronicHorizonPaths = list;
        this.addedSegments = list2;
        this.removedSegmentIds = list3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ElectronicHorizonUpdate)) {
            return false;
        }
        ElectronicHorizonUpdate electronicHorizonUpdate = (ElectronicHorizonUpdate) obj;
        return Objects.equals(this.electronicHorizonPaths, electronicHorizonUpdate.electronicHorizonPaths) && Objects.equals(this.addedSegments, electronicHorizonUpdate.addedSegments) && Objects.equals(this.removedSegmentIds, electronicHorizonUpdate.removedSegmentIds);
    }

    public int hashCode() {
        List<ElectronicHorizonPath> list = this.electronicHorizonPaths;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<ElectronicHorizonPathSegment> list2 = this.addedSegments;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<ElectronicHorizonPathSegmentId> list3 = this.removedSegmentIds;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }
}
