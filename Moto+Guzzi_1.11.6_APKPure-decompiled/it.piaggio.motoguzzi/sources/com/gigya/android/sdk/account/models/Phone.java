package com.gigya.android.sdk.account.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class Phone {

    @SerializedName("default")
    private String _default;
    private String number;
    private String type;

    public String get_default() {
        return this._default;
    }

    public void set_default(String str) {
        this._default = str;
    }

    public String getNumber() {
        return this.number;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }
}
