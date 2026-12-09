package com.here.sdk.venue.routing;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class IndoorLevelChangeAction {
    public IndoorFeatures connector;
    public int deltaZ;

    public IndoorLevelChangeAction(IndoorFeatures indoorFeatures, int i) {
        this.connector = indoorFeatures;
        this.deltaZ = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IndoorLevelChangeAction)) {
            return false;
        }
        IndoorLevelChangeAction indoorLevelChangeAction = (IndoorLevelChangeAction) obj;
        return Objects.equals(this.connector, indoorLevelChangeAction.connector) && this.deltaZ == indoorLevelChangeAction.deltaZ;
    }

    public int hashCode() {
        IndoorFeatures indoorFeatures = this.connector;
        return ((217 + (indoorFeatures != null ? indoorFeatures.hashCode() : 0)) * 31) + this.deltaZ;
    }
}
