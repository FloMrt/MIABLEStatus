package com.here.sdk.mapdata;

import com.here.sdk.navigation.LaneAccess;
import com.here.sdk.navigation.LaneMarkings;
import com.here.sdk.navigation.LaneType;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class LaneAttribute {
    public LaneAccess access;
    public LaneMarkings markings;
    public int startOffsetInMeters;
    public List<TollStructure> tollStructures;
    public LaneType type = null;

    public LaneAttribute(int i, LaneMarkings laneMarkings, LaneAccess laneAccess, List<TollStructure> list) {
        this.startOffsetInMeters = i;
        this.markings = laneMarkings;
        this.access = laneAccess;
        this.tollStructures = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LaneAttribute)) {
            return false;
        }
        LaneAttribute laneAttribute = (LaneAttribute) obj;
        return this.startOffsetInMeters == laneAttribute.startOffsetInMeters && Objects.equals(this.markings, laneAttribute.markings) && Objects.equals(this.access, laneAttribute.access) && Objects.equals(this.tollStructures, laneAttribute.tollStructures) && Objects.equals(this.type, laneAttribute.type);
    }

    public int hashCode() {
        int i = (217 + this.startOffsetInMeters) * 31;
        LaneMarkings laneMarkings = this.markings;
        int iHashCode = (i + (laneMarkings != null ? laneMarkings.hashCode() : 0)) * 31;
        LaneAccess laneAccess = this.access;
        int iHashCode2 = (iHashCode + (laneAccess != null ? laneAccess.hashCode() : 0)) * 31;
        List<TollStructure> list = this.tollStructures;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        LaneType laneType = this.type;
        return iHashCode3 + (laneType != null ? laneType.hashCode() : 0);
    }
}
