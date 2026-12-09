package com.piaggio.bike.ui.sos.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosSafeEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u001bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003JQ\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0014\u0010&\u001a\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020%HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u00060"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosSafeEvent;", "Landroid/os/Parcelable;", "senderFullName", "", "senderEmail", "alertId", "senderId", "latitude", "", "longitude", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/util/Date;)V", "getSenderFullName", "()Ljava/lang/String;", "getSenderEmail", "getAlertId", "getSenderId", "getLatitude", "()D", "getLongitude", "getCreatedAt", "()Ljava/util/Date;", "isValidSafeEvent", "", "toSosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SosSafeEvent implements Parcelable {
    public static final Parcelable.Creator<SosSafeEvent> CREATOR = new Creator();
    private final String alertId;
    private final Date createdAt;
    private final double latitude;
    private final double longitude;
    private final String senderEmail;
    private final String senderFullName;
    private final String senderId;

    /* JADX INFO: compiled from: SosSafeEvent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SosSafeEvent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SosSafeEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SosSafeEvent(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), (Date) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SosSafeEvent[] newArray(int i) {
            return new SosSafeEvent[i];
        }
    }

    public static /* synthetic */ SosSafeEvent copy$default(SosSafeEvent sosSafeEvent, String str, String str2, String str3, String str4, double d, double d2, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sosSafeEvent.senderFullName;
        }
        if ((i & 2) != 0) {
            str2 = sosSafeEvent.senderEmail;
        }
        if ((i & 4) != 0) {
            str3 = sosSafeEvent.alertId;
        }
        if ((i & 8) != 0) {
            str4 = sosSafeEvent.senderId;
        }
        if ((i & 16) != 0) {
            d = sosSafeEvent.latitude;
        }
        if ((i & 32) != 0) {
            d2 = sosSafeEvent.longitude;
        }
        if ((i & 64) != 0) {
            date = sosSafeEvent.createdAt;
        }
        Date date2 = date;
        double d3 = d2;
        double d4 = d;
        return sosSafeEvent.copy(str, str2, str3, str4, d4, d3, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSenderFullName() {
        return this.senderFullName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSenderEmail() {
        return this.senderEmail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlertId() {
        return this.alertId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSenderId() {
        return this.senderId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final SosSafeEvent copy(String senderFullName, String senderEmail, String alertId, String senderId, double latitude, double longitude, Date createdAt) {
        Intrinsics.checkNotNullParameter(senderFullName, "senderFullName");
        Intrinsics.checkNotNullParameter(senderEmail, "senderEmail");
        Intrinsics.checkNotNullParameter(alertId, "alertId");
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        return new SosSafeEvent(senderFullName, senderEmail, alertId, senderId, latitude, longitude, createdAt);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SosSafeEvent)) {
            return false;
        }
        SosSafeEvent sosSafeEvent = (SosSafeEvent) other;
        return Intrinsics.areEqual(this.senderFullName, sosSafeEvent.senderFullName) && Intrinsics.areEqual(this.senderEmail, sosSafeEvent.senderEmail) && Intrinsics.areEqual(this.alertId, sosSafeEvent.alertId) && Intrinsics.areEqual(this.senderId, sosSafeEvent.senderId) && Double.compare(this.latitude, sosSafeEvent.latitude) == 0 && Double.compare(this.longitude, sosSafeEvent.longitude) == 0 && Intrinsics.areEqual(this.createdAt, sosSafeEvent.createdAt);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.senderFullName.hashCode() * 31) + this.senderEmail.hashCode()) * 31) + this.alertId.hashCode()) * 31) + this.senderId.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31;
        Date date = this.createdAt;
        return iHashCode + (date == null ? 0 : date.hashCode());
    }

    public String toString() {
        return "SosSafeEvent(senderFullName=" + this.senderFullName + ", senderEmail=" + this.senderEmail + ", alertId=" + this.alertId + ", senderId=" + this.senderId + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", createdAt=" + this.createdAt + Constants.CLOSER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.senderFullName);
        dest.writeString(this.senderEmail);
        dest.writeString(this.alertId);
        dest.writeString(this.senderId);
        dest.writeDouble(this.latitude);
        dest.writeDouble(this.longitude);
        dest.writeSerializable(this.createdAt);
    }

    public SosSafeEvent(String senderFullName, String senderEmail, String alertId, String senderId, double d, double d2, Date date) {
        Intrinsics.checkNotNullParameter(senderFullName, "senderFullName");
        Intrinsics.checkNotNullParameter(senderEmail, "senderEmail");
        Intrinsics.checkNotNullParameter(alertId, "alertId");
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        this.senderFullName = senderFullName;
        this.senderEmail = senderEmail;
        this.alertId = alertId;
        this.senderId = senderId;
        this.latitude = d;
        this.longitude = d2;
        this.createdAt = date;
    }

    public final String getSenderFullName() {
        return this.senderFullName;
    }

    public final String getSenderEmail() {
        return this.senderEmail;
    }

    public final String getAlertId() {
        return this.alertId;
    }

    public final String getSenderId() {
        return this.senderId;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final boolean isValidSafeEvent() {
        return this.alertId.length() > 0 && this.senderFullName.length() > 0 && this.senderEmail.length() > 0 && this.senderId.length() > 0 && this.createdAt != null;
    }

    public final SosEvent toSosEvent() {
        return new SosEvent(this.alertId, this.senderFullName, this.senderEmail, null, this.latitude, this.longitude, this.createdAt, 8, null);
    }
}
