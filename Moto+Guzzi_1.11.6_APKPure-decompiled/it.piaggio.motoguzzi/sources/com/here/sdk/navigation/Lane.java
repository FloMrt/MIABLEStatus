package com.here.sdk.navigation;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Lane {
    public LaneAccess access;
    public List<LaneDirection> directions;
    public List<LaneDirection> directionsOnRoute;
    public LaneMarkings laneMarkings;
    public LaneRecommendationState recommendationState;
    public LaneType type;

    public Lane(LaneType laneType, LaneRecommendationState laneRecommendationState, LaneAccess laneAccess, LaneMarkings laneMarkings, List<LaneDirection> list, List<LaneDirection> list2) {
        this.type = laneType;
        this.recommendationState = laneRecommendationState;
        this.access = laneAccess;
        this.laneMarkings = laneMarkings;
        this.directions = list;
        this.directionsOnRoute = list2;
    }

    public Lane(LaneType laneType, LaneAccess laneAccess, LaneMarkings laneMarkings, List<LaneDirection> list, List<LaneDirection> list2) {
        this.type = laneType;
        this.access = laneAccess;
        this.laneMarkings = laneMarkings;
        this.directions = list;
        this.directionsOnRoute = list2;
        this.recommendationState = LaneRecommendationState.NOT_RECOMMENDED;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Lane)) {
            return false;
        }
        Lane lane = (Lane) obj;
        return Objects.equals(this.type, lane.type) && Objects.equals(this.recommendationState, lane.recommendationState) && Objects.equals(this.access, lane.access) && Objects.equals(this.laneMarkings, lane.laneMarkings) && Objects.equals(this.directions, lane.directions) && Objects.equals(this.directionsOnRoute, lane.directionsOnRoute);
    }

    public int hashCode() {
        LaneType laneType = this.type;
        int iHashCode = (217 + (laneType != null ? laneType.hashCode() : 0)) * 31;
        LaneRecommendationState laneRecommendationState = this.recommendationState;
        int iHashCode2 = (iHashCode + (laneRecommendationState != null ? laneRecommendationState.hashCode() : 0)) * 31;
        LaneAccess laneAccess = this.access;
        int iHashCode3 = (iHashCode2 + (laneAccess != null ? laneAccess.hashCode() : 0)) * 31;
        LaneMarkings laneMarkings = this.laneMarkings;
        int iHashCode4 = (iHashCode3 + (laneMarkings != null ? laneMarkings.hashCode() : 0)) * 31;
        List<LaneDirection> list = this.directions;
        int iHashCode5 = (iHashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        List<LaneDirection> list2 = this.directionsOnRoute;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }
}
