package com.gigya.android.sdk.account.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class OidcData {
    private Address address;

    @SerializedName("email_verified")
    private String emailVerified;
    private String locale;
    private String middle_name;
    private String name;

    @SerializedName("phone_number_verified")
    private String phoneNumberVerified;
    private String phone_number;
    private String updated_at;
    private String website;
    private String zoneinfo;

    public Address getAddresses() {
        return this.address;
    }

    public void setAddresses(Address address) {
        this.address = address;
    }

    public String getEmailVerified() {
        return this.emailVerified;
    }

    public void setEmailVerified(String str) {
        this.emailVerified = str;
    }

    public String getLocale() {
        return this.locale;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public String getMiddle_name() {
        return this.middle_name;
    }

    public void setMiddle_name(String str) {
        this.middle_name = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPhone_number() {
        return this.phone_number;
    }

    public void setPhone_number(String str) {
        this.phone_number = str;
    }

    public String getPhoneNumberVerified() {
        return this.phoneNumberVerified;
    }

    public void setPhoneNumberVerified(String str) {
        this.phoneNumberVerified = str;
    }

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
    }

    public String getWebsite() {
        return this.website;
    }

    public void setWebsite(String str) {
        this.website = str;
    }

    public String getZoneinfo() {
        return this.zoneinfo;
    }

    public void setZoneinfo(String str) {
        this.zoneinfo = str;
    }
}
