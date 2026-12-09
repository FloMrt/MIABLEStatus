package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class WebRating {
    public double average;
    public int count;
    public WebSource source;

    public WebRating(int i, double d, WebSource webSource) {
        this.count = i;
        this.average = d;
        this.source = webSource;
    }

    public WebRating() {
        this.count = 0;
        this.average = 0.0d;
        this.source = new WebSource();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebRating)) {
            return false;
        }
        WebRating webRating = (WebRating) obj;
        return this.count == webRating.count && Double.compare(this.average, webRating.average) == 0 && Objects.equals(this.source, webRating.source);
    }

    public int hashCode() {
        int iDoubleToLongBits = (((217 + this.count) * 31) + ((int) (Double.doubleToLongBits(this.average) ^ (Double.doubleToLongBits(this.average) >>> 32)))) * 31;
        WebSource webSource = this.source;
        return iDoubleToLongBits + (webSource != null ? webSource.hashCode() : 0);
    }
}
