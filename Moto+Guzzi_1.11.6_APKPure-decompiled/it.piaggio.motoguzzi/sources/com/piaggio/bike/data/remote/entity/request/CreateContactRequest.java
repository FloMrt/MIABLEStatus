package com.piaggio.bike.data.remote.entity.request;

import com.facebook.appevents.UserDataStore;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateContactRequest.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jy\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010(\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006-"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/request/CreateContactRequest;", "", "contactID", "", "contactOrigin", "originDataLastChgUTCDateTime", "", "isConsumer", "", "language", "firstName", "lastName", UserDataStore.COUNTRY, "emailAddress", "mobileNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContactID", "()Ljava/lang/String;", "getContactOrigin", "getOriginDataLastChgUTCDateTime", "()J", "()Z", "getLanguage", "getFirstName", "getLastName", "getCountry", "getEmailAddress", "getMobileNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CreateContactRequest {

    @SerializedName("ContactID")
    private final String contactID;

    @SerializedName("ContactOrigin")
    private final String contactOrigin;

    @SerializedName("Country")
    private final String country;

    @SerializedName("EmailAddress")
    private final String emailAddress;

    @SerializedName("FirstName")
    private final String firstName;

    @SerializedName("IsConsumer")
    private final boolean isConsumer;

    @SerializedName("Language")
    private final String language;

    @SerializedName("LastName")
    private final String lastName;

    @SerializedName("MobileNumber")
    private final String mobileNumber;

    @SerializedName("OriginDataLastChgUTCDateTime")
    private final long originDataLastChgUTCDateTime;

    public static /* synthetic */ CreateContactRequest copy$default(CreateContactRequest createContactRequest, String str, String str2, long j, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = createContactRequest.contactID;
        }
        if ((i & 2) != 0) {
            str2 = createContactRequest.contactOrigin;
        }
        if ((i & 4) != 0) {
            j = createContactRequest.originDataLastChgUTCDateTime;
        }
        if ((i & 8) != 0) {
            z = createContactRequest.isConsumer;
        }
        if ((i & 16) != 0) {
            str3 = createContactRequest.language;
        }
        if ((i & 32) != 0) {
            str4 = createContactRequest.firstName;
        }
        if ((i & 64) != 0) {
            str5 = createContactRequest.lastName;
        }
        if ((i & 128) != 0) {
            str6 = createContactRequest.country;
        }
        if ((i & 256) != 0) {
            str7 = createContactRequest.emailAddress;
        }
        if ((i & 512) != 0) {
            str8 = createContactRequest.mobileNumber;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str6;
        String str12 = str4;
        boolean z2 = z;
        long j2 = j;
        return createContactRequest.copy(str, str2, j2, z2, str3, str12, str5, str11, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContactID() {
        return this.contactID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContactOrigin() {
        return this.contactOrigin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getOriginDataLastChgUTCDateTime() {
        return this.originDataLastChgUTCDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsConsumer() {
        return this.isConsumer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final CreateContactRequest copy(String contactID, String contactOrigin, long originDataLastChgUTCDateTime, boolean isConsumer, String language, String firstName, String lastName, String country, String emailAddress, String mobileNumber) {
        Intrinsics.checkNotNullParameter(contactID, "contactID");
        Intrinsics.checkNotNullParameter(contactOrigin, "contactOrigin");
        return new CreateContactRequest(contactID, contactOrigin, originDataLastChgUTCDateTime, isConsumer, language, firstName, lastName, country, emailAddress, mobileNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateContactRequest)) {
            return false;
        }
        CreateContactRequest createContactRequest = (CreateContactRequest) other;
        return Intrinsics.areEqual(this.contactID, createContactRequest.contactID) && Intrinsics.areEqual(this.contactOrigin, createContactRequest.contactOrigin) && this.originDataLastChgUTCDateTime == createContactRequest.originDataLastChgUTCDateTime && this.isConsumer == createContactRequest.isConsumer && Intrinsics.areEqual(this.language, createContactRequest.language) && Intrinsics.areEqual(this.firstName, createContactRequest.firstName) && Intrinsics.areEqual(this.lastName, createContactRequest.lastName) && Intrinsics.areEqual(this.country, createContactRequest.country) && Intrinsics.areEqual(this.emailAddress, createContactRequest.emailAddress) && Intrinsics.areEqual(this.mobileNumber, createContactRequest.mobileNumber);
    }

    public int hashCode() {
        int iHashCode = ((((((this.contactID.hashCode() * 31) + this.contactOrigin.hashCode()) * 31) + Long.hashCode(this.originDataLastChgUTCDateTime)) * 31) + Boolean.hashCode(this.isConsumer)) * 31;
        String str = this.language;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.firstName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lastName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.country;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.emailAddress;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.mobileNumber;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "CreateContactRequest(contactID=" + this.contactID + ", contactOrigin=" + this.contactOrigin + ", originDataLastChgUTCDateTime=" + this.originDataLastChgUTCDateTime + ", isConsumer=" + this.isConsumer + ", language=" + this.language + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", country=" + this.country + ", emailAddress=" + this.emailAddress + ", mobileNumber=" + this.mobileNumber + Constants.CLOSER;
    }

    public CreateContactRequest(String contactID, String contactOrigin, long j, boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(contactID, "contactID");
        Intrinsics.checkNotNullParameter(contactOrigin, "contactOrigin");
        this.contactID = contactID;
        this.contactOrigin = contactOrigin;
        this.originDataLastChgUTCDateTime = j;
        this.isConsumer = z;
        this.language = str;
        this.firstName = str2;
        this.lastName = str3;
        this.country = str4;
        this.emailAddress = str5;
        this.mobileNumber = str6;
    }

    public /* synthetic */ CreateContactRequest(String str, String str2, long j, boolean z, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, (i & 8) != 0 ? true : z, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8);
    }

    public final String getContactID() {
        return this.contactID;
    }

    public final String getContactOrigin() {
        return this.contactOrigin;
    }

    public final long getOriginDataLastChgUTCDateTime() {
        return this.originDataLastChgUTCDateTime;
    }

    public final boolean isConsumer() {
        return this.isConsumer;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final String getMobileNumber() {
        return this.mobileNumber;
    }
}
