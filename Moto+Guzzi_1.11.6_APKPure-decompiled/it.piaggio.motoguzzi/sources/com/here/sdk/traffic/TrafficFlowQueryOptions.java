package com.here.sdk.traffic;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficFlowQueryOptions {
    public Double minJamFactor = null;
    public Double maxJamFactor = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrafficFlowQueryOptions)) {
            return false;
        }
        TrafficFlowQueryOptions trafficFlowQueryOptions = (TrafficFlowQueryOptions) obj;
        return Objects.equals(this.minJamFactor, trafficFlowQueryOptions.minJamFactor) && Objects.equals(this.maxJamFactor, trafficFlowQueryOptions.maxJamFactor);
    }

    public int hashCode() {
        Double d = this.minJamFactor;
        int iHashCode = (217 + (d != null ? d.hashCode() : 0)) * 31;
        Double d2 = this.maxJamFactor;
        return iHashCode + (d2 != null ? d2.hashCode() : 0);
    }
}
