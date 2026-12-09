package com.gigya.android.sdk.session;

import com.facebook.AccessToken;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes3.dex */
public class SessionInfo {

    @SerializedName(alternate = {AccessToken.EXPIRES_IN_KEY}, value = SDKConstants.PARAM_EXPIRATION_TIME)
    private long expirationTime;
    private String sessionSecret;
    private String sessionToken;

    public SessionInfo(String str, String str2) {
        this(str, str2, 0L);
    }

    public SessionInfo(String str, String str2, long j) {
        this.sessionSecret = str;
        this.sessionToken = str2;
        this.expirationTime = j;
    }

    public boolean isValid() {
        return (this.sessionToken == null || this.sessionSecret == null) ? false : true;
    }

    public String getSessionToken() {
        return this.sessionToken;
    }

    public String getSessionSecret() {
        return this.sessionSecret;
    }

    public long getExpirationTime() {
        return this.expirationTime;
    }
}
