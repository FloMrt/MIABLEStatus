package com.piaggio.bike.data.remote.entity.request;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogoutSosUserProfileRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/LogoutSosUserProfileRequest;", "", "playerId", "", "<init>", "(Ljava/lang/String;)V", "getPlayerId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LogoutSosUserProfileRequest {

    @SerializedName("playerId")
    private final String playerId;

    public static /* synthetic */ LogoutSosUserProfileRequest copy$default(LogoutSosUserProfileRequest logoutSosUserProfileRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = logoutSosUserProfileRequest.playerId;
        }
        return logoutSosUserProfileRequest.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlayerId() {
        return this.playerId;
    }

    public final LogoutSosUserProfileRequest copy(String playerId) {
        return new LogoutSosUserProfileRequest(playerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LogoutSosUserProfileRequest) && Intrinsics.areEqual(this.playerId, ((LogoutSosUserProfileRequest) other).playerId);
    }

    public int hashCode() {
        String str = this.playerId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "LogoutSosUserProfileRequest(playerId=" + this.playerId + Constants.CLOSER;
    }

    public LogoutSosUserProfileRequest(String str) {
        this.playerId = str;
    }

    public final String getPlayerId() {
        return this.playerId;
    }
}
