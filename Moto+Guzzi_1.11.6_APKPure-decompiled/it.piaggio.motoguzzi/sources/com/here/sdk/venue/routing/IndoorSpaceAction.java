package com.here.sdk.venue.routing;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class IndoorSpaceAction {
    public String displayName;
    public String spaceId;

    public IndoorSpaceAction(String str, String str2) {
        this.displayName = str;
        this.spaceId = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IndoorSpaceAction)) {
            return false;
        }
        IndoorSpaceAction indoorSpaceAction = (IndoorSpaceAction) obj;
        return Objects.equals(this.displayName, indoorSpaceAction.displayName) && Objects.equals(this.spaceId, indoorSpaceAction.spaceId);
    }

    public int hashCode() {
        String str = this.displayName;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.spaceId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
