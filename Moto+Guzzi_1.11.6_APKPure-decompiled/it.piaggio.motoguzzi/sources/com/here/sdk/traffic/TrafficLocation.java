package com.here.sdk.traffic;

import com.here.sdk.core.GeoPolyline;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficLocation {
    public List<GeoPolyline> additionalPolylines;
    public String description = "";
    public int lengthInMeters;
    public GeoPolyline polyline;

    public TrafficLocation(GeoPolyline geoPolyline, List<GeoPolyline> list, int i) {
        this.polyline = geoPolyline;
        this.additionalPolylines = list;
        this.lengthInMeters = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrafficLocation)) {
            return false;
        }
        TrafficLocation trafficLocation = (TrafficLocation) obj;
        return Objects.equals(this.description, trafficLocation.description) && Objects.equals(this.polyline, trafficLocation.polyline) && Objects.equals(this.additionalPolylines, trafficLocation.additionalPolylines) && this.lengthInMeters == trafficLocation.lengthInMeters;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        GeoPolyline geoPolyline = this.polyline;
        int iHashCode2 = (iHashCode + (geoPolyline != null ? geoPolyline.hashCode() : 0)) * 31;
        List<GeoPolyline> list = this.additionalPolylines;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.lengthInMeters;
    }
}
