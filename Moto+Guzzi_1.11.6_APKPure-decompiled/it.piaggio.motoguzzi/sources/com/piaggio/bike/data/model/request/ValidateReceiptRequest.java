package com.piaggio.bike.data.model.request;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidateReceiptRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/data/model/request/ValidateReceiptRequest;", "", "brand", "", "vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "transactionData", "Lcom/piaggio/bike/data/model/request/ValidateReceiptRequest$TransactionData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/data/model/request/ValidateReceiptRequest$TransactionData;)V", "getBrand", "()Ljava/lang/String;", "getVin", "getModel", "getTransactionData", "()Lcom/piaggio/bike/data/model/request/ValidateReceiptRequest$TransactionData;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "TransactionData", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ValidateReceiptRequest {
    private final String brand;
    private final String model;

    @SerializedName("transaction_data")
    private final TransactionData transactionData;
    private final String vin;

    public static /* synthetic */ ValidateReceiptRequest copy$default(ValidateReceiptRequest validateReceiptRequest, String str, String str2, String str3, TransactionData transactionData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = validateReceiptRequest.brand;
        }
        if ((i & 2) != 0) {
            str2 = validateReceiptRequest.vin;
        }
        if ((i & 4) != 0) {
            str3 = validateReceiptRequest.model;
        }
        if ((i & 8) != 0) {
            transactionData = validateReceiptRequest.transactionData;
        }
        return validateReceiptRequest.copy(str, str2, str3, transactionData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TransactionData getTransactionData() {
        return this.transactionData;
    }

    public final ValidateReceiptRequest copy(String brand, String vin, String model, TransactionData transactionData) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(transactionData, "transactionData");
        return new ValidateReceiptRequest(brand, vin, model, transactionData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateReceiptRequest)) {
            return false;
        }
        ValidateReceiptRequest validateReceiptRequest = (ValidateReceiptRequest) other;
        return Intrinsics.areEqual(this.brand, validateReceiptRequest.brand) && Intrinsics.areEqual(this.vin, validateReceiptRequest.vin) && Intrinsics.areEqual(this.model, validateReceiptRequest.model) && Intrinsics.areEqual(this.transactionData, validateReceiptRequest.transactionData);
    }

    public int hashCode() {
        return (((((this.brand.hashCode() * 31) + this.vin.hashCode()) * 31) + this.model.hashCode()) * 31) + this.transactionData.hashCode();
    }

    public String toString() {
        return "ValidateReceiptRequest(brand=" + this.brand + ", vin=" + this.vin + ", model=" + this.model + ", transactionData=" + this.transactionData + Constants.CLOSER;
    }

    public ValidateReceiptRequest(String brand, String vin, String model, TransactionData transactionData) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(transactionData, "transactionData");
        this.brand = brand;
        this.vin = vin;
        this.model = model;
        this.transactionData = transactionData;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getModel() {
        return this.model;
    }

    public final TransactionData getTransactionData() {
        return this.transactionData;
    }

    /* JADX INFO: compiled from: ValidateReceiptRequest.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/model/request/ValidateReceiptRequest$TransactionData;", "", "packageName", "", "productId", SDKConstants.PARAM_PURCHASE_TOKEN, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "getProductId", "getPurchaseToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TransactionData {

        @SerializedName("packageName")
        private final String packageName;

        @SerializedName("productId")
        private final String productId;

        @SerializedName(SDKConstants.PARAM_PURCHASE_TOKEN)
        private final String purchaseToken;

        public static /* synthetic */ TransactionData copy$default(TransactionData transactionData, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = transactionData.packageName;
            }
            if ((i & 2) != 0) {
                str2 = transactionData.productId;
            }
            if ((i & 4) != 0) {
                str3 = transactionData.purchaseToken;
            }
            return transactionData.copy(str, str2, str3);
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
        public final String getPurchaseToken() {
            return this.purchaseToken;
        }

        public final TransactionData copy(String packageName, String productId, String purchaseToken) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
            return new TransactionData(packageName, productId, purchaseToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransactionData)) {
                return false;
            }
            TransactionData transactionData = (TransactionData) other;
            return Intrinsics.areEqual(this.packageName, transactionData.packageName) && Intrinsics.areEqual(this.productId, transactionData.productId) && Intrinsics.areEqual(this.purchaseToken, transactionData.purchaseToken);
        }

        public int hashCode() {
            return (((this.packageName.hashCode() * 31) + this.productId.hashCode()) * 31) + this.purchaseToken.hashCode();
        }

        public String toString() {
            return "TransactionData(packageName=" + this.packageName + ", productId=" + this.productId + ", purchaseToken=" + this.purchaseToken + Constants.CLOSER;
        }

        public TransactionData(String packageName, String productId, String purchaseToken) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
            this.packageName = packageName;
            this.productId = productId;
            this.purchaseToken = purchaseToken;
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
}
