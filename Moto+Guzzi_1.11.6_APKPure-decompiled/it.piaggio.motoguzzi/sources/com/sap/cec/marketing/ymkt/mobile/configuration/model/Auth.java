package com.sap.cec.marketing.ymkt.mobile.configuration.model;

/* JADX INFO: loaded from: classes4.dex */
public class Auth {
    private String password;
    private String scheme;
    private String username;

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public String getScheme() {
        return this.scheme;
    }

    public void setScheme(String str) {
        this.scheme = str;
    }

    public String toString() {
        return "Username:" + getUsername() + ":Password:" + getPassword() + "scheme:" + getScheme();
    }
}
