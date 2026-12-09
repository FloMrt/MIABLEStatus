package com.here.sdk.navigation;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class EventText {
    public double distanceInMeters;
    public ManeuverNotificationDetails maneuverNotificationDetails = null;
    public SpatialNotificationDetails spatialNotificationDetails = null;
    public String text;
    public TextNotificationType type;

    public EventText(TextNotificationType textNotificationType, double d, String str) {
        this.type = textNotificationType;
        this.distanceInMeters = d;
        this.text = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventText)) {
            return false;
        }
        EventText eventText = (EventText) obj;
        return Objects.equals(this.type, eventText.type) && Double.compare(this.distanceInMeters, eventText.distanceInMeters) == 0 && Objects.equals(this.text, eventText.text) && Objects.equals(this.maneuverNotificationDetails, eventText.maneuverNotificationDetails) && Objects.equals(this.spatialNotificationDetails, eventText.spatialNotificationDetails);
    }

    public int hashCode() {
        TextNotificationType textNotificationType = this.type;
        int iHashCode = (((217 + (textNotificationType != null ? textNotificationType.hashCode() : 0)) * 31) + ((int) (Double.doubleToLongBits(this.distanceInMeters) ^ (Double.doubleToLongBits(this.distanceInMeters) >>> 32)))) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        ManeuverNotificationDetails maneuverNotificationDetails = this.maneuverNotificationDetails;
        int iHashCode3 = (iHashCode2 + (maneuverNotificationDetails != null ? maneuverNotificationDetails.hashCode() : 0)) * 31;
        SpatialNotificationDetails spatialNotificationDetails = this.spatialNotificationDetails;
        return iHashCode3 + (spatialNotificationDetails != null ? spatialNotificationDetails.hashCode() : 0);
    }
}
