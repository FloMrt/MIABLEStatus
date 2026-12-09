package com.piaggio.bike.data.remote.entity.response;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosConnectionEntity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u001fJ~\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010/J\u0014\u00100\u001a\u00020\u000e2\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u000203HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u001dR\"\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00065"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/response/SosConnectionEntity;", "", "id", "", "senderEmailAddress", "senderFirstName", "senderLastName", "recipientEmailAddress", "recipientFirstName", "recipientLastName", "recipientPhone", "recipientRelationship", "status", "primaryContact", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getSenderEmailAddress", "getSenderFirstName", "getSenderLastName", "getRecipientEmailAddress", "getRecipientFirstName", "getRecipientLastName", "getRecipientPhone", "getRecipientRelationship", "getStatus", "setStatus", "(Ljava/lang/String;)V", "getPrimaryContact", "()Ljava/lang/Boolean;", "setPrimaryContact", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/piaggio/bike/data/remote/entity/response/SosConnectionEntity;", "equals", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SosConnectionEntity {

    @SerializedName("id")
    private final String id;

    @SerializedName("primaryContact")
    private Boolean primaryContact;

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

    @SerializedName("senderLastName")
    private final String senderLastName;

    @SerializedName("status")
    private String status;

    public static /* synthetic */ SosConnectionEntity copy$default(SosConnectionEntity sosConnectionEntity, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sosConnectionEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = sosConnectionEntity.senderEmailAddress;
        }
        if ((i & 4) != 0) {
            str3 = sosConnectionEntity.senderFirstName;
        }
        if ((i & 8) != 0) {
            str4 = sosConnectionEntity.senderLastName;
        }
        if ((i & 16) != 0) {
            str5 = sosConnectionEntity.recipientEmailAddress;
        }
        if ((i & 32) != 0) {
            str6 = sosConnectionEntity.recipientFirstName;
        }
        if ((i & 64) != 0) {
            str7 = sosConnectionEntity.recipientLastName;
        }
        if ((i & 128) != 0) {
            str8 = sosConnectionEntity.recipientPhone;
        }
        if ((i & 256) != 0) {
            str9 = sosConnectionEntity.recipientRelationship;
        }
        if ((i & 512) != 0) {
            str10 = sosConnectionEntity.status;
        }
        if ((i & 1024) != 0) {
            bool = sosConnectionEntity.primaryContact;
        }
        String str11 = str10;
        Boolean bool2 = bool;
        String str12 = str8;
        String str13 = str9;
        String str14 = str6;
        String str15 = str7;
        String str16 = str5;
        String str17 = str3;
        return sosConnectionEntity.copy(str, str2, str17, str4, str16, str14, str15, str12, str13, str11, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getPrimaryContact() {
        return this.primaryContact;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSenderEmailAddress() {
        return this.senderEmailAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSenderFirstName() {
        return this.senderFirstName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSenderLastName() {
        return this.senderLastName;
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

    public final SosConnectionEntity copy(String id, String senderEmailAddress, String senderFirstName, String senderLastName, String recipientEmailAddress, String recipientFirstName, String recipientLastName, String recipientPhone, String recipientRelationship, String status, Boolean primaryContact) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(senderEmailAddress, "senderEmailAddress");
        Intrinsics.checkNotNullParameter(senderFirstName, "senderFirstName");
        Intrinsics.checkNotNullParameter(senderLastName, "senderLastName");
        Intrinsics.checkNotNullParameter(recipientEmailAddress, "recipientEmailAddress");
        Intrinsics.checkNotNullParameter(recipientFirstName, "recipientFirstName");
        Intrinsics.checkNotNullParameter(recipientLastName, "recipientLastName");
        Intrinsics.checkNotNullParameter(recipientPhone, "recipientPhone");
        Intrinsics.checkNotNullParameter(recipientRelationship, "recipientRelationship");
        Intrinsics.checkNotNullParameter(status, "status");
        return new SosConnectionEntity(id, senderEmailAddress, senderFirstName, senderLastName, recipientEmailAddress, recipientFirstName, recipientLastName, recipientPhone, recipientRelationship, status, primaryContact);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SosConnectionEntity)) {
            return false;
        }
        SosConnectionEntity sosConnectionEntity = (SosConnectionEntity) other;
        return Intrinsics.areEqual(this.id, sosConnectionEntity.id) && Intrinsics.areEqual(this.senderEmailAddress, sosConnectionEntity.senderEmailAddress) && Intrinsics.areEqual(this.senderFirstName, sosConnectionEntity.senderFirstName) && Intrinsics.areEqual(this.senderLastName, sosConnectionEntity.senderLastName) && Intrinsics.areEqual(this.recipientEmailAddress, sosConnectionEntity.recipientEmailAddress) && Intrinsics.areEqual(this.recipientFirstName, sosConnectionEntity.recipientFirstName) && Intrinsics.areEqual(this.recipientLastName, sosConnectionEntity.recipientLastName) && Intrinsics.areEqual(this.recipientPhone, sosConnectionEntity.recipientPhone) && Intrinsics.areEqual(this.recipientRelationship, sosConnectionEntity.recipientRelationship) && Intrinsics.areEqual(this.status, sosConnectionEntity.status) && Intrinsics.areEqual(this.primaryContact, sosConnectionEntity.primaryContact);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.id.hashCode() * 31) + this.senderEmailAddress.hashCode()) * 31) + this.senderFirstName.hashCode()) * 31) + this.senderLastName.hashCode()) * 31) + this.recipientEmailAddress.hashCode()) * 31) + this.recipientFirstName.hashCode()) * 31) + this.recipientLastName.hashCode()) * 31) + this.recipientPhone.hashCode()) * 31) + this.recipientRelationship.hashCode()) * 31) + this.status.hashCode()) * 31;
        Boolean bool = this.primaryContact;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "SosConnectionEntity(id=" + this.id + ", senderEmailAddress=" + this.senderEmailAddress + ", senderFirstName=" + this.senderFirstName + ", senderLastName=" + this.senderLastName + ", recipientEmailAddress=" + this.recipientEmailAddress + ", recipientFirstName=" + this.recipientFirstName + ", recipientLastName=" + this.recipientLastName + ", recipientPhone=" + this.recipientPhone + ", recipientRelationship=" + this.recipientRelationship + ", status=" + this.status + ", primaryContact=" + this.primaryContact + Constants.CLOSER;
    }

    public SosConnectionEntity(String id, String senderEmailAddress, String senderFirstName, String senderLastName, String recipientEmailAddress, String recipientFirstName, String recipientLastName, String recipientPhone, String recipientRelationship, String status, Boolean bool) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(senderEmailAddress, "senderEmailAddress");
        Intrinsics.checkNotNullParameter(senderFirstName, "senderFirstName");
        Intrinsics.checkNotNullParameter(senderLastName, "senderLastName");
        Intrinsics.checkNotNullParameter(recipientEmailAddress, "recipientEmailAddress");
        Intrinsics.checkNotNullParameter(recipientFirstName, "recipientFirstName");
        Intrinsics.checkNotNullParameter(recipientLastName, "recipientLastName");
        Intrinsics.checkNotNullParameter(recipientPhone, "recipientPhone");
        Intrinsics.checkNotNullParameter(recipientRelationship, "recipientRelationship");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.senderEmailAddress = senderEmailAddress;
        this.senderFirstName = senderFirstName;
        this.senderLastName = senderLastName;
        this.recipientEmailAddress = recipientEmailAddress;
        this.recipientFirstName = recipientFirstName;
        this.recipientLastName = recipientLastName;
        this.recipientPhone = recipientPhone;
        this.recipientRelationship = recipientRelationship;
        this.status = status;
        this.primaryContact = bool;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSenderEmailAddress() {
        return this.senderEmailAddress;
    }

    public final String getSenderFirstName() {
        return this.senderFirstName;
    }

    public final String getSenderLastName() {
        return this.senderLastName;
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

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public final Boolean getPrimaryContact() {
        return this.primaryContact;
    }

    public final void setPrimaryContact(Boolean bool) {
        this.primaryContact = bool;
    }
}
