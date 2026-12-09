package com.gigya.android.sdk.auth.models;

import com.google.gson.Gson;

/* JADX INFO: loaded from: classes3.dex */
public class WebAuthnInitRegisterResponseModel {
    public String options;
    public String token;

    public WebAuthnOptionsModel parseOptions() {
        return (WebAuthnOptionsModel) new Gson().fromJson(this.options, WebAuthnOptionsModel.class);
    }
}
