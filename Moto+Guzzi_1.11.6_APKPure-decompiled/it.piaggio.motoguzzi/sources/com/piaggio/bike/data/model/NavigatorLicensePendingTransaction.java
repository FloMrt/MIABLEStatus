package com.piaggio.bike.data.model;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigatorLicense.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/model/NavigatorLicensePendingTransaction;", "", "packageName", "", "productId", "purchasedToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getProductId", "getPurchasedToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigatorLicensePendingTransaction {
    private final String packageName;
    private final String productId;
    private final String purchasedToken;

    public static /* synthetic */ NavigatorLicensePendingTransaction copy$default(NavigatorLicensePendingTransaction navigatorLicensePendingTransaction, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = navigatorLicensePendingTransaction.packageName;
        }
        if ((i & 2) != 0) {
            str2 = navigatorLicensePendingTransaction.productId;
        }
        if ((i & 4) != 0) {
            str3 = navigatorLicensePendingTransaction.purchasedToken;
        }
        return navigatorLicensePendingTransaction.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPurchasedToken() {
        return this.purchasedToken;
    }

    public final NavigatorLicensePendingTransaction copy(String packageName, String productId, String purchasedToken) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchasedToken, "purchasedToken");
        return new NavigatorLicensePendingTransaction(packageName, productId, purchasedToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigatorLicensePendingTransaction)) {
            return false;
        }
        NavigatorLicensePendingTransaction navigatorLicensePendingTransaction = (NavigatorLicensePendingTransaction) other;
        return Intrinsics.areEqual(this.packageName, navigatorLicensePendingTransaction.packageName) && Intrinsics.areEqual(this.productId, navigatorLicensePendingTransaction.productId) && Intrinsics.areEqual(this.purchasedToken, navigatorLicensePendingTransaction.purchasedToken);
    }

    public int hashCode() {
        return (((this.packageName.hashCode() * 31) + this.productId.hashCode()) * 31) + this.purchasedToken.hashCode();
    }

    public String toString() {
        return "NavigatorLicensePendingTransaction(packageName=" + this.packageName + ", productId=" + this.productId + ", purchasedToken=" + this.purchasedToken + Constants.CLOSER;
    }

    public NavigatorLicensePendingTransaction(String packageName, String productId, String purchasedToken) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(purchasedToken, "purchasedToken");
        this.packageName = packageName;
        this.productId = productId;
        this.purchasedToken = purchasedToken;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPurchasedToken() {
        return this.purchasedToken;
    }
}
