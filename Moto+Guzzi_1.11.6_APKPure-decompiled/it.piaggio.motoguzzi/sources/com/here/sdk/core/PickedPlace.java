package com.here.sdk.core;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class PickedPlace {
    public GeoCoordinates coordinates;
    public String name;
    public String placeCategoryId;
    public String offlineSearchId = "";
    String herePlaceId = "";

    public PickedPlace(String str, GeoCoordinates geoCoordinates, String str2) {
        this.name = str;
        this.coordinates = geoCoordinates;
        this.placeCategoryId = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PickedPlace)) {
            return false;
        }
        PickedPlace pickedPlace = (PickedPlace) obj;
        return Objects.equals(this.name, pickedPlace.name) && Objects.equals(this.coordinates, pickedPlace.coordinates) && Objects.equals(this.placeCategoryId, pickedPlace.placeCategoryId) && Objects.equals(this.offlineSearchId, pickedPlace.offlineSearchId) && Objects.equals(this.herePlaceId, pickedPlace.herePlaceId);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates = this.coordinates;
        int iHashCode2 = (iHashCode + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        String str2 = this.placeCategoryId;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.offlineSearchId;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.herePlaceId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
