package com.here.sdk.routing;

import com.here.time.Duration;

/* JADX INFO: loaded from: classes4.dex */
public final class FarePrice {
    public FarePriceType type = FarePriceType.VALUE;
    public boolean estimated = false;
    public String currency = "EUR";
    public double minimum = 0.0d;
    public double maximum = 0.0d;
    public Duration validityPeriod = null;
}
