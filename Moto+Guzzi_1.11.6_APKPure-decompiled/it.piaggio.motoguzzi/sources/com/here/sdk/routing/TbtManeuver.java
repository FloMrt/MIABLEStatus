package com.here.sdk.routing;

/* JADX INFO: loaded from: classes4.dex */
final class TbtManeuver {
    public int distanceToNextManeuverInMeters;

    TbtManeuver(int i) {
        this.distanceToNextManeuverInMeters = i;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof TbtManeuver) && this.distanceToNextManeuverInMeters == ((TbtManeuver) obj).distanceToNextManeuverInMeters;
    }

    public int hashCode() {
        return 217 + this.distanceToNextManeuverInMeters;
    }
}
