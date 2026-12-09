package com.here.sdk.navigation;

import com.here.sdk.core.GeoCoordinates;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Milestone {
    public GeoCoordinates mapMatchedCoordinates;
    public GeoCoordinates originalCoordinates;
    public int sectionIndex;
    public MilestoneType type;
    public Integer waypointIndex;

    public Milestone(int i, Integer num, GeoCoordinates geoCoordinates, GeoCoordinates geoCoordinates2, MilestoneType milestoneType) {
        this.sectionIndex = i;
        this.waypointIndex = num;
        this.originalCoordinates = geoCoordinates;
        this.mapMatchedCoordinates = geoCoordinates2;
        this.type = milestoneType;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Milestone)) {
            return false;
        }
        Milestone milestone = (Milestone) obj;
        return this.sectionIndex == milestone.sectionIndex && Objects.equals(this.waypointIndex, milestone.waypointIndex) && Objects.equals(this.originalCoordinates, milestone.originalCoordinates) && Objects.equals(this.mapMatchedCoordinates, milestone.mapMatchedCoordinates) && Objects.equals(this.type, milestone.type);
    }

    public int hashCode() {
        int i = (217 + this.sectionIndex) * 31;
        Integer num = this.waypointIndex;
        int iHashCode = (i + (num != null ? num.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates = this.originalCoordinates;
        int iHashCode2 = (iHashCode + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates2 = this.mapMatchedCoordinates;
        int iHashCode3 = (iHashCode2 + (geoCoordinates2 != null ? geoCoordinates2.hashCode() : 0)) * 31;
        MilestoneType milestoneType = this.type;
        return iHashCode3 + (milestoneType != null ? milestoneType.hashCode() : 0);
    }
}
