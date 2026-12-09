package com.piaggio.bike.ui.sos.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\f\u0010\u0010J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0016J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003JW\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010+\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020!HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00061"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosEvent;", "Landroid/os/Parcelable;", "id", "", "senderName", "senderEmailAddress", "senderPhone", "latitude", "", "longitude", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/util/Date;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()Ljava/lang/String;", "getSenderName", "getSenderEmailAddress", "getSenderPhone", "getLatitude", "()D", "getLongitude", "getCreatedAt", "()Ljava/util/Date;", "hasValidLocation", "", "isValidSosEvent", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SosEvent implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Date createdAt;
    private final String id;
    private final double latitude;
    private final double longitude;
    private final String senderEmailAddress;
    private final String senderName;
    private final String senderPhone;

    public static /* synthetic */ SosEvent copy$default(SosEvent sosEvent, String str, String str2, String str3, String str4, double d, double d2, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sosEvent.id;
        }
        if ((i & 2) != 0) {
            str2 = sosEvent.senderName;
        }
        if ((i & 4) != 0) {
            str3 = sosEvent.senderEmailAddress;
        }
        if ((i & 8) != 0) {
            str4 = sosEvent.senderPhone;
        }
        if ((i & 16) != 0) {
            d = sosEvent.latitude;
        }
        if ((i & 32) != 0) {
            d2 = sosEvent.longitude;
        }
        if ((i & 64) != 0) {
            date = sosEvent.createdAt;
        }
        Date date2 = date;
        double d3 = d2;
        double d4 = d;
        return sosEvent.copy(str, str2, str3, str4, d4, d3, date2);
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
    public final String getSenderEmailAddress() {
        return this.senderEmailAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSenderPhone() {
        return this.senderPhone;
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

    public final SosEvent copy(String id, String senderName, String senderEmailAddress, String senderPhone, double latitude, double longitude, Date createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new SosEvent(id, senderName, senderEmailAddress, senderPhone, latitude, longitude, createdAt);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SosEvent)) {
            return false;
        }
        SosEvent sosEvent = (SosEvent) other;
        return Intrinsics.areEqual(this.id, sosEvent.id) && Intrinsics.areEqual(this.senderName, sosEvent.senderName) && Intrinsics.areEqual(this.senderEmailAddress, sosEvent.senderEmailAddress) && Intrinsics.areEqual(this.senderPhone, sosEvent.senderPhone) && Double.compare(this.latitude, sosEvent.latitude) == 0 && Double.compare(this.longitude, sosEvent.longitude) == 0 && Intrinsics.areEqual(this.createdAt, sosEvent.createdAt);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.senderName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.senderEmailAddress;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.senderPhone;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31;
        Date date = this.createdAt;
        return iHashCode4 + (date != null ? date.hashCode() : 0);
    }

    public String toString() {
        return "SosEvent(id=" + this.id + ", senderName=" + this.senderName + ", senderEmailAddress=" + this.senderEmailAddress + ", senderPhone=" + this.senderPhone + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", createdAt=" + this.createdAt + Constants.CLOSER;
    }

    public SosEvent(String id, String str, String str2, String str3, double d, double d2, Date date) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.senderName = str;
        this.senderEmailAddress = str2;
        this.senderPhone = str3;
        this.latitude = d;
        this.longitude = d2;
        this.createdAt = date;
    }

    public /* synthetic */ SosEvent(String str, String str2, String str3, String str4, double d, double d2, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, d, d2, date);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSenderName() {
        return this.senderName;
    }

    public final String getSenderEmailAddress() {
        return this.senderEmailAddress;
    }

    public final String getSenderPhone() {
        return this.senderPhone;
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

    public final boolean hasValidLocation() {
        return (this.latitude == 0.0d || this.longitude == 0.0d) ? false : true;
    }

    public final boolean isValidSosEvent() {
        String str;
        String str2;
        return (this.id.length() <= 0 || (str = this.senderName) == null || str.length() == 0 || (str2 = this.senderEmailAddress) == null || str2.length() == 0 || this.createdAt == null) ? false : true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SosEvent(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        String str3 = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this(str, str2, str3, string4 == null ? "" : string4, parcel.readDouble(), parcel.readDouble(), (Date) parcel.readSerializable());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.senderName);
        parcel.writeString(this.senderEmailAddress);
        parcel.writeString(this.senderPhone);
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeSerializable(this.createdAt);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.model.SosEvent$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SosEvent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/sos/model/SosEvent$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/piaggio/bike/ui/sos/model/SosEvent;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<SosEvent> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SosEvent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SosEvent(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SosEvent[] newArray(int size) {
            return new SosEvent[size];
        }
    }
}
