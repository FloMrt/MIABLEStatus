package com.piaggio.bike.data.remote.entity.request;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateSosConnectionRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/CreateSosConnectionRequest;", "", "email", "", "firstName", "lastName", "phone", "relationship", "primaryContact", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getEmail", "()Ljava/lang/String;", "getFirstName", "getLastName", "getPhone", "getRelationship", "getPrimaryContact", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/piaggio/bike/data/remote/entity/request/CreateSosConnectionRequest;", "equals", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateSosConnectionRequest {

    @SerializedName("recipientEmailAddress")
    private final String email;

    @SerializedName("recipientFirstName")
    private final String firstName;

    @SerializedName("recipientLastName")
    private final String lastName;

    @SerializedName("recipientPhone")
    private final String phone;

    @SerializedName("primaryContact")
    private final Boolean primaryContact;

    @SerializedName("recipientRelationship")
    private final String relationship;

    public static /* synthetic */ CreateSosConnectionRequest copy$default(CreateSosConnectionRequest createSosConnectionRequest, String str, String str2, String str3, String str4, String str5, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createSosConnectionRequest.email;
        }
        if ((i & 2) != 0) {
            str2 = createSosConnectionRequest.firstName;
        }
        if ((i & 4) != 0) {
            str3 = createSosConnectionRequest.lastName;
        }
        if ((i & 8) != 0) {
            str4 = createSosConnectionRequest.phone;
        }
        if ((i & 16) != 0) {
            str5 = createSosConnectionRequest.relationship;
        }
        if ((i & 32) != 0) {
            bool = createSosConnectionRequest.primaryContact;
        }
        String str6 = str5;
        Boolean bool2 = bool;
        return createSosConnectionRequest.copy(str, str2, str3, str4, str6, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRelationship() {
        return this.relationship;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getPrimaryContact() {
        return this.primaryContact;
    }

    public final CreateSosConnectionRequest copy(String email, String firstName, String lastName, String phone, String relationship, Boolean primaryContact) {
        return new CreateSosConnectionRequest(email, firstName, lastName, phone, relationship, primaryContact);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateSosConnectionRequest)) {
            return false;
        }
        CreateSosConnectionRequest createSosConnectionRequest = (CreateSosConnectionRequest) other;
        return Intrinsics.areEqual(this.email, createSosConnectionRequest.email) && Intrinsics.areEqual(this.firstName, createSosConnectionRequest.firstName) && Intrinsics.areEqual(this.lastName, createSosConnectionRequest.lastName) && Intrinsics.areEqual(this.phone, createSosConnectionRequest.phone) && Intrinsics.areEqual(this.relationship, createSosConnectionRequest.relationship) && Intrinsics.areEqual(this.primaryContact, createSosConnectionRequest.primaryContact);
    }

    public int hashCode() {
        String str = this.email;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.firstName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.phone;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.relationship;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.primaryContact;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "CreateSosConnectionRequest(email=" + this.email + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", phone=" + this.phone + ", relationship=" + this.relationship + ", primaryContact=" + this.primaryContact + Constants.CLOSER;
    }

    public CreateSosConnectionRequest(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        this.email = str;
        this.firstName = str2;
        this.lastName = str3;
        this.phone = str4;
        this.relationship = str5;
        this.primaryContact = bool;
    }

    public /* synthetic */ CreateSosConnectionRequest(String str, String str2, String str3, String str4, String str5, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : bool);
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getRelationship() {
        return this.relationship;
    }

    public final Boolean getPrimaryContact() {
        return this.primaryContact;
    }
}
