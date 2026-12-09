package com.piaggio.bike.data.remote.entity.response;

import com.facebook.AuthenticationTokenClaims;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateNavigatorLicenseResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006#"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/response/CreateNavigatorLicenseResponse;", "", "vid", "", DeviceRequestsHelper.DEVICE_INFO_MODEL, "brand", "ts", "", AuthenticationTokenClaims.JSON_KEY_EXP, "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getVid", "()Ljava/lang/String;", "getModel", "getBrand", "getTs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExp", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/piaggio/bike/data/remote/entity/response/CreateNavigatorLicenseResponse;", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateNavigatorLicenseResponse {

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

    public static /* synthetic */ CreateNavigatorLicenseResponse copy$default(CreateNavigatorLicenseResponse createNavigatorLicenseResponse, String str, String str2, String str3, Long l, Long l2, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createNavigatorLicenseResponse.vid;
        }
        if ((i & 2) != 0) {
            str2 = createNavigatorLicenseResponse.model;
        }
        if ((i & 4) != 0) {
            str3 = createNavigatorLicenseResponse.brand;
        }
        if ((i & 8) != 0) {
            l = createNavigatorLicenseResponse.ts;
        }
        if ((i & 16) != 0) {
            l2 = createNavigatorLicenseResponse.exp;
        }
        if ((i & 32) != 0) {
            str4 = createNavigatorLicenseResponse.status;
        }
        Long l3 = l2;
        String str5 = str4;
        return createNavigatorLicenseResponse.copy(str, str2, str3, l, l3, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTs() {
        return this.ts;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getExp() {
        return this.exp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final CreateNavigatorLicenseResponse copy(String vid, String model, String brand, Long ts, Long exp, String status) {
        return new CreateNavigatorLicenseResponse(vid, model, brand, ts, exp, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateNavigatorLicenseResponse)) {
            return false;
        }
        CreateNavigatorLicenseResponse createNavigatorLicenseResponse = (CreateNavigatorLicenseResponse) other;
        return Intrinsics.areEqual(this.vid, createNavigatorLicenseResponse.vid) && Intrinsics.areEqual(this.model, createNavigatorLicenseResponse.model) && Intrinsics.areEqual(this.brand, createNavigatorLicenseResponse.brand) && Intrinsics.areEqual(this.ts, createNavigatorLicenseResponse.ts) && Intrinsics.areEqual(this.exp, createNavigatorLicenseResponse.exp) && Intrinsics.areEqual(this.status, createNavigatorLicenseResponse.status);
    }

    public int hashCode() {
        String str = this.vid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.model;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.brand;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.ts;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.exp;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str4 = this.status;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "CreateNavigatorLicenseResponse(vid=" + this.vid + ", model=" + this.model + ", brand=" + this.brand + ", ts=" + this.ts + ", exp=" + this.exp + ", status=" + this.status + Constants.CLOSER;
    }

    public CreateNavigatorLicenseResponse(String str, String str2, String str3, Long l, Long l2, String str4) {
        this.vid = str;
        this.model = str2;
        this.brand = str3;
        this.ts = l;
        this.exp = l2;
        this.status = str4;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final Long getTs() {
        return this.ts;
    }

    public final Long getExp() {
        return this.exp;
    }

    public final String getStatus() {
        return this.status;
    }
}
