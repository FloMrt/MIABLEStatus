package com.piaggio.bike.data.remote.entity.response;

import com.facebook.AuthenticationTokenClaims;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetNavigatorLicenseResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006&"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/response/GetNavigatorLicenseResponse;", "", "_id", "", "vid", "ts", "", AuthenticationTokenClaims.JSON_KEY_EXP, "brand", DeviceRequestsHelper.DEVICE_INFO_MODEL, "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "get_id", "()Ljava/lang/String;", "getVid", "getTs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExp", "getBrand", "getModel", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/piaggio/bike/data/remote/entity/response/GetNavigatorLicenseResponse;", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetNavigatorLicenseResponse {

    @SerializedName("_id")
    private final String _id;

    @SerializedName("brand")
    private final String brand;

    @SerializedName(AuthenticationTokenClaims.JSON_KEY_EXP)
    private final Long exp;

    @SerializedName(DeviceRequestsHelper.DEVICE_INFO_MODEL)
    private final String model;

    @SerializedName("status")
    private final String status;

    @SerializedName("ts")
    private final Long ts;

    @SerializedName("vid")
    private final String vid;

    public static /* synthetic */ GetNavigatorLicenseResponse copy$default(GetNavigatorLicenseResponse getNavigatorLicenseResponse, String str, String str2, Long l, Long l2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getNavigatorLicenseResponse._id;
        }
        if ((i & 2) != 0) {
            str2 = getNavigatorLicenseResponse.vid;
        }
        if ((i & 4) != 0) {
            l = getNavigatorLicenseResponse.ts;
        }
        if ((i & 8) != 0) {
            l2 = getNavigatorLicenseResponse.exp;
        }
        if ((i & 16) != 0) {
            str3 = getNavigatorLicenseResponse.brand;
        }
        if ((i & 32) != 0) {
            str4 = getNavigatorLicenseResponse.model;
        }
        if ((i & 64) != 0) {
            str5 = getNavigatorLicenseResponse.status;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Long l3 = l;
        return getNavigatorLicenseResponse.copy(str, str2, l3, l2, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_id() {
        return this._id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTs() {
        return this.ts;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getExp() {
        return this.exp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final GetNavigatorLicenseResponse copy(String _id, String vid, Long ts, Long exp, String brand, String model, String status) {
        return new GetNavigatorLicenseResponse(_id, vid, ts, exp, brand, model, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetNavigatorLicenseResponse)) {
            return false;
        }
        GetNavigatorLicenseResponse getNavigatorLicenseResponse = (GetNavigatorLicenseResponse) other;
        return Intrinsics.areEqual(this._id, getNavigatorLicenseResponse._id) && Intrinsics.areEqual(this.vid, getNavigatorLicenseResponse.vid) && Intrinsics.areEqual(this.ts, getNavigatorLicenseResponse.ts) && Intrinsics.areEqual(this.exp, getNavigatorLicenseResponse.exp) && Intrinsics.areEqual(this.brand, getNavigatorLicenseResponse.brand) && Intrinsics.areEqual(this.model, getNavigatorLicenseResponse.model) && Intrinsics.areEqual(this.status, getNavigatorLicenseResponse.status);
    }

    public int hashCode() {
        String str = this._id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.ts;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.exp;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.brand;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.model;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.status;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "GetNavigatorLicenseResponse(_id=" + this._id + ", vid=" + this.vid + ", ts=" + this.ts + ", exp=" + this.exp + ", brand=" + this.brand + ", model=" + this.model + ", status=" + this.status + Constants.CLOSER;
    }

    public GetNavigatorLicenseResponse(String str, String str2, Long l, Long l2, String str3, String str4, String str5) {
        this._id = str;
        this.vid = str2;
        this.ts = l;
        this.exp = l2;
        this.brand = str3;
        this.model = str4;
        this.status = str5;
    }

    public final String get_id() {
        return this._id;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Long getTs() {
        return this.ts;
    }

    public final Long getExp() {
        return this.exp;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getStatus() {
        return this.status;
    }
}
