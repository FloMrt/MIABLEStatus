package com.here.sdk.routing;

import com.here.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public final class TransitStop {
    public TransitDeparture departure;
    public Duration duration = null;

    public TransitStop(TransitDeparture transitDeparture) {
        this.departure = transitDeparture;
    }
}
