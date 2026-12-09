package com.sap.cec.marketing.ymkt.mobile.offers.model;

/* JADX INFO: loaded from: classes4.dex */
public class CouponModel {
    private String CouponCode;
    private String EANCodeImageUrl;
    private String QRCodeImageURL;
    private String ValidityEndDateTime;
    private String ValidityStartDateTime;

    public CouponModel() {
    }

    public CouponModel(String str, String str2, String str3, String str4, String str5) {
        this.CouponCode = str;
        this.EANCodeImageUrl = str2;
        this.QRCodeImageURL = str3;
        this.ValidityStartDateTime = str4;
        this.ValidityEndDateTime = str5;
    }

    public String toString() {
        return "{CouponCode='" + this.CouponCode + "', EANCodeImageUrl='" + this.EANCodeImageUrl + "', QRCodeImageURL='" + this.QRCodeImageURL + "', ValidityStartDateTime='" + this.ValidityStartDateTime + "', ValidityEndDateTime='" + this.ValidityEndDateTime + "'}";
    }

    public String getCouponCode() {
        return this.CouponCode;
    }

    public void setCouponCode(String str) {
        this.CouponCode = str;
    }

    public String getEANCodeImageUrl() {
        return this.EANCodeImageUrl;
    }

    public void setEANCodeImageUrl(String str) {
        this.EANCodeImageUrl = str;
    }

    public String getQRCodeImageURL() {
        return this.QRCodeImageURL;
    }

    public void setQRCodeImageURL(String str) {
        this.QRCodeImageURL = str;
    }

    public String getValidityStartDateTime() {
        return this.ValidityStartDateTime;
    }

    public void setValidityStartDateTime(String str) {
        this.ValidityStartDateTime = str;
    }

    public String getValidityEndDateTime() {
        return this.ValidityEndDateTime;
    }

    public void setValidityEndDateTime(String str) {
        this.ValidityEndDateTime = str;
    }
}
