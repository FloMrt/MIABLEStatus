package com.sap.cec.marketing.ymkt.mobile.configuration.model;

/* JADX INFO: loaded from: classes4.dex */
public class Tracker {
    private Boolean enabled;
    private String scheme;
    private String url;

    public Tracker() {
    }

    public Tracker(Boolean bool, String str, String str2) {
        this.enabled = bool;
        this.scheme = str;
        this.url = str2;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public String getScheme() {
        return this.scheme;
    }

    public void setScheme(String str) {
        this.scheme = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "Tracker{enabled=" + this.enabled + ", scheme='" + this.scheme + "', url='" + this.url + "'}";
    }
}
