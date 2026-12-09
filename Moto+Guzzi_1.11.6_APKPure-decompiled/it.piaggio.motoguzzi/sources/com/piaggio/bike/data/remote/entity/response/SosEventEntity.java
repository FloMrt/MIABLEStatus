package com.piaggio.bike.data.remote.entity.response;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosEventEntity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J¡\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020:HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016¨\u0006<"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/response/SosEventEntity;", "", "brand", "", "id", "latitude", "", "longitude", "recipientEmailAddress", "recipientFirstName", "recipientLastName", "recipientPhone", "recipientRelationship", "senderEmailAddress", "senderPhone", "senderFirstName", "senderLastName", "senderGigyaID", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBrand", "()Ljava/lang/String;", "getId", "getLatitude", "()D", "getLongitude", "getRecipientEmailAddress", "getRecipientFirstName", "getRecipientLastName", "getRecipientPhone", "getRecipientRelationship", "getSenderEmailAddress", "getSenderPhone", "getSenderFirstName", "getSenderLastName", "getSenderGigyaID", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SosEventEntity {

    @SerializedName("brand")
    private final String brand;

    @SerializedName("id")
    private final String id;

    @SerializedName("latitude")
    private final double latitude;

    @SerializedName("longitude")
    private final double longitude;

    @SerializedName("recipientEmailAddress")
    private final String recipientEmailAddress;

    @SerializedName("recipientFirstName")
    private final String recipientFirstName;

    @SerializedName("recipientLastName")
    private final String recipientLastName;

    @SerializedName("recipientPhone")
    private final String recipientPhone;

    @SerializedName("recipientRelationship")
    private final String recipientRelationship;

    @SerializedName("senderEmailAddress")
    private final String senderEmailAddress;

    @SerializedName("senderFirstName")
    private final String senderFirstName;

    @SerializedName("senderGigyaID")
    private final String senderGigyaID;

    @SerializedName("senderLastName")
    private final String senderLastName;

    @SerializedName("senderPhone")
    private final String senderPhone;

    @SerializedName("status")
    private final String status;

    public static /* synthetic */ SosEventEntity copy$default(SosEventEntity sosEventEntity, String str, String str2, double d, double d2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, Object obj) {
        String str14 = (i & 1) != 0 ? sosEventEntity.brand : str;
        return sosEventEntity.copy(str14, (i & 2) != 0 ? sosEventEntity.id : str2, (i & 4) != 0 ? sosEventEntity.latitude : d, (i & 8) != 0 ? sosEventEntity.longitude : d2, (i & 16) != 0 ? sosEventEntity.recipientEmailAddress : str3, (i & 32) != 0 ? sosEventEntity.recipientFirstName : str4, (i & 64) != 0 ? sosEventEntity.recipientLastName : str5, (i & 128) != 0 ? sosEventEntity.recipientPhone : str6, (i & 256) != 0 ? sosEventEntity.recipientRelationship : str7, (i & 512) != 0 ? sosEventEntity.senderEmailAddress : str8, (i & 1024) != 0 ? sosEventEntity.senderPhone : str9, (i & 2048) != 0 ? sosEventEntity.senderFirstName : str10, (i & 4096) != 0 ? sosEventEntity.senderLastName : str11, (i & 8192) != 0 ? sosEventEntity.senderGigyaID : str12, (i & 16384) != 0 ? sosEventEntity.status : str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSenderEmailAddress() {
        return this.senderEmailAddress;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSenderPhone() {
        return this.senderPhone;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSenderFirstName() {
        return this.senderFirstName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSenderLastName() {
        return this.senderLastName;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSenderGigyaID() {
        return this.senderGigyaID;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRecipientEmailAddress() {
        return this.recipientEmailAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRecipientFirstName() {
        return this.recipientFirstName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRecipientLastName() {
        return this.recipientLastName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRecipientPhone() {
        return this.recipientPhone;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRecipientRelationship() {
        return this.recipientRelationship;
    }

    public final SosEventEntity copy(String brand, String id, double latitude, double longitude, String recipientEmailAddress, String recipientFirstName, String recipientLastName, String recipientPhone, String recipientRelationship, String senderEmailAddress, String senderPhone, String senderFirstName, String senderLastName, String senderGigyaID, String status) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(recipientEmailAddress, "recipientEmailAddress");
        Intrinsics.checkNotNullParameter(recipientFirstName, "recipientFirstName");
        Intrinsics.checkNotNullParameter(recipientLastName, "recipientLastName");
        Intrinsics.checkNotNullParameter(recipientPhone, "recipientPhone");
        Intrinsics.checkNotNullParameter(recipientRelationship, "recipientRelationship");
        Intrinsics.checkNotNullParameter(senderEmailAddress, "senderEmailAddress");
        Intrinsics.checkNotNullParameter(senderFirstName, "senderFirstName");
        Intrinsics.checkNotNullParameter(senderLastName, "senderLastName");
        Intrinsics.checkNotNullParameter(senderGigyaID, "senderGigyaID");
        Intrinsics.checkNotNullParameter(status, "status");
        return new SosEventEntity(brand, id, latitude, longitude, recipientEmailAddress, recipientFirstName, recipientLastName, recipientPhone, recipientRelationship, senderEmailAddress, senderPhone, senderFirstName, senderLastName, senderGigyaID, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SosEventEntity)) {
            return false;
        }
        SosEventEntity sosEventEntity = (SosEventEntity) other;
        return Intrinsics.areEqual(this.brand, sosEventEntity.brand) && Intrinsics.areEqual(this.id, sosEventEntity.id) && Double.compare(this.latitude, sosEventEntity.latitude) == 0 && Double.compare(this.longitude, sosEventEntity.longitude) == 0 && Intrinsics.areEqual(this.recipientEmailAddress, sosEventEntity.recipientEmailAddress) && Intrinsics.areEqual(this.recipientFirstName, sosEventEntity.recipientFirstName) && Intrinsics.areEqual(this.recipientLastName, sosEventEntity.recipientLastName) && Intrinsics.areEqual(this.recipientPhone, sosEventEntity.recipientPhone) && Intrinsics.areEqual(this.recipientRelationship, sosEventEntity.recipientRelationship) && Intrinsics.areEqual(this.senderEmailAddress, sosEventEntity.senderEmailAddress) && Intrinsics.areEqual(this.senderPhone, sosEventEntity.senderPhone) && Intrinsics.areEqual(this.senderFirstName, sosEventEntity.senderFirstName) && Intrinsics.areEqual(this.senderLastName, sosEventEntity.senderLastName) && Intrinsics.areEqual(this.senderGigyaID, sosEventEntity.senderGigyaID) && Intrinsics.areEqual(this.status, sosEventEntity.status);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.brand.hashCode() * 31) + this.id.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31) + this.recipientEmailAddress.hashCode()) * 31) + this.recipientFirstName.hashCode()) * 31) + this.recipientLastName.hashCode()) * 31) + this.recipientPhone.hashCode()) * 31) + this.recipientRelationship.hashCode()) * 31) + this.senderEmailAddress.hashCode()) * 31;
        String str = this.senderPhone;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.senderFirstName.hashCode()) * 31) + this.senderLastName.hashCode()) * 31) + this.senderGigyaID.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "SosEventEntity(brand=" + this.brand + ", id=" + this.id + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", recipientEmailAddress=" + this.recipientEmailAddress + ", recipientFirstName=" + this.recipientFirstName + ", recipientLastName=" + this.recipientLastName + ", recipientPhone=" + this.recipientPhone + ", recipientRelationship=" + this.recipientRelationship + ", senderEmailAddress=" + this.senderEmailAddress + ", senderPhone=" + this.senderPhone + ", senderFirstName=" + this.senderFirstName + ", senderLastName=" + this.senderLastName + ", senderGigyaID=" + this.senderGigyaID + ", status=" + this.status + Constants.CLOSER;
    }

    public SosEventEntity(String brand, String id, double d, double d2, String recipientEmailAddress, String recipientFirstName, String recipientLastName, String recipientPhone, String recipientRelationship, String senderEmailAddress, String str, String senderFirstName, String senderLastName, String senderGigyaID, String status) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(recipientEmailAddress, "recipientEmailAddress");
        Intrinsics.checkNotNullParameter(recipientFirstName, "recipientFirstName");
        Intrinsics.checkNotNullParameter(recipientLastName, "recipientLastName");
        Intrinsics.checkNotNullParameter(recipientPhone, "recipientPhone");
        Intrinsics.checkNotNullParameter(recipientRelationship, "recipientRelationship");
        Intrinsics.checkNotNullParameter(senderEmailAddress, "senderEmailAddress");
        Intrinsics.checkNotNullParameter(senderFirstName, "senderFirstName");
        Intrinsics.checkNotNullParameter(senderLastName, "senderLastName");
        Intrinsics.checkNotNullParameter(senderGigyaID, "senderGigyaID");
        Intrinsics.checkNotNullParameter(status, "status");
        this.brand = brand;
        this.id = id;
        this.latitude = d;
        this.longitude = d2;
        this.recipientEmailAddress = recipientEmailAddress;
        this.recipientFirstName = recipientFirstName;
        this.recipientLastName = recipientLastName;
        this.recipientPhone = recipientPhone;
        this.recipientRelationship = recipientRelationship;
        this.senderEmailAddress = senderEmailAddress;
        this.senderPhone = str;
        this.senderFirstName = senderFirstName;
        this.senderLastName = senderLastName;
        this.senderGigyaID = senderGigyaID;
        this.status = status;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getId() {
        return this.id;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getRecipientEmailAddress() {
        return this.recipientEmailAddress;
    }

    public final String getRecipientFirstName() {
        return this.recipientFirstName;
    }

    public final String getRecipientLastName() {
        return this.recipientLastName;
    }

    public final String getRecipientPhone() {
        return this.recipientPhone;
    }

    public final String getRecipientRelationship() {
        return this.recipientRelationship;
    }

    public final String getSenderEmailAddress() {
        return this.senderEmailAddress;
    }

    public final String getSenderPhone() {
        return this.senderPhone;
    }

    public final String getSenderFirstName() {
        return this.senderFirstName;
    }

    public final String getSenderLastName() {
        return this.senderLastName;
    }

    public final String getSenderGigyaID() {
        return this.senderGigyaID;
    }

    public final String getStatus() {
        return this.status;
    }
}
