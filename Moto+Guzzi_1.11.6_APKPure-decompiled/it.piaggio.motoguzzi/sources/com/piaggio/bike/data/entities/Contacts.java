package com.piaggio.bike.data.entities;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/entities/Contacts;", "", "contactsUrl", "", "customerServicePhoneNumber", "roadAssistancePhoneNumber", "roadAssistanceAbroadPhoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContactsUrl", "()Ljava/lang/String;", "getCustomerServicePhoneNumber", "getRoadAssistancePhoneNumber", "getRoadAssistanceAbroadPhoneNumber", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Contacts {

    @SerializedName("contacts_url")
    private final String contactsUrl;

    @SerializedName("customer_service_phone_number")
    private final String customerServicePhoneNumber;

    @SerializedName("road_assistance_abroad_phone_number")
    private final String roadAssistanceAbroadPhoneNumber;

    @SerializedName("road_assistance_phone_number")
    private final String roadAssistancePhoneNumber;

    public static /* synthetic */ Contacts copy$default(Contacts contacts, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contacts.contactsUrl;
        }
        if ((i & 2) != 0) {
            str2 = contacts.customerServicePhoneNumber;
        }
        if ((i & 4) != 0) {
            str3 = contacts.roadAssistancePhoneNumber;
        }
        if ((i & 8) != 0) {
            str4 = contacts.roadAssistanceAbroadPhoneNumber;
        }
        return contacts.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContactsUrl() {
        return this.contactsUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomerServicePhoneNumber() {
        return this.customerServicePhoneNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRoadAssistancePhoneNumber() {
        return this.roadAssistancePhoneNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRoadAssistanceAbroadPhoneNumber() {
        return this.roadAssistanceAbroadPhoneNumber;
    }

    public final Contacts copy(String contactsUrl, String customerServicePhoneNumber, String roadAssistancePhoneNumber, String roadAssistanceAbroadPhoneNumber) {
        Intrinsics.checkNotNullParameter(contactsUrl, "contactsUrl");
        return new Contacts(contactsUrl, customerServicePhoneNumber, roadAssistancePhoneNumber, roadAssistanceAbroadPhoneNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contacts)) {
            return false;
        }
        Contacts contacts = (Contacts) other;
        return Intrinsics.areEqual(this.contactsUrl, contacts.contactsUrl) && Intrinsics.areEqual(this.customerServicePhoneNumber, contacts.customerServicePhoneNumber) && Intrinsics.areEqual(this.roadAssistancePhoneNumber, contacts.roadAssistancePhoneNumber) && Intrinsics.areEqual(this.roadAssistanceAbroadPhoneNumber, contacts.roadAssistanceAbroadPhoneNumber);
    }

    public int hashCode() {
        int iHashCode = this.contactsUrl.hashCode() * 31;
        String str = this.customerServicePhoneNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.roadAssistancePhoneNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.roadAssistanceAbroadPhoneNumber;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "Contacts(contactsUrl=" + this.contactsUrl + ", customerServicePhoneNumber=" + this.customerServicePhoneNumber + ", roadAssistancePhoneNumber=" + this.roadAssistancePhoneNumber + ", roadAssistanceAbroadPhoneNumber=" + this.roadAssistanceAbroadPhoneNumber + Constants.CLOSER;
    }

    public Contacts(String contactsUrl, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(contactsUrl, "contactsUrl");
        this.contactsUrl = contactsUrl;
        this.customerServicePhoneNumber = str;
        this.roadAssistancePhoneNumber = str2;
        this.roadAssistanceAbroadPhoneNumber = str3;
    }

    public final String getContactsUrl() {
        return this.contactsUrl;
    }

    public final String getCustomerServicePhoneNumber() {
        return this.customerServicePhoneNumber;
    }

    public final String getRoadAssistancePhoneNumber() {
        return this.roadAssistancePhoneNumber;
    }

    public final String getRoadAssistanceAbroadPhoneNumber() {
        return this.roadAssistanceAbroadPhoneNumber;
    }
}
