package com.piaggio.bike.data.gpx.model;

import com.here.sdk.core.Location;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GpxParseResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/gpx/model/GpxParseResult;", "", "waypoints", "", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "locations", "Lcom/here/sdk/core/Location;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getWaypoints", "()Ljava/util/List;", "getLocations", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GpxParseResult {
    private final List<Location> locations;
    private final List<WayPoint> waypoints;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GpxParseResult copy$default(GpxParseResult gpxParseResult, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = gpxParseResult.waypoints;
        }
        if ((i & 2) != 0) {
            list2 = gpxParseResult.locations;
        }
        return gpxParseResult.copy(list, list2);
    }

    public final List<WayPoint> component1() {
        return this.waypoints;
    }

    public final List<Location> component2() {
        return this.locations;
    }

    public final GpxParseResult copy(List<? extends WayPoint> waypoints, List<Location> locations) {
        Intrinsics.checkNotNullParameter(waypoints, "waypoints");
        Intrinsics.checkNotNullParameter(locations, "locations");
        return new GpxParseResult(waypoints, locations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GpxParseResult)) {
            return false;
        }
        GpxParseResult gpxParseResult = (GpxParseResult) other;
        return Intrinsics.areEqual(this.waypoints, gpxParseResult.waypoints) && Intrinsics.areEqual(this.locations, gpxParseResult.locations);
    }

    public int hashCode() {
        return (this.waypoints.hashCode() * 31) + this.locations.hashCode();
    }

    public String toString() {
        return "GpxParseResult(waypoints=" + this.waypoints + ", locations=" + this.locations + Constants.CLOSER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GpxParseResult(List<? extends WayPoint> waypoints, List<Location> locations) {
        Intrinsics.checkNotNullParameter(waypoints, "waypoints");
        Intrinsics.checkNotNullParameter(locations, "locations");
        this.waypoints = waypoints;
        this.locations = locations;
    }

    public final List<WayPoint> getWaypoints() {
        return this.waypoints;
    }

    public final List<Location> getLocations() {
        return this.locations;
    }
}
