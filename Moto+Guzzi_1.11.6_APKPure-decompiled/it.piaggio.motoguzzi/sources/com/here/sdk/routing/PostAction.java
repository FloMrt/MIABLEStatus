package com.here.sdk.routing;

import com.here.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class PostAction {
    public PostActionType action = PostActionType.CHARGING_SETUP;
    public Duration duration = Duration.ofSeconds(0);
    public ChargingActionDetails chargingDetails = null;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PostAction)) {
            return false;
        }
        PostAction postAction = (PostAction) obj;
        return Objects.equals(this.action, postAction.action) && Objects.equals(this.duration, postAction.duration) && Objects.equals(this.chargingDetails, postAction.chargingDetails);
    }

    public int hashCode() {
        PostActionType postActionType = this.action;
        int iHashCode = (217 + (postActionType != null ? postActionType.hashCode() : 0)) * 31;
        Duration duration = this.duration;
        int iHashCode2 = (iHashCode + (duration != null ? duration.hashCode() : 0)) * 31;
        ChargingActionDetails chargingActionDetails = this.chargingDetails;
        return iHashCode2 + (chargingActionDetails != null ? chargingActionDetails.hashCode() : 0);
    }
}
