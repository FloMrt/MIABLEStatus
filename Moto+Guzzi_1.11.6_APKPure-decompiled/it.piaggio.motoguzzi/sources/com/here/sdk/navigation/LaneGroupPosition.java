package com.here.sdk.navigation;

/* JADX INFO: loaded from: classes4.dex */
final class LaneGroupPosition {
    public boolean laneGroupGeometryFlipped;
    public int laneGroupIndex;
    public int laneGroupTileId;
    public int laneIndex;
    public int offsetInCentimeters;

    LaneGroupPosition(int i, int i2, int i3, int i4, boolean z) {
        this.laneGroupTileId = i;
        this.laneGroupIndex = i2;
        this.offsetInCentimeters = i3;
        this.laneIndex = i4;
        this.laneGroupGeometryFlipped = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LaneGroupPosition)) {
            return false;
        }
        LaneGroupPosition laneGroupPosition = (LaneGroupPosition) obj;
        return this.laneGroupTileId == laneGroupPosition.laneGroupTileId && this.laneGroupIndex == laneGroupPosition.laneGroupIndex && this.offsetInCentimeters == laneGroupPosition.offsetInCentimeters && this.laneIndex == laneGroupPosition.laneIndex && this.laneGroupGeometryFlipped == laneGroupPosition.laneGroupGeometryFlipped;
    }

    public int hashCode() {
        return ((((((((217 + this.laneGroupTileId) * 31) + this.laneGroupIndex) * 31) + this.offsetInCentimeters) * 31) + this.laneIndex) * 31) + (this.laneGroupGeometryFlipped ? 79 : 97);
    }
}
