package com.here.sdk.navigation;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class LaneMarkings {
    public DividerMarker centerDividerMarker = null;
    public DividerMarker laneDividerMarker = null;
    public List<LaneDirection> directions = new ArrayList();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LaneMarkings)) {
            return false;
        }
        LaneMarkings laneMarkings = (LaneMarkings) obj;
        return Objects.equals(this.centerDividerMarker, laneMarkings.centerDividerMarker) && Objects.equals(this.laneDividerMarker, laneMarkings.laneDividerMarker) && Objects.equals(this.directions, laneMarkings.directions);
    }

    public int hashCode() {
        DividerMarker dividerMarker = this.centerDividerMarker;
        int iHashCode = (217 + (dividerMarker != null ? dividerMarker.hashCode() : 0)) * 31;
        DividerMarker dividerMarker2 = this.laneDividerMarker;
        int iHashCode2 = (iHashCode + (dividerMarker2 != null ? dividerMarker2.hashCode() : 0)) * 31;
        List<LaneDirection> list = this.directions;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }
}
