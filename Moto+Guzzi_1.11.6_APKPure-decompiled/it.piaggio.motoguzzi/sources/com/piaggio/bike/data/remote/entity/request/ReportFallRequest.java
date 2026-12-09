package com.piaggio.bike.data.remote.entity.request;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReportFallRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/ReportFallRequest;", "", "brand", "", "latitude", "", "longitude", "senderPhone", "<init>", "(Ljava/lang/String;DDLjava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "getLatitude", "()D", "getLongitude", "getSenderPhone", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportFallRequest {

    @SerializedName("brand")
    private final String brand;

    @SerializedName("latitude")
    private final double latitude;

    @SerializedName("longitude")
    private final double longitude;

    @SerializedName("senderPhone")
    private final String senderPhone;

    public static /* synthetic */ ReportFallRequest copy$default(ReportFallRequest reportFallRequest, String str, double d, double d2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reportFallRequest.brand;
        }
        if ((i & 2) != 0) {
            d = reportFallRequest.latitude;
        }
        if ((i & 4) != 0) {
            d2 = reportFallRequest.longitude;
        }
        if ((i & 8) != 0) {
            str2 = reportFallRequest.senderPhone;
        }
        String str3 = str2;
        return reportFallRequest.copy(str, d, d2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSenderPhone() {
        return this.senderPhone;
    }

    public final ReportFallRequest copy(String brand, double latitude, double longitude, String senderPhone) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(senderPhone, "senderPhone");
        return new ReportFallRequest(brand, latitude, longitude, senderPhone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportFallRequest)) {
            return false;
        }
        ReportFallRequest reportFallRequest = (ReportFallRequest) other;
        return Intrinsics.areEqual(this.brand, reportFallRequest.brand) && Double.compare(this.latitude, reportFallRequest.latitude) == 0 && Double.compare(this.longitude, reportFallRequest.longitude) == 0 && Intrinsics.areEqual(this.senderPhone, reportFallRequest.senderPhone);
    }

    public int hashCode() {
        return (((((this.brand.hashCode() * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31) + this.senderPhone.hashCode();
    }

    public String toString() {
        return "ReportFallRequest(brand=" + this.brand + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", senderPhone=" + this.senderPhone + Constants.CLOSER;
    }

    public ReportFallRequest(String brand, double d, double d2, String senderPhone) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(senderPhone, "senderPhone");
        this.brand = brand;
        this.latitude = d;
        this.longitude = d2;
        this.senderPhone = senderPhone;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getSenderPhone() {
        return this.senderPhone;
    }
}
