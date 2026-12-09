package com.here.sdk.routing;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class TbtManeuverAction {
    public String action;
    public String orientation;
    public Integer roundaboutExit;
    public String trafficDirection;
    public String turn;

    public TbtManeuverAction(String str, String str2, String str3, String str4, Integer num) {
        this.action = str;
        this.trafficDirection = str2;
        this.orientation = str3;
        this.turn = str4;
        this.roundaboutExit = num;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TbtManeuverAction)) {
            return false;
        }
        TbtManeuverAction tbtManeuverAction = (TbtManeuverAction) obj;
        return Objects.equals(this.action, tbtManeuverAction.action) && Objects.equals(this.trafficDirection, tbtManeuverAction.trafficDirection) && Objects.equals(this.orientation, tbtManeuverAction.orientation) && Objects.equals(this.turn, tbtManeuverAction.turn) && Objects.equals(this.roundaboutExit, tbtManeuverAction.roundaboutExit);
    }

    public int hashCode() {
        String str = this.action;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.trafficDirection;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.orientation;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.turn;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Integer num = this.roundaboutExit;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }
}
