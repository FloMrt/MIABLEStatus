package com.piaggio.bike.data.model.request;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestKeyRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/data/model/request/RequestKeyRequest;", "", "brand", "", "vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "status", "", "seed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "getVin", "getModel", "getStatus", "()I", "getSeed", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RequestKeyRequest {
    private final String brand;
    private final String model;
    private final String seed;
    private final int status;
    private final String vin;

    public static /* synthetic */ RequestKeyRequest copy$default(RequestKeyRequest requestKeyRequest, String str, String str2, String str3, int i, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = requestKeyRequest.brand;
        }
        if ((i2 & 2) != 0) {
            str2 = requestKeyRequest.vin;
        }
        if ((i2 & 4) != 0) {
            str3 = requestKeyRequest.model;
        }
        if ((i2 & 8) != 0) {
            i = requestKeyRequest.status;
        }
        if ((i2 & 16) != 0) {
            str4 = requestKeyRequest.seed;
        }
        String str5 = str4;
        String str6 = str3;
        return requestKeyRequest.copy(str, str2, str6, i, str5);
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
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSeed() {
        return this.seed;
    }

    public final RequestKeyRequest copy(String brand, String vin, String model, int status, String seed) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(seed, "seed");
        return new RequestKeyRequest(brand, vin, model, status, seed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestKeyRequest)) {
            return false;
        }
        RequestKeyRequest requestKeyRequest = (RequestKeyRequest) other;
        return Intrinsics.areEqual(this.brand, requestKeyRequest.brand) && Intrinsics.areEqual(this.vin, requestKeyRequest.vin) && Intrinsics.areEqual(this.model, requestKeyRequest.model) && this.status == requestKeyRequest.status && Intrinsics.areEqual(this.seed, requestKeyRequest.seed);
    }

    public int hashCode() {
        return (((((((this.brand.hashCode() * 31) + this.vin.hashCode()) * 31) + this.model.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.seed.hashCode();
    }

    public String toString() {
        return "RequestKeyRequest(brand=" + this.brand + ", vin=" + this.vin + ", model=" + this.model + ", status=" + this.status + ", seed=" + this.seed + Constants.CLOSER;
    }

    public RequestKeyRequest(String brand, String vin, String model, int i, String seed) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(seed, "seed");
        this.brand = brand;
        this.vin = vin;
        this.model = model;
        this.status = i;
        this.seed = seed;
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

    public final int getStatus() {
        return this.status;
    }

    public final String getSeed() {
        return this.seed;
    }
}
