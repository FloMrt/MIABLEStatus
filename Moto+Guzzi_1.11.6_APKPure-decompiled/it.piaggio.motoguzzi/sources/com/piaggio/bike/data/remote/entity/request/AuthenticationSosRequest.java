package com.piaggio.bike.data.remote.entity.request;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationSosRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/AuthenticationSosRequest;", "", "userId", "", "claim", "Lcom/piaggio/bike/data/remote/entity/request/AuthenticationSosRequest$Claim;", "<init>", "(Ljava/lang/String;Lcom/piaggio/bike/data/remote/entity/request/AuthenticationSosRequest$Claim;)V", "getUserId", "()Ljava/lang/String;", "getClaim", "()Lcom/piaggio/bike/data/remote/entity/request/AuthenticationSosRequest$Claim;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Claim", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AuthenticationSosRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("claim")
    private final Claim claim;

    @SerializedName(SDKConstants.PARAM_USER_ID)
    private final String userId;

    public static /* synthetic */ AuthenticationSosRequest copy$default(AuthenticationSosRequest authenticationSosRequest, String str, Claim claim, int i, Object obj) {
        if ((i & 1) != 0) {
            str = authenticationSosRequest.userId;
        }
        if ((i & 2) != 0) {
            claim = authenticationSosRequest.claim;
        }
        return authenticationSosRequest.copy(str, claim);
    }

    @JvmStatic
    public static final AuthenticationSosRequest create(String str, String str2, Long l) {
        return INSTANCE.create(str, str2, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Claim getClaim() {
        return this.claim;
    }

    public final AuthenticationSosRequest copy(String userId, Claim claim) {
        Intrinsics.checkNotNullParameter(claim, "claim");
        return new AuthenticationSosRequest(userId, claim);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthenticationSosRequest)) {
            return false;
        }
        AuthenticationSosRequest authenticationSosRequest = (AuthenticationSosRequest) other;
        return Intrinsics.areEqual(this.userId, authenticationSosRequest.userId) && Intrinsics.areEqual(this.claim, authenticationSosRequest.claim);
    }

    public int hashCode() {
        String str = this.userId;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.claim.hashCode();
    }

    public String toString() {
        return "AuthenticationSosRequest(userId=" + this.userId + ", claim=" + this.claim + Constants.CLOSER;
    }

    public AuthenticationSosRequest(String str, Claim claim) {
        Intrinsics.checkNotNullParameter(claim, "claim");
        this.userId = str;
        this.claim = claim;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final Claim getClaim() {
        return this.claim;
    }

    /* JADX INFO: compiled from: AuthenticationSosRequest.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/AuthenticationSosRequest$Claim;", "", "sig", "", "ts", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getSig", "()Ljava/lang/String;", "getTs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/piaggio/bike/data/remote/entity/request/AuthenticationSosRequest$Claim;", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Claim {

        @SerializedName("sig")
        private final String sig;

        @SerializedName("ts")
        private final Long ts;

        public static /* synthetic */ Claim copy$default(Claim claim, String str, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = claim.sig;
            }
            if ((i & 2) != 0) {
                l = claim.ts;
            }
            return claim.copy(str, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSig() {
            return this.sig;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getTs() {
            return this.ts;
        }

        public final Claim copy(String sig, Long ts) {
            return new Claim(sig, ts);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Claim)) {
                return false;
            }
            Claim claim = (Claim) other;
            return Intrinsics.areEqual(this.sig, claim.sig) && Intrinsics.areEqual(this.ts, claim.ts);
        }

        public int hashCode() {
            String str = this.sig;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Long l = this.ts;
            return iHashCode + (l != null ? l.hashCode() : 0);
        }

        public String toString() {
            return "Claim(sig=" + this.sig + ", ts=" + this.ts + Constants.CLOSER;
        }

        public Claim(String str, Long l) {
            this.sig = str;
            this.ts = l;
        }

        public final String getSig() {
            return this.sig;
        }

        public final Long getTs() {
            return this.ts;
        }
    }

    /* JADX INFO: compiled from: AuthenticationSosRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/AuthenticationSosRequest$Companion;", "", "<init>", "()V", "create", "Lcom/piaggio/bike/data/remote/entity/request/AuthenticationSosRequest;", "userId", "", "sig", "ts", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/piaggio/bike/data/remote/entity/request/AuthenticationSosRequest;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final AuthenticationSosRequest create(String userId, String sig, Long ts) {
            return new AuthenticationSosRequest(userId, new Claim(sig, ts));
        }
    }
}
