package com.here.sdk.venue.routing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class IndoorAvoidanceOptions {
    public List<IndoorFeatures> indoorFeatures = new ArrayList();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IndoorAvoidanceOptions) {
            return Objects.equals(this.indoorFeatures, ((IndoorAvoidanceOptions) obj).indoorFeatures);
        }
        return false;
    }

    public int hashCode() {
        List<IndoorFeatures> list = this.indoorFeatures;
        return 217 + (list != null ? list.hashCode() : 0);
    }
}
