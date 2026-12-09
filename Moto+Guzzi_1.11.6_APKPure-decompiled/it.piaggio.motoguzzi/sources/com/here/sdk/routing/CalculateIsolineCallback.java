package com.here.sdk.routing;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface CalculateIsolineCallback {
    void onIsolineCalculated(RoutingError routingError, List<Isoline> list);
}
