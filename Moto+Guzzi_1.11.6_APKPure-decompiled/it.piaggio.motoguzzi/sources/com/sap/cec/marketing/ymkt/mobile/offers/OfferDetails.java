package com.sap.cec.marketing.ymkt.mobile.offers;

/* JADX INFO: loaded from: classes4.dex */
public class OfferDetails {
    private String client;
    private String coupon;
    private String createdAt;
    private String offerId;
    private String offerImage;
    private String offerName;
    private String offerTargetURL;
    private String offerTrackingURL;
    private String system;
    private String user;

    public OfferDetails() {
    }

    public boolean equals(Object obj) {
        OfferDetails offerDetails;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        return obj != null && obj.getClass() == getClass() && (str = this.offerId) == (str2 = (offerDetails = (OfferDetails) obj).offerId) && this.user == offerDetails.user && this.system == offerDetails.system && this.client == offerDetails.client && str.equals(str2) && this.user.equals(offerDetails.user) && this.client.equals(offerDetails.client) && this.system.equals(offerDetails.system);
    }

    public int hashCode() {
        String str = this.offerId;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.user;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.system;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.client;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public OfferDetails(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.offerId = str;
        this.offerName = str2;
        this.coupon = str3;
        this.offerImage = str4;
        this.offerTrackingURL = str5;
        this.offerTargetURL = str6;
        this.user = str7;
        this.client = str8;
        this.system = str9;
    }

    public OfferDetails(String str, String str2, String str3, String str4, String str5) {
        this.offerId = str;
        this.offerName = str2;
        this.offerImage = str3;
        this.offerTrackingURL = str4;
        this.offerTargetURL = str5;
    }

    public String getUser() {
        return this.user;
    }

    public void setUser(String str) {
        this.user = str;
    }

    public String getSystem() {
        return this.system;
    }

    public void setSystem(String str) {
        this.system = str;
    }

    public String getClient() {
        return this.client;
    }

    public void setClient(String str) {
        this.client = str;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public String getOfferId() {
        return this.offerId;
    }

    public void setOfferId(String str) {
        this.offerId = str;
    }

    public String getOfferName() {
        return this.offerName;
    }

    public void setOfferName(String str) {
        this.offerName = str;
    }

    public String getOfferImage() {
        return this.offerImage;
    }

    public void setOfferImage(String str) {
        this.offerImage = str;
    }

    public String getOfferTrackingURL() {
        return this.offerTrackingURL;
    }

    public void setOfferTrackingURL(String str) {
        this.offerTrackingURL = str;
    }

    public String getCoupon() {
        return this.coupon;
    }

    public void setCoupon(String str) {
        this.coupon = str;
    }

    public String getOfferTargetURL() {
        return this.offerTargetURL;
    }

    public void setOfferTargetURL(String str) {
        this.offerTargetURL = str;
    }

    public String toString() {
        return "OfferId :" + getOfferId() + "OfferName :" + getOfferName() + "OfferImage :" + getOfferImage() + "OfferTrackingURL :" + getOfferTrackingURL() + "OfferTargetURL :" + getOfferTargetURL() + "CreatedAt :" + getCreatedAt();
    }
}
