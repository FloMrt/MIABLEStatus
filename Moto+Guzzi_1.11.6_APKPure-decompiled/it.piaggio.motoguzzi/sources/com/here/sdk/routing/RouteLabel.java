package com.here.sdk.routing;

import com.here.sdk.core.LocalizedText;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RouteLabel {
    public LocalizedText name;
    public RouteLabelType type = RouteLabelType.ROUTE_NUMBER;

    public RouteLabel(LocalizedText localizedText) {
        this.name = localizedText;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RouteLabel)) {
            return false;
        }
        RouteLabel routeLabel = (RouteLabel) obj;
        return Objects.equals(this.name, routeLabel.name) && Objects.equals(this.type, routeLabel.type);
    }

    public int hashCode() {
        LocalizedText localizedText = this.name;
        int iHashCode = (217 + (localizedText != null ? localizedText.hashCode() : 0)) * 31;
        RouteLabelType routeLabelType = this.type;
        return iHashCode + (routeLabelType != null ? routeLabelType.hashCode() : 0);
    }
}
