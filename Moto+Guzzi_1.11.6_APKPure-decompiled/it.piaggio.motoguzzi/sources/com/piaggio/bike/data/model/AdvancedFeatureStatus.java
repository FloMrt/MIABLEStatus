package com.piaggio.bike.data.model;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdvancedFeatureStatus.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bHÆ\u0003J\u0088\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001eR\u0016\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001d¨\u00061"}, d2 = {"Lcom/piaggio/bike/data/model/AdvancedFeatureStatus;", "", "status", "", "bitmaskId", "iosSKU", "", "androidSKU", "purchasedDate", "uploadedDate", "bitPositionList", "", "isAppOnlyFeature", "", "featureName", "requiredHardware", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/util/List;)V", "getStatus", "()I", "getBitmaskId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIosSKU", "()Ljava/lang/String;", "getAndroidSKU", "getPurchasedDate", "getUploadedDate", "getBitPositionList", "()Ljava/util/List;", "()Z", "getFeatureName", "getRequiredHardware", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/util/List;)Lcom/piaggio/bike/data/model/AdvancedFeatureStatus;", "equals", "other", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdvancedFeatureStatus {

    @SerializedName("android_sku")
    private final String androidSKU;

    @SerializedName("bit_positions")
    private final List<Integer> bitPositionList;

    @SerializedName("bit_position")
    private final Integer bitmaskId;

    @SerializedName("feature_name")
    private final String featureName;

    @SerializedName("ios_sku")
    private final String iosSKU;

    @SerializedName("dashboard_status_unaffected")
    private final boolean isAppOnlyFeature;
    private final String purchasedDate;

    @SerializedName("required_hardware")
    private final List<String> requiredHardware;
    private final int status;
    private final String uploadedDate;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdvancedFeatureStatus copy$default(AdvancedFeatureStatus advancedFeatureStatus, int i, Integer num, String str, String str2, String str3, String str4, List list, boolean z, String str5, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = advancedFeatureStatus.status;
        }
        if ((i2 & 2) != 0) {
            num = advancedFeatureStatus.bitmaskId;
        }
        if ((i2 & 4) != 0) {
            str = advancedFeatureStatus.iosSKU;
        }
        if ((i2 & 8) != 0) {
            str2 = advancedFeatureStatus.androidSKU;
        }
        if ((i2 & 16) != 0) {
            str3 = advancedFeatureStatus.purchasedDate;
        }
        if ((i2 & 32) != 0) {
            str4 = advancedFeatureStatus.uploadedDate;
        }
        if ((i2 & 64) != 0) {
            list = advancedFeatureStatus.bitPositionList;
        }
        if ((i2 & 128) != 0) {
            z = advancedFeatureStatus.isAppOnlyFeature;
        }
        if ((i2 & 256) != 0) {
            str5 = advancedFeatureStatus.featureName;
        }
        if ((i2 & 512) != 0) {
            list2 = advancedFeatureStatus.requiredHardware;
        }
        String str6 = str5;
        List list3 = list2;
        List list4 = list;
        boolean z2 = z;
        String str7 = str3;
        String str8 = str4;
        return advancedFeatureStatus.copy(i, num, str, str2, str7, str8, list4, z2, str6, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public final List<String> component10() {
        return this.requiredHardware;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getBitmaskId() {
        return this.bitmaskId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIosSKU() {
        return this.iosSKU;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAndroidSKU() {
        return this.androidSKU;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPurchasedDate() {
        return this.purchasedDate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUploadedDate() {
        return this.uploadedDate;
    }

    public final List<Integer> component7() {
        return this.bitPositionList;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsAppOnlyFeature() {
        return this.isAppOnlyFeature;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFeatureName() {
        return this.featureName;
    }

    public final AdvancedFeatureStatus copy(int status, Integer bitmaskId, String iosSKU, String androidSKU, String purchasedDate, String uploadedDate, List<Integer> bitPositionList, boolean isAppOnlyFeature, String featureName, List<String> requiredHardware) {
        Intrinsics.checkNotNullParameter(iosSKU, "iosSKU");
        Intrinsics.checkNotNullParameter(androidSKU, "androidSKU");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return new AdvancedFeatureStatus(status, bitmaskId, iosSKU, androidSKU, purchasedDate, uploadedDate, bitPositionList, isAppOnlyFeature, featureName, requiredHardware);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvancedFeatureStatus)) {
            return false;
        }
        AdvancedFeatureStatus advancedFeatureStatus = (AdvancedFeatureStatus) other;
        return this.status == advancedFeatureStatus.status && Intrinsics.areEqual(this.bitmaskId, advancedFeatureStatus.bitmaskId) && Intrinsics.areEqual(this.iosSKU, advancedFeatureStatus.iosSKU) && Intrinsics.areEqual(this.androidSKU, advancedFeatureStatus.androidSKU) && Intrinsics.areEqual(this.purchasedDate, advancedFeatureStatus.purchasedDate) && Intrinsics.areEqual(this.uploadedDate, advancedFeatureStatus.uploadedDate) && Intrinsics.areEqual(this.bitPositionList, advancedFeatureStatus.bitPositionList) && this.isAppOnlyFeature == advancedFeatureStatus.isAppOnlyFeature && Intrinsics.areEqual(this.featureName, advancedFeatureStatus.featureName) && Intrinsics.areEqual(this.requiredHardware, advancedFeatureStatus.requiredHardware);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        Integer num = this.bitmaskId;
        int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.iosSKU.hashCode()) * 31) + this.androidSKU.hashCode()) * 31;
        String str = this.purchasedDate;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.uploadedDate;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Integer> list = this.bitPositionList;
        int iHashCode5 = (((((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.isAppOnlyFeature)) * 31) + this.featureName.hashCode()) * 31;
        List<String> list2 = this.requiredHardware;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "AdvancedFeatureStatus(status=" + this.status + ", bitmaskId=" + this.bitmaskId + ", iosSKU=" + this.iosSKU + ", androidSKU=" + this.androidSKU + ", purchasedDate=" + this.purchasedDate + ", uploadedDate=" + this.uploadedDate + ", bitPositionList=" + this.bitPositionList + ", isAppOnlyFeature=" + this.isAppOnlyFeature + ", featureName=" + this.featureName + ", requiredHardware=" + this.requiredHardware + Constants.CLOSER;
    }

    public AdvancedFeatureStatus(int i, Integer num, String iosSKU, String androidSKU, String str, String str2, List<Integer> list, boolean z, String featureName, List<String> list2) {
        Intrinsics.checkNotNullParameter(iosSKU, "iosSKU");
        Intrinsics.checkNotNullParameter(androidSKU, "androidSKU");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        this.status = i;
        this.bitmaskId = num;
        this.iosSKU = iosSKU;
        this.androidSKU = androidSKU;
        this.purchasedDate = str;
        this.uploadedDate = str2;
        this.bitPositionList = list;
        this.isAppOnlyFeature = z;
        this.featureName = featureName;
        this.requiredHardware = list2;
    }

    public /* synthetic */ AdvancedFeatureStatus(int i, Integer num, String str, String str2, String str3, String str4, List list, boolean z, String str5, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : num, str, str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? null : list, (i2 & 128) != 0 ? false : z, str5, (i2 & 512) != 0 ? null : list2);
    }

    public final int getStatus() {
        return this.status;
    }

    public final Integer getBitmaskId() {
        return this.bitmaskId;
    }

    public final String getIosSKU() {
        return this.iosSKU;
    }

    public final String getAndroidSKU() {
        return this.androidSKU;
    }

    public final String getPurchasedDate() {
        return this.purchasedDate;
    }

    public final String getUploadedDate() {
        return this.uploadedDate;
    }

    public final List<Integer> getBitPositionList() {
        return this.bitPositionList;
    }

    public final boolean isAppOnlyFeature() {
        return this.isAppOnlyFeature;
    }

    public final String getFeatureName() {
        return this.featureName;
    }

    public final List<String> getRequiredHardware() {
        return this.requiredHardware;
    }
}
