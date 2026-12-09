package com.piaggio.bike.ui.sos.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.piaggio.bike.database.entities.SosConnectionEntity;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosConnection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0002GHB_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u000e\u0010\u0012J\u0018\u0010/\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u000202H\u0016J\u0010\u00104\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010\u0003J\u0010\u00106\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u000bHÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010(Jx\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010AJ\u0014\u0010B\u001a\u00020\r2\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0083\u0004J\n\u0010E\u001a\u000202HÖ\u0081\u0004J\n\u0010F\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0011\u0010,\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b.\u0010-¨\u0006I"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosConnection;", "Landroid/os/Parcelable;", "id", "", "senderName", "senderEmail", "recipientName", "recipientEmail", "recipientPhone", "recipientRelationship", "status", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;", "primaryContact", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;Ljava/lang/Boolean;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getSenderName", "setSenderName", "getSenderEmail", "setSenderEmail", "getRecipientName", "setRecipientName", "getRecipientEmail", "setRecipientEmail", "getRecipientPhone", "setRecipientPhone", "getRecipientRelationship", "setRecipientRelationship", "getStatus", "()Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;", "setStatus", "(Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;)V", "getPrimaryContact", "()Ljava/lang/Boolean;", "setPrimaryContact", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isAccepted", "()Z", "isPending", "writeToParcel", "", "flags", "", "describeContents", "isContact", "currentUserEmail", "isRequest", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;Ljava/lang/Boolean;)Lcom/piaggio/bike/ui/sos/model/SosConnection;", "equals", "other", "", "hashCode", "toString", "CREATOR", "Status", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SosConnection implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String id;
    private Boolean primaryContact;
    private String recipientEmail;
    private String recipientName;
    private String recipientPhone;
    private String recipientRelationship;
    private String senderEmail;
    private String senderName;
    private Status status;

    public static /* synthetic */ SosConnection copy$default(SosConnection sosConnection, String str, String str2, String str3, String str4, String str5, String str6, String str7, Status status, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sosConnection.id;
        }
        if ((i & 2) != 0) {
            str2 = sosConnection.senderName;
        }
        if ((i & 4) != 0) {
            str3 = sosConnection.senderEmail;
        }
        if ((i & 8) != 0) {
            str4 = sosConnection.recipientName;
        }
        if ((i & 16) != 0) {
            str5 = sosConnection.recipientEmail;
        }
        if ((i & 32) != 0) {
            str6 = sosConnection.recipientPhone;
        }
        if ((i & 64) != 0) {
            str7 = sosConnection.recipientRelationship;
        }
        if ((i & 128) != 0) {
            status = sosConnection.status;
        }
        if ((i & 256) != 0) {
            bool = sosConnection.primaryContact;
        }
        Status status2 = status;
        Boolean bool2 = bool;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return sosConnection.copy(str, str2, str11, str4, str10, str8, str9, status2, bool2);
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
    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getPrimaryContact() {
        return this.primaryContact;
    }

    public final SosConnection copy(String id, String senderName, String senderEmail, String recipientName, String recipientEmail, String recipientPhone, String recipientRelationship, Status status, Boolean primaryContact) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new SosConnection(id, senderName, senderEmail, recipientName, recipientEmail, recipientPhone, recipientRelationship, status, primaryContact);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SosConnection)) {
            return false;
        }
        SosConnection sosConnection = (SosConnection) other;
        return Intrinsics.areEqual(this.id, sosConnection.id) && Intrinsics.areEqual(this.senderName, sosConnection.senderName) && Intrinsics.areEqual(this.senderEmail, sosConnection.senderEmail) && Intrinsics.areEqual(this.recipientName, sosConnection.recipientName) && Intrinsics.areEqual(this.recipientEmail, sosConnection.recipientEmail) && Intrinsics.areEqual(this.recipientPhone, sosConnection.recipientPhone) && Intrinsics.areEqual(this.recipientRelationship, sosConnection.recipientRelationship) && Intrinsics.areEqual(this.status, sosConnection.status) && Intrinsics.areEqual(this.primaryContact, sosConnection.primaryContact);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.senderName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.senderEmail;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.recipientName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.recipientEmail;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.recipientPhone;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.recipientRelationship;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.status.hashCode()) * 31;
        Boolean bool = this.primaryContact;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SosConnection(id=" + this.id + ", senderName=" + this.senderName + ", senderEmail=" + this.senderEmail + ", recipientName=" + this.recipientName + ", recipientEmail=" + this.recipientEmail + ", recipientPhone=" + this.recipientPhone + ", recipientRelationship=" + this.recipientRelationship + ", status=" + this.status + ", primaryContact=" + this.primaryContact + Constants.CLOSER;
    }

    public SosConnection(String str, String str2, String str3, String str4, String str5, String str6, String str7, Status status, Boolean bool) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = str;
        this.senderName = str2;
        this.senderEmail = str3;
        this.recipientName = str4;
        this.recipientEmail = str5;
        this.recipientPhone = str6;
        this.recipientRelationship = str7;
        this.status = status;
        this.primaryContact = bool;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final String getSenderName() {
        return this.senderName;
    }

    public final void setSenderName(String str) {
        this.senderName = str;
    }

    public final String getSenderEmail() {
        return this.senderEmail;
    }

    public final void setSenderEmail(String str) {
        this.senderEmail = str;
    }

    public final String getRecipientName() {
        return this.recipientName;
    }

    public final void setRecipientName(String str) {
        this.recipientName = str;
    }

    public final String getRecipientEmail() {
        return this.recipientEmail;
    }

    public final void setRecipientEmail(String str) {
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

    public final Status getStatus() {
        return this.status;
    }

    public final void setStatus(Status status) {
        Intrinsics.checkNotNullParameter(status, "<set-?>");
        this.status = status;
    }

    public final Boolean getPrimaryContact() {
        return this.primaryContact;
    }

    public final void setPrimaryContact(Boolean bool) {
        this.primaryContact = bool;
    }

    public final boolean isAccepted() {
        return Intrinsics.areEqual(this.status, Status.Accepted.INSTANCE);
    }

    public final boolean isPending() {
        return Intrinsics.areEqual(this.status, Status.Pending.INSTANCE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosConnection(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), Status.INSTANCE.convertFromValue(parcel.readString()), Boolean.valueOf(parcel.readInt() == 1));
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.senderName);
        parcel.writeString(this.senderEmail);
        parcel.writeString(this.recipientName);
        parcel.writeString(this.recipientEmail);
        parcel.writeString(this.recipientPhone);
        parcel.writeString(this.recipientRelationship);
        parcel.writeString(this.status.getValue());
        parcel.writeInt(Intrinsics.areEqual((Object) this.primaryContact, (Object) true) ? 1 : 0);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.model.SosConnection$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SosConnection.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosConnection$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/piaggio/bike/ui/sos/model/SosConnection;", "convertFromDatabaseEntity", "entity", "Lcom/piaggio/bike/database/entities/SosConnectionEntity;", "convertToDatabaseEntity", "sosConnection", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<SosConnection> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SosConnection createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SosConnection(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SosConnection[] newArray(int size) {
            return new SosConnection[size];
        }

        public final SosConnection convertFromDatabaseEntity(SosConnectionEntity entity) {
            Intrinsics.checkNotNullParameter(entity, "entity");
            return new SosConnection(entity.getId(), entity.getSenderName(), entity.getSenderEmail(), entity.getRecipientName(), entity.getRecipientEmail(), entity.getRecipientPhone(), entity.getRecipientRelationship(), Status.INSTANCE.convertFromValue(entity.getStatus()), entity.getPrimaryContact());
        }

        public final SosConnectionEntity convertToDatabaseEntity(SosConnection sosConnection) {
            Intrinsics.checkNotNullParameter(sosConnection, "sosConnection");
            String id = sosConnection.getId();
            Intrinsics.checkNotNull(id);
            String senderName = sosConnection.getSenderName();
            Intrinsics.checkNotNull(senderName);
            String senderEmail = sosConnection.getSenderEmail();
            Intrinsics.checkNotNull(senderEmail);
            String recipientName = sosConnection.getRecipientName();
            Intrinsics.checkNotNull(recipientName);
            String recipientEmail = sosConnection.getRecipientEmail();
            Intrinsics.checkNotNull(recipientEmail);
            return new SosConnectionEntity(id, senderName, senderEmail, recipientName, recipientEmail, sosConnection.getRecipientPhone(), sosConnection.getRecipientRelationship(), sosConnection.getStatus().getValue(), sosConnection.getPrimaryContact());
        }
    }

    public final boolean isContact(String currentUserEmail) {
        return currentUserEmail != null && Intrinsics.areEqual(this.senderEmail, currentUserEmail);
    }

    public final boolean isRequest(String currentUserEmail) {
        if (currentUserEmail == null || !Intrinsics.areEqual(this.recipientEmail, currentUserEmail)) {
            return false;
        }
        return isAccepted() || isPending();
    }

    /* JADX INFO: compiled from: SosConnection.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e2\u00020\u0001:\u0004\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "equals", "", "other", "Pending", "Accepted", "Declined", "Companion", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status$Accepted;", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status$Declined;", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status$Pending;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Status {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String value;

        public /* synthetic */ Status(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @JvmStatic
        public static final Status convertFromValue(String str) {
            return INSTANCE.convertFromValue(str);
        }

        /* JADX INFO: compiled from: SosConnection.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosConnection$Status$Pending;", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Pending extends Status {
            public static final Pending INSTANCE = new Pending();

            private Pending() {
                super("PENDING", null);
            }
        }

        private Status(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: compiled from: SosConnection.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosConnection$Status$Accepted;", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Accepted extends Status {
            public static final Accepted INSTANCE = new Accepted();

            private Accepted() {
                super("ACCEPTED", null);
            }
        }

        /* JADX INFO: compiled from: SosConnection.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosConnection$Status$Declined;", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Declined extends Status {
            public static final Declined INSTANCE = new Declined();

            private Declined() {
                super("DECLINED", null);
            }
        }

        /* JADX INFO: compiled from: SosConnection.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosConnection$Status$Companion;", "", "<init>", "()V", "convertFromValue", "Lcom/piaggio/bike/ui/sos/model/SosConnection$Status;", "value", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final Status convertFromValue(String value) {
                if (Intrinsics.areEqual(value, Accepted.INSTANCE.getValue())) {
                    return Accepted.INSTANCE;
                }
                return Intrinsics.areEqual(value, Declined.INSTANCE.getValue()) ? Declined.INSTANCE : Pending.INSTANCE;
            }
        }

        public boolean equals(Object other) {
            if (other instanceof Status) {
                return Intrinsics.areEqual(this.value, ((Status) other).value);
            }
            return super.equals(other);
        }
    }
}
