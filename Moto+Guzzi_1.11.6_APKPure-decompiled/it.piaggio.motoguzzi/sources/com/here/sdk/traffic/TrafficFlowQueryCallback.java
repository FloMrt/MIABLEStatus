package com.here.sdk.traffic;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface TrafficFlowQueryCallback {
    void onTrafficFlowFetched(TrafficQueryError trafficQueryError, List<TrafficFlow> list);
}
