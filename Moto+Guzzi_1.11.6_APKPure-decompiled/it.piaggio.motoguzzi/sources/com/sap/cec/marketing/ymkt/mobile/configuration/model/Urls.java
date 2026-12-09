package com.sap.cec.marketing.ymkt.mobile.configuration.model;

import com.facebook.internal.security.CertificateUtil;

/* JADX INFO: loaded from: classes4.dex */
public class Urls {
    private String contact;
    private String coupon;
    private String interaction;
    private String offer;
    private String recommendations;
    private String token;
    private String wallet;

    public String getOffer() {
        return this.offer;
    }

    public void setOffer(String str) {
        this.offer = str;
    }

    public String getRecommendations() {
        return this.recommendations;
    }

    public void setRecommendations(String str) {
        this.recommendations = str;
    }

    public String getContact() {
        return this.contact;
    }

    public void setContact(String str) {
        this.contact = str;
    }

    public String getInteraction() {
        return this.interaction;
    }

    public void setInteraction(String str) {
        this.interaction = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getWallet() {
        return this.wallet;
    }

    public void setWallet(String str) {
        this.wallet = str;
    }

    public String getCoupon() {
        return this.coupon;
    }

    public void setCoupon(String str) {
        this.coupon = str;
    }

    public String toString() {
        return "Token:" + getToken() + "Contact :" + getContact() + "Interaction :" + getInteraction() + "Wallet:" + getWallet() + "Coupon:" + getCoupon() + "OfferDiscoveryContent" + getOffer() + CertificateUtil.DELIMITER + getRecommendations() + CertificateUtil.DELIMITER + getContact() + CertificateUtil.DELIMITER + getToken();
    }
}
