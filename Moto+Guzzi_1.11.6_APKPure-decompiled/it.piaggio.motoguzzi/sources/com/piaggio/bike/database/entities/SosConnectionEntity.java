package com.piaggio.bike.database.entities;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosConnectionEntity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\"Jn\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u00100J\u0014\u00101\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\"\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00066"}, d2 = {"Lcom/piaggio/bike/database/entities/SosConnectionEntity;", "", "id", "", "senderName", "senderEmail", "recipientName", "recipientEmail", "recipientPhone", "recipientRelationship", "status", "primaryContact", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getSenderName", "setSenderName", "getSenderEmail", "setSenderEmail", "getRecipientName", "setRecipientName", "getRecipientEmail", "setRecipientEmail", "getRecipientPhone", "setRecipientPhone", "getRecipientRelationship", "setRecipientRelationship", "getStatus", "setStatus", "getPrimaryContact", "()Ljava/lang/Boolean;", "setPrimaryContact", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/piaggio/bike/database/entities/SosConnectionEntity;", "equals", "other", "hashCode", "", "toString", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SosConnectionEntity {
    private String id;
    private Boolean primaryContact;
    private String recipientEmail;
    private String recipientName;
    private String recipientPhone;
    private String recipientRelationship;
    private String senderEmail;
    private String senderName;
    private String status;

    public static /* synthetic */ SosConnectionEntity copy$default(SosConnectionEntity sosConnectionEntity, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sosConnectionEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = sosConnectionEntity.senderName;
        }
        if ((i & 4) != 0) {
            str3 = sosConnectionEntity.senderEmail;
        }
        if ((i & 8) != 0) {
            str4 = sosConnectionEntity.recipientName;
        }
        if ((i & 16) != 0) {
            str5 = sosConnectionEntity.recipientEmail;
        }
        if ((i & 32) != 0) {
            str6 = sosConnectionEntity.recipientPhone;
        }
        if ((i & 64) != 0) {
            str7 = sosConnectionEntity.recipientRelationship;
        }
        if ((i & 128) != 0) {
            str8 = sosConnectionEntity.status;
        }
        if ((i & 256) != 0) {
            bool = sosConnectionEntity.primaryContact;
        }
        String str9 = str8;
        Boolean bool2 = bool;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return sosConnectionEntity.copy(str, str2, str13, str4, str12, str10, str11, str9, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSenderName() {
        return this.senderName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSenderEmail() {
        return this.senderEmail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRecipientName() {
        return this.recipientName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRecipientEmail() {
        return this.recipientEmail;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRecipientPhone() {
        return this.recipientPhone;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRecipientRelationship() {
        return this.recipientRelationship;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getPrimaryContact() {
        return this.primaryContact;
    }

    public final SosConnectionEntity copy(String id, String senderName, String senderEmail, String recipientName, String recipientEmail, String recipientPhone, String recipientRelationship, String status, Boolean primaryContact) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(senderName, "senderName");
        Intrinsics.checkNotNullParameter(senderEmail, "senderEmail");
        Intrinsics.checkNotNullParameter(recipientName, "recipientName");
        Intrinsics.checkNotNullParameter(recipientEmail, "recipientEmail");
        Intrinsics.checkNotNullParameter(status, "status");
        return new SosConnectionEntity(id, senderName, senderEmail, recipientName, recipientEmail, recipientPhone, recipientRelationship, status, primaryContact);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SosConnectionEntity)) {
            return false;
        }
        SosConnectionEntity sosConnectionEntity = (SosConnectionEntity) other;
        return Intrinsics.areEqual(this.id, sosConnectionEntity.id) && Intrinsics.areEqual(this.senderName, sosConnectionEntity.senderName) && Intrinsics.areEqual(this.senderEmail, sosConnectionEntity.senderEmail) && Intrinsics.areEqual(this.recipientName, sosConnectionEntity.recipientName) && Intrinsics.areEqual(this.recipientEmail, sosConnectionEntity.recipientEmail) && Intrinsics.areEqual(this.recipientPhone, sosConnectionEntity.recipientPhone) && Intrinsics.areEqual(this.recipientRelationship, sosConnectionEntity.recipientRelationship) && Intrinsics.areEqual(this.status, sosConnectionEntity.status) && Intrinsics.areEqual(this.primaryContact, sosConnectionEntity.primaryContact);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.senderName.hashCode()) * 31) + this.senderEmail.hashCode()) * 31) + this.recipientName.hashCode()) * 31) + this.recipientEmail.hashCode()) * 31;
        String str = this.recipientPhone;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.recipientRelationship;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.status.hashCode()) * 31;
        Boolean bool = this.primaryContact;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SosConnectionEntity(id=" + this.id + ", senderName=" + this.senderName + ", senderEmail=" + this.senderEmail + ", recipientName=" + this.recipientName + ", recipientEmail=" + this.recipientEmail + ", recipientPhone=" + this.recipientPhone + ", recipientRelationship=" + this.recipientRelationship + ", status=" + this.status + ", primaryContact=" + this.primaryContact + Constants.CLOSER;
    }

    public SosConnectionEntity(String id, String senderName, String senderEmail, String recipientName, String recipientEmail, String str, String str2, String status, Boolean bool) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(senderName, "senderName");
        Intrinsics.checkNotNullParameter(senderEmail, "senderEmail");
        Intrinsics.checkNotNullParameter(recipientName, "recipientName");
        Intrinsics.checkNotNullParameter(recipientEmail, "recipientEmail");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.senderName = senderName;
        this.senderEmail = senderEmail;
        this.recipientName = recipientName;
        this.recipientEmail = recipientEmail;
        this.recipientPhone = str;
        this.recipientRelationship = str2;
        this.status = status;
        this.primaryContact = bool;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final String getSenderName() {
        return this.senderName;
    }

    public final void setSenderName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.senderName = str;
    }

    public final String getSenderEmail() {
        return this.senderEmail;
    }

    public final void setSenderEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.senderEmail = str;
    }

    public final String getRecipientName() {
        return this.recipientName;
    }

    public final void setRecipientName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recipientName = str;
    }

    public final String getRecipientEmail() {
        return this.recipientEmail;
    }

    public final void setRecipientEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recipientEmail = str;
    }

    public final String getRecipientPhone() {
        return this.recipientPhone;
    }

    public final void setRecipientPhone(String str) {
        this.recipientPhone = str;
    }

    public final String getRecipientRelationship() {
        return this.recipientRelationship;
    }

    public final void setRecipientRelationship(String str) {
        this.recipientRelationship = str;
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
