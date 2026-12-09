package com.here.sdk.traffic;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface TrafficIncidentsQueryCallback {
    void onTrafficIncidentsFetched(TrafficQueryError trafficQueryError, List<TrafficIncident> list);
}
