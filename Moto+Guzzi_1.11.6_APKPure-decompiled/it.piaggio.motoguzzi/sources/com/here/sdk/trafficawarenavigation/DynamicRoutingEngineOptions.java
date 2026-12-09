package com.here.sdk.trafficawarenavigation;

import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class DynamicRoutingEngineOptions {
    public Double minTimeDifferencePercentage = null;
    public Duration minTimeDifference = null;
    public Duration pollInterval = Duration.ofMinutes(15);

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicRoutingEngineOptions)) {
            return false;
        }
        DynamicRoutingEngineOptions dynamicRoutingEngineOptions = (DynamicRoutingEngineOptions) obj;
        return Objects.equals(this.minTimeDifferencePercentage, dynamicRoutingEngineOptions.minTimeDifferencePercentage) && Objects.equals(this.minTimeDifference, dynamicRoutingEngineOptions.minTimeDifference) && Objects.equals(this.pollInterval, dynamicRoutingEngineOptions.pollInterval);
    }

    public int hashCode() {
        Double d = this.minTimeDifferencePercentage;
        int iHashCode = (217 + (d != null ? d.hashCode() : 0)) * 31;
        Duration duration = this.minTimeDifference;
        int iHashCode2 = (iHashCode + (duration != null ? duration.hashCode() : 0)) * 31;
        Duration duration2 = this.pollInterval;
        return iHashCode2 + (duration2 != null ? duration2.hashCode() : 0);
    }
}
