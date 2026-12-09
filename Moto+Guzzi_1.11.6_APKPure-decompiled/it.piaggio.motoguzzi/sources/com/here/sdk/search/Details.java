package com.here.sdk.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Details {
    public List<PlaceCategory> categories;
    public List<Contact> contacts;
    public List<WebEditorial> editorials;
    public EVChargingPool evChargingPool;
    public List<PlaceFoodType> foodTypes;
    public FuelStation fuelStation;
    public List<WebImage> images;
    public List<OpeningHours> openingHours;
    public POIPaymentDetails payment;
    public List<WebRating> ratings;
    public List<SupplierReference> references;
    public TruckAmenities truckAmenities;

    public native List<PlaceCategory> getPrimaryCategories();

    public Details(List<Contact> list, List<OpeningHours> list2, List<PlaceCategory> list3, List<WebImage> list4, List<WebEditorial> list5, List<WebRating> list6, List<SupplierReference> list7) {
        this.contacts = list;
        this.openingHours = list2;
        this.categories = list3;
        this.images = list4;
        this.editorials = list5;
        this.ratings = list6;
        this.references = list7;
        this.evChargingPool = null;
        this.truckAmenities = null;
        this.fuelStation = null;
        this.foodTypes = new ArrayList();
        this.payment = null;
    }

    public Details(List<Contact> list, List<OpeningHours> list2, List<PlaceCategory> list3, List<WebImage> list4, List<WebEditorial> list5, List<WebRating> list6, List<SupplierReference> list7, EVChargingPool eVChargingPool) {
        this.contacts = list;
        this.openingHours = list2;
        this.categories = list3;
        this.images = list4;
        this.editorials = list5;
        this.ratings = list6;
        this.references = list7;
        this.evChargingPool = eVChargingPool;
        this.truckAmenities = null;
        this.fuelStation = null;
        this.foodTypes = new ArrayList();
        this.payment = null;
    }

    public Details(List<Contact> list, List<OpeningHours> list2, List<PlaceCategory> list3, List<WebImage> list4, List<WebEditorial> list5, List<WebRating> list6, List<SupplierReference> list7, EVChargingPool eVChargingPool, TruckAmenities truckAmenities) {
        this.contacts = list;
        this.openingHours = list2;
        this.categories = list3;
        this.images = list4;
        this.editorials = list5;
        this.ratings = list6;
        this.references = list7;
        this.evChargingPool = eVChargingPool;
        this.truckAmenities = truckAmenities;
        this.fuelStation = null;
        this.foodTypes = new ArrayList();
        this.payment = null;
    }

    public Details(List<Contact> list, List<OpeningHours> list2, List<PlaceCategory> list3, List<WebImage> list4, List<WebEditorial> list5, List<WebRating> list6, List<SupplierReference> list7, EVChargingPool eVChargingPool, TruckAmenities truckAmenities, FuelStation fuelStation) {
        this.contacts = list;
        this.openingHours = list2;
        this.categories = list3;
        this.images = list4;
        this.editorials = list5;
        this.ratings = list6;
        this.references = list7;
        this.evChargingPool = eVChargingPool;
        this.truckAmenities = truckAmenities;
        this.fuelStation = fuelStation;
        this.foodTypes = new ArrayList();
        this.payment = null;
    }

    public Details(List<Contact> list, List<OpeningHours> list2, List<PlaceCategory> list3, List<WebImage> list4, List<WebEditorial> list5, List<WebRating> list6, List<SupplierReference> list7, EVChargingPool eVChargingPool, TruckAmenities truckAmenities, FuelStation fuelStation, List<PlaceFoodType> list8) {
        this.contacts = list;
        this.openingHours = list2;
        this.categories = list3;
        this.images = list4;
        this.editorials = list5;
        this.ratings = list6;
        this.references = list7;
        this.evChargingPool = eVChargingPool;
        this.truckAmenities = truckAmenities;
        this.fuelStation = fuelStation;
        this.foodTypes = list8;
        this.payment = null;
    }

    public Details(List<Contact> list, List<OpeningHours> list2, List<PlaceCategory> list3, List<WebImage> list4, List<WebEditorial> list5, List<WebRating> list6, List<SupplierReference> list7, EVChargingPool eVChargingPool, TruckAmenities truckAmenities, FuelStation fuelStation, List<PlaceFoodType> list8, POIPaymentDetails pOIPaymentDetails) {
        this.contacts = list;
        this.openingHours = list2;
        this.categories = list3;
        this.images = list4;
        this.editorials = list5;
        this.ratings = list6;
        this.references = list7;
        this.evChargingPool = eVChargingPool;
        this.truckAmenities = truckAmenities;
        this.fuelStation = fuelStation;
        this.foodTypes = list8;
        this.payment = pOIPaymentDetails;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Details)) {
            return false;
        }
        Details details = (Details) obj;
        return Objects.equals(this.contacts, details.contacts) && Objects.equals(this.openingHours, details.openingHours) && Objects.equals(this.categories, details.categories) && Objects.equals(this.images, details.images) && Objects.equals(this.editorials, details.editorials) && Objects.equals(this.ratings, details.ratings) && Objects.equals(this.references, details.references) && Objects.equals(this.evChargingPool, details.evChargingPool) && Objects.equals(this.truckAmenities, details.truckAmenities) && Objects.equals(this.fuelStation, details.fuelStation) && Objects.equals(this.foodTypes, details.foodTypes) && Objects.equals(this.payment, details.payment);
    }

    public int hashCode() {
        List<Contact> list = this.contacts;
        int iHashCode = (217 + (list != null ? list.hashCode() : 0)) * 31;
        List<OpeningHours> list2 = this.openingHours;
        int iHashCode2 = (iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<PlaceCategory> list3 = this.categories;
        int iHashCode3 = (iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<WebImage> list4 = this.images;
        int iHashCode4 = (iHashCode3 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<WebEditorial> list5 = this.editorials;
        int iHashCode5 = (iHashCode4 + (list5 != null ? list5.hashCode() : 0)) * 31;
        List<WebRating> list6 = this.ratings;
        int iHashCode6 = (iHashCode5 + (list6 != null ? list6.hashCode() : 0)) * 31;
        List<SupplierReference> list7 = this.references;
        int iHashCode7 = (iHashCode6 + (list7 != null ? list7.hashCode() : 0)) * 31;
        EVChargingPool eVChargingPool = this.evChargingPool;
        int iHashCode8 = (iHashCode7 + (eVChargingPool != null ? eVChargingPool.hashCode() : 0)) * 31;
        TruckAmenities truckAmenities = this.truckAmenities;
        int iHashCode9 = (iHashCode8 + (truckAmenities != null ? truckAmenities.hashCode() : 0)) * 31;
        FuelStation fuelStation = this.fuelStation;
        int iHashCode10 = (iHashCode9 + (fuelStation != null ? fuelStation.hashCode() : 0)) * 31;
        List<PlaceFoodType> list8 = this.foodTypes;
        int iHashCode11 = (iHashCode10 + (list8 != null ? list8.hashCode() : 0)) * 31;
        POIPaymentDetails pOIPaymentDetails = this.payment;
        return iHashCode11 + (pOIPaymentDetails != null ? pOIPaymentDetails.hashCode() : 0);
    }
}
