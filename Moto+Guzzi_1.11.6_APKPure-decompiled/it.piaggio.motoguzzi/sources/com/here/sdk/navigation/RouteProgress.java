package com.here.sdk.navigation;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RouteProgress {
    public List<ManeuverProgress> maneuverProgress;
    public int sectionIndex;
    public List<SectionProgress> sectionProgress;
    public int spanIndex;

    public RouteProgress(int i, int i2, List<SectionProgress> list, List<ManeuverProgress> list2) {
        this.sectionIndex = i;
        this.spanIndex = i2;
        this.sectionProgress = list;
        this.maneuverProgress = list2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RouteProgress)) {
            return false;
        }
        RouteProgress routeProgress = (RouteProgress) obj;
        return this.sectionIndex == routeProgress.sectionIndex && this.spanIndex == routeProgress.spanIndex && Objects.equals(this.sectionProgress, routeProgress.sectionProgress) && Objects.equals(this.maneuverProgress, routeProgress.maneuverProgress);
    }

    public int hashCode() {
        int i = (((217 + this.sectionIndex) * 31) + this.spanIndex) * 31;
        List<SectionProgress> list = this.sectionProgress;
        int iHashCode = (i + (list != null ? list.hashCode() : 0)) * 31;
        List<ManeuverProgress> list2 = this.maneuverProgress;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }
}
