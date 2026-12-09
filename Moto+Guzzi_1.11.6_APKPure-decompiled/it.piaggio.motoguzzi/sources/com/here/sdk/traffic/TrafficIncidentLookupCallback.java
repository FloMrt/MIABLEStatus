package com.here.sdk.traffic;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface TrafficIncidentLookupCallback {
    void onTrafficIncidentFetched(TrafficQueryError trafficQueryError, TrafficIncident trafficIncident);
}
