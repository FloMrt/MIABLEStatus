package com.here.sdk.search;

import com.here.sdk.core.CountryCode;
import com.here.sdk.core.GeoCoordinates;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class AddressQuery {
    public final GeoCoordinates areaCenter;
    public final List<CountryCode> countries;
    public final String query;

    private static native AddressQuery make(String str);

    private static native AddressQuery make(String str, GeoCoordinates geoCoordinates);

    private static native AddressQuery make(String str, GeoCoordinates geoCoordinates, List<CountryCode> list);

    public AddressQuery(String str, GeoCoordinates geoCoordinates) {
        AddressQuery addressQueryMake = make(str, geoCoordinates);
        this.query = addressQueryMake.query;
        this.areaCenter = addressQueryMake.areaCenter;
        this.countries = addressQueryMake.countries;
    }

    public AddressQuery(String str, GeoCoordinates geoCoordinates, List<CountryCode> list) {
        AddressQuery addressQueryMake = make(str, geoCoordinates, list);
        this.query = addressQueryMake.query;
        this.areaCenter = addressQueryMake.areaCenter;
        this.countries = addressQueryMake.countries;
    }

    public AddressQuery(String str) {
        AddressQuery addressQueryMake = make(str);
        this.query = addressQueryMake.query;
        this.areaCenter = addressQueryMake.areaCenter;
        this.countries = addressQueryMake.countries;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddressQuery)) {
            return false;
        }
        AddressQuery addressQuery = (AddressQuery) obj;
        return Objects.equals(this.query, addressQuery.query) && Objects.equals(this.areaCenter, addressQuery.areaCenter) && Objects.equals(this.countries, addressQuery.countries);
    }

    public int hashCode() {
        String str = this.query;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        GeoCoordinates geoCoordinates = this.areaCenter;
        int iHashCode2 = (iHashCode + (geoCoordinates != null ? geoCoordinates.hashCode() : 0)) * 31;
        List<CountryCode> list = this.countries;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }
}
