package com.piaggio.bike.data.sos.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: SosNotification.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u0000 02\u00020\u0001:\u000201BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\f\u0010\u0010J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\"H\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003JK\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0014\u0010+\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020\"HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001d¨\u00062"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosNotification;", "Landroid/os/Parcelable;", "type", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type;", "riderName", "", "riderEmail", "latitude", "", "longitude", "createdAt", "Ljava/util/Date;", "<init>", "(Lcom/piaggio/bike/data/sos/model/SosNotification$Type;Ljava/lang/String;Ljava/lang/String;DDLjava/util/Date;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getType", "()Lcom/piaggio/bike/data/sos/model/SosNotification$Type;", "getRiderName", "()Ljava/lang/String;", "getRiderEmail", "getLatitude", "()D", "getLongitude", "getCreatedAt", "()Ljava/util/Date;", "isFallEvent", "", "()Z", "isAddContact", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", XmlMetadataConstants.EDM_TYPE, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SosNotification implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Date createdAt;
    private final double latitude;
    private final double longitude;
    private final String riderEmail;
    private final String riderName;
    private final Type type;

    public static /* synthetic */ SosNotification copy$default(SosNotification sosNotification, Type type, String str, String str2, double d, double d2, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            type = sosNotification.type;
        }
        if ((i & 2) != 0) {
            str = sosNotification.riderName;
        }
        if ((i & 4) != 0) {
            str2 = sosNotification.riderEmail;
        }
        if ((i & 8) != 0) {
            d = sosNotification.latitude;
        }
        if ((i & 16) != 0) {
            d2 = sosNotification.longitude;
        }
        if ((i & 32) != 0) {
            date = sosNotification.createdAt;
        }
        Date date2 = date;
        double d3 = d2;
        String str3 = str2;
        return sosNotification.copy(type, str, str3, d, d3, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRiderName() {
        return this.riderName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRiderEmail() {
        return this.riderEmail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    public final SosNotification copy(Type type, String riderName, String riderEmail, double latitude, double longitude, Date createdAt) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new SosNotification(type, riderName, riderEmail, latitude, longitude, createdAt);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SosNotification)) {
            return false;
        }
        SosNotification sosNotification = (SosNotification) other;
        return Intrinsics.areEqual(this.type, sosNotification.type) && Intrinsics.areEqual(this.riderName, sosNotification.riderName) && Intrinsics.areEqual(this.riderEmail, sosNotification.riderEmail) && Double.compare(this.latitude, sosNotification.latitude) == 0 && Double.compare(this.longitude, sosNotification.longitude) == 0 && Intrinsics.areEqual(this.createdAt, sosNotification.createdAt);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.riderName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.riderEmail;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31;
        Date date = this.createdAt;
        return iHashCode3 + (date != null ? date.hashCode() : 0);
    }

    public String toString() {
        return "SosNotification(type=" + this.type + ", riderName=" + this.riderName + ", riderEmail=" + this.riderEmail + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", createdAt=" + this.createdAt + Constants.CLOSER;
    }

    public SosNotification(Type type, String str, String str2, double d, double d2, Date date) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.riderName = str;
        this.riderEmail = str2;
        this.latitude = d;
        this.longitude = d2;
        this.createdAt = date;
    }

    public /* synthetic */ SosNotification(Type type, String str, String str2, double d, double d2, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? 0.0d : d, (i & 16) != 0 ? 0.0d : d2, (i & 32) != 0 ? null : date);
    }

    public final Type getType() {
        return this.type;
    }

    public final String getRiderName() {
        return this.riderName;
    }

    public final String getRiderEmail() {
        return this.riderEmail;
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

    public final boolean isFallEvent() {
        return this.type instanceof Type.Fall;
    }

    public final boolean isAddContact() {
        return this.type instanceof Type.AddContact;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosNotification(Parcel parcel) {
        this(Type.INSTANCE.convertFromValue(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), (Date) parcel.readSerializable());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.type.getValue());
        parcel.writeString(this.riderName);
        parcel.writeString(this.riderEmail);
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeSerializable(this.createdAt);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.model.SosNotification$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SosNotification.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosNotification$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/piaggio/bike/data/sos/model/SosNotification;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/piaggio/bike/data/sos/model/SosNotification;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<SosNotification> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SosNotification createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SosNotification(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SosNotification[] newArray(int size) {
            return new SosNotification[size];
        }
    }

    /* JADX INFO: compiled from: SosNotification.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f2\u00020\u0001:\u0005\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosNotification$Type;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AddContact", "RemoveContact", "FeedbackContact", "Fall", "Companion", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type$AddContact;", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type$Fall;", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type$FeedbackContact;", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type$RemoveContact;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Type {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String value;

        public /* synthetic */ Type(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @JvmStatic
        public static final Type convertFromValue(String str) {
            return INSTANCE.convertFromValue(str);
        }

        /* JADX INFO: compiled from: SosNotification.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosNotification$Type$AddContact;", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class AddContact extends Type {
            public static final AddContact INSTANCE = new AddContact();

            private AddContact() {
                super("%1%", null);
            }
        }

        private Type(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: compiled from: SosNotification.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosNotification$Type$RemoveContact;", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class RemoveContact extends Type {
            public static final RemoveContact INSTANCE = new RemoveContact();

            private RemoveContact() {
                super("%2%", null);
            }
        }

        /* JADX INFO: compiled from: SosNotification.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosNotification$Type$FeedbackContact;", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class FeedbackContact extends Type {
            public static final FeedbackContact INSTANCE = new FeedbackContact();

            private FeedbackContact() {
                super("%3%", null);
            }
        }

        /* JADX INFO: compiled from: SosNotification.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosNotification$Type$Fall;", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Fall extends Type {
            public static final Fall INSTANCE = new Fall();

            private Fall() {
                super("", null);
            }
        }

        /* JADX INFO: compiled from: SosNotification.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosNotification$Type$Companion;", "", "<init>", "()V", "convertFromValue", "Lcom/piaggio/bike/data/sos/model/SosNotification$Type;", "value", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final Type convertFromValue(String value) {
                if (value != null && StringsKt.contains((CharSequence) value, (CharSequence) AddContact.INSTANCE.getValue(), true)) {
                    return AddContact.INSTANCE;
                }
                if (value == null || !StringsKt.contains((CharSequence) value, (CharSequence) RemoveContact.INSTANCE.getValue(), true)) {
                    return (value == null || !StringsKt.contains((CharSequence) value, (CharSequence) FeedbackContact.INSTANCE.getValue(), true)) ? Fall.INSTANCE : FeedbackContact.INSTANCE;
                }
                return RemoveContact.INSTANCE;
            }
        }
    }
}
