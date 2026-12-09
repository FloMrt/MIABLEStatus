package com.piaggio.bike.data.model.request;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultAuthRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/model/request/DefaultAuthRequest;", "", "brand", "", "userId", "claim", "Lcom/piaggio/bike/data/model/request/DefaultAuthRequest$Claim;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/data/model/request/DefaultAuthRequest$Claim;)V", "getBrand", "()Ljava/lang/String;", "getUserId", "getClaim", "()Lcom/piaggio/bike/data/model/request/DefaultAuthRequest$Claim;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Claim", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DefaultAuthRequest {
    private final String brand;
    private final Claim claim;

    @SerializedName(SDKConstants.PARAM_USER_ID)
    private final String userId;

    public static /* synthetic */ DefaultAuthRequest copy$default(DefaultAuthRequest defaultAuthRequest, String str, String str2, Claim claim, int i, Object obj) {
        if ((i & 1) != 0) {
            str = defaultAuthRequest.brand;
        }
        if ((i & 2) != 0) {
            str2 = defaultAuthRequest.userId;
        }
        if ((i & 4) != 0) {
            claim = defaultAuthRequest.claim;
        }
        return defaultAuthRequest.copy(str, str2, claim);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Claim getClaim() {
        return this.claim;
    }

    public final DefaultAuthRequest copy(String brand, String userId, Claim claim) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(claim, "claim");
        return new DefaultAuthRequest(brand, userId, claim);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultAuthRequest)) {
            return false;
        }
        DefaultAuthRequest defaultAuthRequest = (DefaultAuthRequest) other;
        return Intrinsics.areEqual(this.brand, defaultAuthRequest.brand) && Intrinsics.areEqual(this.userId, defaultAuthRequest.userId) && Intrinsics.areEqual(this.claim, defaultAuthRequest.claim);
    }

    public int hashCode() {
        return (((this.brand.hashCode() * 31) + this.userId.hashCode()) * 31) + this.claim.hashCode();
    }

    public String toString() {
        return "DefaultAuthRequest(brand=" + this.brand + ", userId=" + this.userId + ", claim=" + this.claim + Constants.CLOSER;
    }

    public DefaultAuthRequest(String brand, String userId, Claim claim) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(claim, "claim");
        this.brand = brand;
        this.userId = userId;
        this.claim = claim;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final Claim getClaim() {
        return this.claim;
    }

    /* JADX INFO: compiled from: DefaultAuthRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/data/model/request/DefaultAuthRequest$Claim;", "", "sig", "", "ts", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSig", "()Ljava/lang/String;", "getTs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Claim {
        private final String sig;
        private final String ts;

        public static /* synthetic */ Claim copy$default(Claim claim, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = claim.sig;
            }
            if ((i & 2) != 0) {
                str2 = claim.ts;
            }
            return claim.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSig() {
            return this.sig;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTs() {
            return this.ts;
        }

        public final Claim copy(String sig, String ts) {
            Intrinsics.checkNotNullParameter(sig, "sig");
            Intrinsics.checkNotNullParameter(ts, "ts");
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
            return (this.sig.hashCode() * 31) + this.ts.hashCode();
        }

        public String toString() {
            return "Claim(sig=" + this.sig + ", ts=" + this.ts + Constants.CLOSER;
        }

        public Claim(String sig, String ts) {
            Intrinsics.checkNotNullParameter(sig, "sig");
            Intrinsics.checkNotNullParameter(ts, "ts");
            this.sig = sig;
            this.ts = ts;
        }

        public final String getSig() {
            return this.sig;
        }

        public final String getTs() {
            return this.ts;
        }
    }
}
