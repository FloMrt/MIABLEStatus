package com.gigya.android.sdk.network;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GigyaResponseModel {
    protected String callId;
    protected int errorCode;
    protected int statusCode;

    public int getStatusCode() {
        return this.statusCode;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getCallId() {
        return this.callId;
    }
}
