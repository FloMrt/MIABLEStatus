package com.piaggio.bike.data.remote.entity.request;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RenewNavigatorLicenseRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/RenewNavigatorLicenseRequest;", "", "vid", "", "packageName", "productId", SDKConstants.PARAM_PURCHASE_TOKEN, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVid", "()Ljava/lang/String;", "getPackageName", "getProductId", "getPurchaseToken", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RenewNavigatorLicenseRequest {

    @SerializedName("packageName")
    private final String packageName;

    @SerializedName("productId")
    private final String productId;

    @SerializedName(SDKConstants.PARAM_PURCHASE_TOKEN)
    private final String purchaseToken;

    @SerializedName("vid")
    private final String vid;

    public static /* synthetic */ RenewNavigatorLicenseRequest copy$default(RenewNavigatorLicenseRequest renewNavigatorLicenseRequest, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = renewNavigatorLicenseRequest.vid;
        }
        if ((i & 2) != 0) {
            str2 = renewNavigatorLicenseRequest.packageName;
        }
        if ((i & 4) != 0) {
            str3 = renewNavigatorLicenseRequest.productId;
        }
        if ((i & 8) != 0) {
            str4 = renewNavigatorLicenseRequest.purchaseToken;
        }
        return renewNavigatorLicenseRequest.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final RenewNavigatorLicenseRequest copy(String vid, String packageName, String productId, String purchaseToken) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        return new RenewNavigatorLicenseRequest(vid, packageName, productId, purchaseToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenewNavigatorLicenseRequest)) {
            return false;
        }
        RenewNavigatorLicenseRequest renewNavigatorLicenseRequest = (RenewNavigatorLicenseRequest) other;
        return Intrinsics.areEqual(this.vid, renewNavigatorLicenseRequest.vid) && Intrinsics.areEqual(this.packageName, renewNavigatorLicenseRequest.packageName) && Intrinsics.areEqual(this.productId, renewNavigatorLicenseRequest.productId) && Intrinsics.areEqual(this.purchaseToken, renewNavigatorLicenseRequest.purchaseToken);
    }

    public int hashCode() {
        String str = this.vid;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.purchaseToken.hashCode();
    }

    public String toString() {
        return "RenewNavigatorLicenseRequest(vid=" + this.vid + ", packageName=" + this.packageName + ", productId=" + this.productId + ", purchaseToken=" + this.purchaseToken + Constants.CLOSER;
    }

    public RenewNavigatorLicenseRequest(String str, String packageName, String productId, String purchaseToken) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        this.vid = str;
        this.packageName = packageName;
        this.productId = productId;
        this.purchaseToken = purchaseToken;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPurchaseToken() {
        return this.purchaseToken;
    }
}
