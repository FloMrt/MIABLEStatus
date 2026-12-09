package com.here.sdk.navigation;

import com.here.sdk.core.Color;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficOnRouteColors {
    public Color blocking;
    public Color slow;
    public Color stationary;

    public TrafficOnRouteColors(Color color, Color color2, Color color3) {
        this.slow = color;
        this.stationary = color2;
        this.blocking = color3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrafficOnRouteColors)) {
            return false;
        }
        TrafficOnRouteColors trafficOnRouteColors = (TrafficOnRouteColors) obj;
        return Objects.equals(this.slow, trafficOnRouteColors.slow) && Objects.equals(this.stationary, trafficOnRouteColors.stationary) && Objects.equals(this.blocking, trafficOnRouteColors.blocking);
    }

    public int hashCode() {
        Color color = this.slow;
        int iHashCode = (217 + (color != null ? color.hashCode() : 0)) * 31;
        Color color2 = this.stationary;
        int iHashCode2 = (iHashCode + (color2 != null ? color2.hashCode() : 0)) * 31;
        Color color3 = this.blocking;
        return iHashCode2 + (color3 != null ? color3.hashCode() : 0);
    }
}
