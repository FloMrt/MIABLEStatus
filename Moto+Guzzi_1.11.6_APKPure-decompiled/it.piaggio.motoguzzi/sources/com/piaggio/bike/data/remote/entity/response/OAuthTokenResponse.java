package com.piaggio.bike.data.remote.entity.response;

import com.facebook.AccessToken;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OAuthTokenResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/response/OAuthTokenResponse;", "", "tokenType", "", "expiresIn", "", SDKConstants.PARAM_ACCESS_TOKEN, "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getTokenType", "()Ljava/lang/String;", "getExpiresIn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAccessToken", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/piaggio/bike/data/remote/entity/response/OAuthTokenResponse;", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OAuthTokenResponse {

    @SerializedName("access_token")
    private final String accessToken;

    @SerializedName(AccessToken.EXPIRES_IN_KEY)
    private final Long expiresIn;

    @SerializedName("token_type")
    private final String tokenType;

    public static /* synthetic */ OAuthTokenResponse copy$default(OAuthTokenResponse oAuthTokenResponse, String str, Long l, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oAuthTokenResponse.tokenType;
        }
        if ((i & 2) != 0) {
            l = oAuthTokenResponse.expiresIn;
        }
        if ((i & 4) != 0) {
            str2 = oAuthTokenResponse.accessToken;
        }
        return oAuthTokenResponse.copy(str, l, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTokenType() {
        return this.tokenType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getExpiresIn() {
        return this.expiresIn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    public final OAuthTokenResponse copy(String tokenType, Long expiresIn, String accessToken) {
        return new OAuthTokenResponse(tokenType, expiresIn, accessToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OAuthTokenResponse)) {
            return false;
        }
        OAuthTokenResponse oAuthTokenResponse = (OAuthTokenResponse) other;
        return Intrinsics.areEqual(this.tokenType, oAuthTokenResponse.tokenType) && Intrinsics.areEqual(this.expiresIn, oAuthTokenResponse.expiresIn) && Intrinsics.areEqual(this.accessToken, oAuthTokenResponse.accessToken);
    }

    public int hashCode() {
        String str = this.tokenType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.expiresIn;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.accessToken;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "OAuthTokenResponse(tokenType=" + this.tokenType + ", expiresIn=" + this.expiresIn + ", accessToken=" + this.accessToken + Constants.CLOSER;
    }

    public OAuthTokenResponse(String str, Long l, String str2) {
        this.tokenType = str;
        this.expiresIn = l;
        this.accessToken = str2;
    }

    public final String getTokenType() {
        return this.tokenType;
    }

    public final Long getExpiresIn() {
        return this.expiresIn;
    }

    public final String getAccessToken() {
        return this.accessToken;
    }
}
