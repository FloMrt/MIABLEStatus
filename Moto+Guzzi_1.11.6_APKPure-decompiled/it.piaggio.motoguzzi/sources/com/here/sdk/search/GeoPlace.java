package com.here.sdk.search;

import com.here.sdk.core.ExternalID;
import com.here.sdk.core.GeoCoordinates;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GeoPlace {
    public String title = "";
    public List<ExternalID> externalIDs = new ArrayList();
    public PlaceType type = PlaceType.UNKNOWN;
    public List<PlaceCategory> categories = new ArrayList();
    public Address address = new Address();
    public LocationDetails location = null;
    public BusinessDetails business = new BusinessDetails();
    public WebDetails web = new WebDetails();
    String id = "";
    boolean myPlace = false;

    public static native GeoPlace makeMyPlace(String str, GeoCoordinates geoCoordinates);

    public native String getID();

    public native boolean isMyPlace();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoPlace)) {
            return false;
        }
        GeoPlace geoPlace = (GeoPlace) obj;
        return Objects.equals(this.title, geoPlace.title) && Objects.equals(this.externalIDs, geoPlace.externalIDs) && Objects.equals(this.type, geoPlace.type) && Objects.equals(this.categories, geoPlace.categories) && Objects.equals(this.address, geoPlace.address) && Objects.equals(this.location, geoPlace.location) && Objects.equals(this.business, geoPlace.business) && Objects.equals(this.web, geoPlace.web) && Objects.equals(this.id, geoPlace.id) && this.myPlace == geoPlace.myPlace;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        List<ExternalID> list = this.externalIDs;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        PlaceType placeType = this.type;
        int iHashCode3 = (iHashCode2 + (placeType != null ? placeType.hashCode() : 0)) * 31;
        List<PlaceCategory> list2 = this.categories;
        int iHashCode4 = (iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
        Address address = this.address;
        int iHashCode5 = (iHashCode4 + (address != null ? address.hashCode() : 0)) * 31;
        LocationDetails locationDetails = this.location;
        int iHashCode6 = (iHashCode5 + (locationDetails != null ? locationDetails.hashCode() : 0)) * 31;
        BusinessDetails businessDetails = this.business;
        int iHashCode7 = (iHashCode6 + (businessDetails != null ? businessDetails.hashCode() : 0)) * 31;
        WebDetails webDetails = this.web;
        int iHashCode8 = (iHashCode7 + (webDetails != null ? webDetails.hashCode() : 0)) * 31;
        String str2 = this.id;
        return ((iHashCode8 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.myPlace ? 79 : 97);
    }
}
