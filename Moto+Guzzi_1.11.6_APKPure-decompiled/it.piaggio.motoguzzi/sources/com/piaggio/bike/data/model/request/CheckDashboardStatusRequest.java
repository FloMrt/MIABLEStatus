package com.piaggio.bike.data.model.request;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckDashboardStatusRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001(BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J^\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000f¨\u0006)"}, d2 = {"Lcom/piaggio/bike/data/model/request/CheckDashboardStatusRequest;", "", "brand", "", "vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "submodelId", "", "status", "installedHardware", "", "platform", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "getVin", "getModel", "getSubmodelId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "()I", "getInstalledHardware", "()Ljava/util/List;", "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/String;)Lcom/piaggio/bike/data/model/request/CheckDashboardStatusRequest;", "equals", "", "other", "hashCode", "toString", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckDashboardStatusRequest {
    public static final String GPS = "gps";
    private final String brand;

    @SerializedName("installed_hardware")
    private final List<String> installedHardware;
    private final String model;
    private final String platform;
    private final int status;

    @SerializedName("submodel_id")
    private final Integer submodelId;
    private final String vin;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckDashboardStatusRequest copy$default(CheckDashboardStatusRequest checkDashboardStatusRequest, String str, String str2, String str3, Integer num, int i, List list, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = checkDashboardStatusRequest.brand;
        }
        if ((i2 & 2) != 0) {
            str2 = checkDashboardStatusRequest.vin;
        }
        if ((i2 & 4) != 0) {
            str3 = checkDashboardStatusRequest.model;
        }
        if ((i2 & 8) != 0) {
            num = checkDashboardStatusRequest.submodelId;
        }
        if ((i2 & 16) != 0) {
            i = checkDashboardStatusRequest.status;
        }
        if ((i2 & 32) != 0) {
            list = checkDashboardStatusRequest.installedHardware;
        }
        if ((i2 & 64) != 0) {
            str4 = checkDashboardStatusRequest.platform;
        }
        List list2 = list;
        String str5 = str4;
        int i3 = i;
        String str6 = str3;
        return checkDashboardStatusRequest.copy(str, str2, str6, num, i3, list2, str5);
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
    public final Integer getSubmodelId() {
        return this.submodelId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final List<String> component6() {
        return this.installedHardware;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final CheckDashboardStatusRequest copy(String brand, String vin, String model, Integer submodelId, int status, List<String> installedHardware, String platform) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new CheckDashboardStatusRequest(brand, vin, model, submodelId, status, installedHardware, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckDashboardStatusRequest)) {
            return false;
        }
        CheckDashboardStatusRequest checkDashboardStatusRequest = (CheckDashboardStatusRequest) other;
        return Intrinsics.areEqual(this.brand, checkDashboardStatusRequest.brand) && Intrinsics.areEqual(this.vin, checkDashboardStatusRequest.vin) && Intrinsics.areEqual(this.model, checkDashboardStatusRequest.model) && Intrinsics.areEqual(this.submodelId, checkDashboardStatusRequest.submodelId) && this.status == checkDashboardStatusRequest.status && Intrinsics.areEqual(this.installedHardware, checkDashboardStatusRequest.installedHardware) && Intrinsics.areEqual(this.platform, checkDashboardStatusRequest.platform);
    }

    public int hashCode() {
        int iHashCode = ((((this.brand.hashCode() * 31) + this.vin.hashCode()) * 31) + this.model.hashCode()) * 31;
        Integer num = this.submodelId;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.status)) * 31;
        List<String> list = this.installedHardware;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.platform.hashCode();
    }

    public String toString() {
        return "CheckDashboardStatusRequest(brand=" + this.brand + ", vin=" + this.vin + ", model=" + this.model + ", submodelId=" + this.submodelId + ", status=" + this.status + ", installedHardware=" + this.installedHardware + ", platform=" + this.platform + Constants.CLOSER;
    }

    public CheckDashboardStatusRequest(String brand, String vin, String model, Integer num, int i, List<String> list, String platform) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.brand = brand;
        this.vin = vin;
        this.model = model;
        this.submodelId = num;
        this.status = i;
        this.installedHardware = list;
        this.platform = platform;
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

    public final Integer getSubmodelId() {
        return this.submodelId;
    }

    public final int getStatus() {
        return this.status;
    }

    public final List<String> getInstalledHardware() {
        return this.installedHardware;
    }

    public /* synthetic */ CheckDashboardStatusRequest(String str, String str2, String str3, Integer num, int i, List list, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, num, i, (i2 & 32) != 0 ? null : list, (i2 & 64) != 0 ? "android" : str4);
    }

    public final String getPlatform() {
        return this.platform;
    }
}
