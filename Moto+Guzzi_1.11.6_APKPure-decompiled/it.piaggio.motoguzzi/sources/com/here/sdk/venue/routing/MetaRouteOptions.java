package com.here.sdk.venue.routing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class MetaRouteOptions {
    public String transportMode = "pedestrian";
    public String routingMode = "short";
    public double speed = 1.0d;
    public List<String> avoidFeatures = new ArrayList();

    MetaRouteOptions() {
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MetaRouteOptions)) {
            return false;
        }
        MetaRouteOptions metaRouteOptions = (MetaRouteOptions) obj;
        return Objects.equals(this.transportMode, metaRouteOptions.transportMode) && Objects.equals(this.routingMode, metaRouteOptions.routingMode) && Double.compare(this.speed, metaRouteOptions.speed) == 0 && Objects.equals(this.avoidFeatures, metaRouteOptions.avoidFeatures);
    }

    public int hashCode() {
        String str = this.transportMode;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.routingMode;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.speed) ^ (Double.doubleToLongBits(this.speed) >>> 32)))) * 31;
        List<String> list = this.avoidFeatures;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }
}
