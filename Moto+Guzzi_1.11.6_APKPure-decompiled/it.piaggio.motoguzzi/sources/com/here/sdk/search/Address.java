package com.here.sdk.search;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class Address {
    public String city = "";
    public String countryCode = "";
    public String country = "";
    public String district = "";
    public String subdistrict = "";
    public String houseNumOrName = "";
    public String postalCode = "";
    public String state = "";
    public String county = "";
    public String street = "";
    public String block = "";
    public String subBlock = "";
    public String addressText = "";
    public AddressType type = null;
    public String stateCode = "";

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Address)) {
            return false;
        }
        Address address = (Address) obj;
        return Objects.equals(this.city, address.city) && Objects.equals(this.countryCode, address.countryCode) && Objects.equals(this.country, address.country) && Objects.equals(this.district, address.district) && Objects.equals(this.subdistrict, address.subdistrict) && Objects.equals(this.houseNumOrName, address.houseNumOrName) && Objects.equals(this.postalCode, address.postalCode) && Objects.equals(this.state, address.state) && Objects.equals(this.county, address.county) && Objects.equals(this.street, address.street) && Objects.equals(this.block, address.block) && Objects.equals(this.subBlock, address.subBlock) && Objects.equals(this.addressText, address.addressText) && Objects.equals(this.type, address.type) && Objects.equals(this.stateCode, address.stateCode);
    }

    public int hashCode() {
        String str = this.city;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.countryCode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.country;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.district;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.subdistrict;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.houseNumOrName;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.postalCode;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.state;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.county;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.street;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.block;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.subBlock;
        int iHashCode12 = (iHashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.addressText;
        int iHashCode13 = (iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        AddressType addressType = this.type;
        int iHashCode14 = (iHashCode13 + (addressType != null ? addressType.hashCode() : 0)) * 31;
        String str14 = this.stateCode;
        return iHashCode14 + (str14 != null ? str14.hashCode() : 0);
    }
}
