package com.gigya.android.sdk.auth.models;

import com.google.gson.Gson;

/* JADX INFO: loaded from: classes3.dex */
public class WebAuthnGetOptionsResponseModel {
    public String options;
    public String token;

    public WebAuthnGetOptionsModel parseOptions() {
        return (WebAuthnGetOptionsModel) new Gson().fromJson(this.options, WebAuthnGetOptionsModel.class);
    }
}
