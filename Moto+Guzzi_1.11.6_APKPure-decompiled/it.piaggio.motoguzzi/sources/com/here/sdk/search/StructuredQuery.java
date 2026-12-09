package com.here.sdk.search;

import com.here.sdk.core.GeoCoordinates;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class StructuredQuery {
    public GeoCoordinates areaCenter;
    public String query;
    public AddressElements addressElements = new AddressElements();
    public ResultType resultType = null;

    public enum ResultType {
        COUNTRY(0),
        CITY(1),
        POSTAL_CODE(2),
        DISTRICT(3),
        STREET(4);

        public final int value;

        ResultType(int i) {
            this.value = i;
        }
    }

    public static final class AddressElements {
        public String country = null;
        public String city = null;
        public String postalCode = null;
        public String district = null;

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AddressElements)) {
                return false;
            }
            AddressElements addressElements = (AddressElements) obj;
            return Objects.equals(this.country, addressElements.country) && Objects.equals(this.city, addressElements.city) && Objects.equals(this.postalCode, addressElements.postalCode) && Objects.equals(this.district, addressElements.district);
        }

        public int hashCode() {
            String str = this.country;
            int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.city;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.postalCode;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.district;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    public StructuredQuery(String str, GeoCoordinates geoCoordinates) {
        this.query = str;
        this.areaCenter = geoCoordinates;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StructuredQuery)) {
            return false;
        }
        StructuredQuery structuredQuery = (StructuredQuery) obj;
        return Objects.equals(this.query, structuredQuery.query) && Objects.equals(this.areaCenter, structuredQuery.areaCenter) && Objects.equals(this.addressElements, structuredQuery.addressElements) && Objects.equals(this.resultType, structuredQuery.resultType);
    }

    public int hashCode() {
        String str = this.query;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates = this.areaCenter;
        int iHashCode2 = (iHashCode + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        AddressElements addressElements = this.addressElements;
        int iHashCode3 = (iHashCode2 + (addressElements != null ? addressElements.hashCode() : 0)) * 31;
        ResultType resultType = this.resultType;
        return iHashCode3 + (resultType != null ? resultType.hashCode() : 0);
    }
}
