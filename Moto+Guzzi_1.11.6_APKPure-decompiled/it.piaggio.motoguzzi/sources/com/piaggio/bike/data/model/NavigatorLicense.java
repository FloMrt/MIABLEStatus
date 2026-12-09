package com.piaggio.bike.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.piaggio.bike.utils.extension.TimeExtensionKt;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigatorLicense.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u0000 :2\u00020\u0001:\u0002:;BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\f\u0010\u0010J\u0018\u0010(\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020 H\u0016J\b\u0010+\u001a\u00020 H\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J`\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u00104J\u0014\u00105\u001a\u00020\u001d2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0083\u0004J\n\u00108\u001a\u00020 HÖ\u0081\u0004J\n\u00109\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001eR\u0011\u0010$\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u0011\u0010%\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001eR\u0011\u0010&\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b&\u0010\u001eR\u0011\u0010'\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b'\u0010\u001e¨\u0006<"}, d2 = {"Lcom/piaggio/bike/data/model/NavigatorLicense;", "Landroid/os/Parcelable;", "_id", "", "vid", "ts", "", AuthenticationTokenClaims.JSON_KEY_EXP, "brand", DeviceRequestsHelper.DEVICE_INFO_MODEL, "status", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/data/model/NavigatorLicense$Status;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "get_id", "()Ljava/lang/String;", "getVid", "getTs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExp", "getBrand", "getModel", "getStatus", "()Lcom/piaggio/bike/data/model/NavigatorLicense$Status;", "isExtendable", "", "()Z", "remainingDayToExpired", "", "getRemainingDayToExpired", "()I", "isPending", "isActive", "isExpired", "isNotFound", "isExpiredSoon", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/data/model/NavigatorLicense$Status;)Lcom/piaggio/bike/data/model/NavigatorLicense;", "equals", "other", "", "hashCode", "toString", "CREATOR", "Status", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigatorLicense implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String _id;
    private final String brand;
    private final Long exp;
    private final String model;
    private final Status status;
    private final Long ts;
    private final String vid;

    public static /* synthetic */ NavigatorLicense copy$default(NavigatorLicense navigatorLicense, String str, String str2, Long l, Long l2, String str3, String str4, Status status, int i, Object obj) {
        if ((i & 1) != 0) {
            str = navigatorLicense._id;
        }
        if ((i & 2) != 0) {
            str2 = navigatorLicense.vid;
        }
        if ((i & 4) != 0) {
            l = navigatorLicense.ts;
        }
        if ((i & 8) != 0) {
            l2 = navigatorLicense.exp;
        }
        if ((i & 16) != 0) {
            str3 = navigatorLicense.brand;
        }
        if ((i & 32) != 0) {
            str4 = navigatorLicense.model;
        }
        if ((i & 64) != 0) {
            status = navigatorLicense.status;
        }
        String str5 = str4;
        Status status2 = status;
        String str6 = str3;
        Long l3 = l;
        return navigatorLicense.copy(str, str2, l3, l2, str6, str5, status2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_id() {
        return this._id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getTs() {
        return this.ts;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getExp() {
        return this.exp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    public final NavigatorLicense copy(String _id, String vid, Long ts, Long exp, String brand, String model, Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new NavigatorLicense(_id, vid, ts, exp, brand, model, status);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigatorLicense)) {
            return false;
        }
        NavigatorLicense navigatorLicense = (NavigatorLicense) other;
        return Intrinsics.areEqual(this._id, navigatorLicense._id) && Intrinsics.areEqual(this.vid, navigatorLicense.vid) && Intrinsics.areEqual(this.ts, navigatorLicense.ts) && Intrinsics.areEqual(this.exp, navigatorLicense.exp) && Intrinsics.areEqual(this.brand, navigatorLicense.brand) && Intrinsics.areEqual(this.model, navigatorLicense.model) && Intrinsics.areEqual(this.status, navigatorLicense.status);
    }

    public int hashCode() {
        String str = this._id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.ts;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.exp;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.brand;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.model;
        return ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "NavigatorLicense(_id=" + this._id + ", vid=" + this.vid + ", ts=" + this.ts + ", exp=" + this.exp + ", brand=" + this.brand + ", model=" + this.model + ", status=" + this.status + Constants.CLOSER;
    }

    public NavigatorLicense(String str, String str2, Long l, Long l2, String str3, String str4, Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this._id = str;
        this.vid = str2;
        this.ts = l;
        this.exp = l2;
        this.brand = str3;
        this.model = str4;
        this.status = status;
    }

    public final String get_id() {
        return this._id;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Long getTs() {
        return this.ts;
    }

    public final Long getExp() {
        return this.exp;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getModel() {
        return this.model;
    }

    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.model.NavigatorLicense$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavigatorLicense.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ)\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0002\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/model/NavigatorLicense$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/piaggio/bike/data/model/NavigatorLicense;", "getDateText", "", "timeInMillis", "", "dateFormatStyle", "timeFormatStyle", "(Ljava/lang/Long;II)Ljava/lang/String;", "getExtendExpireDate", AuthenticationTokenClaims.JSON_KEY_EXP, "isLicenseExpired", "", "(Ljava/lang/Long;Z)Ljava/lang/String;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<NavigatorLicense> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NavigatorLicense createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NavigatorLicense(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NavigatorLicense[] newArray(int size) {
            return new NavigatorLicense[size];
        }

        public static /* synthetic */ String getDateText$default(Companion companion, Long l, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i2 = -1;
            }
            return companion.getDateText(l, i, i2);
        }

        public final String getDateText(Long timeInMillis, int dateFormatStyle, int timeFormatStyle) {
            DateFormat dateTimeInstance;
            if (timeInMillis == null) {
                return null;
            }
            if (timeFormatStyle == -1) {
                dateTimeInstance = DateFormat.getDateInstance(dateFormatStyle);
            } else {
                dateTimeInstance = DateFormat.getDateTimeInstance(dateFormatStyle, timeFormatStyle);
            }
            return dateTimeInstance.format(timeInMillis);
        }

        public final String getExtendExpireDate(Long exp, boolean isLicenseExpired) {
            Calendar calendar = Calendar.getInstance();
            if (exp != null && !isLicenseExpired) {
                calendar.setTimeInMillis(exp.longValue());
            }
            calendar.add(6, 1095);
            return TimeExtensionKt.getDateText$default(Long.valueOf(calendar.getTimeInMillis()), 3, 0, 2, null);
        }
    }

    public final boolean isExtendable() {
        Calendar calendar = Calendar.getInstance();
        Long l = this.exp;
        Intrinsics.checkNotNull(l);
        calendar.setTimeInMillis(l.longValue());
        calendar.add(1, -2);
        calendar.add(2, -11);
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
        return calendar.getTimeInMillis() <= TimeExtensionKt.startDay(calendar2).getTimeInMillis();
    }

    public final int getRemainingDayToExpired() {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        Calendar calendarStartDay = TimeExtensionKt.startDay(calendar);
        Calendar calendar2 = Calendar.getInstance();
        Long l = this.exp;
        Intrinsics.checkNotNull(l);
        calendar2.setTimeInMillis(l.longValue());
        return (int) TimeUnit.DAYS.convert(calendar2.getTimeInMillis() - calendarStartDay.getTimeInMillis(), TimeUnit.MILLISECONDS);
    }

    public final boolean isPending() {
        return Intrinsics.areEqual(Status.Pending.INSTANCE, this.status);
    }

    public final boolean isActive() {
        Long l = this.exp;
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        return jLongValue > TimeExtensionKt.startDay(calendar).getTimeInMillis();
    }

    public final boolean isExpired() {
        Long l = this.exp;
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        return jLongValue <= TimeExtensionKt.startDay(calendar).getTimeInMillis();
    }

    public final boolean isNotFound() {
        return Intrinsics.areEqual(this.status, Status.NotFound.INSTANCE) || this.exp == null;
    }

    public final boolean isExpiredSoon() {
        return getRemainingDayToExpired() <= 30;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigatorLicense(Parcel parcel) {
        this(parcel.readString(), parcel.readString(), (Long) parcel.readValue(Long.TYPE.getClassLoader()), (Long) parcel.readValue(Long.TYPE.getClassLoader()), parcel.readString(), parcel.readString(), Status.INSTANCE.convertFromValue(parcel.readString()));
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this._id);
        parcel.writeString(this.vid);
        parcel.writeValue(this.ts);
        parcel.writeValue(this.exp);
        parcel.writeString(this.brand);
        parcel.writeString(this.model);
        parcel.writeString(this.status.getValue());
    }

    /* JADX INFO: compiled from: NavigatorLicense.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00112\u00020\u0001:\u0005\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u000b\u001a\u00020\fH\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/model/NavigatorLicense$Status;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "Pending", "Active", "Expired", "NotFound", "Companion", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status$Active;", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status$Expired;", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status$NotFound;", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status$Pending;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

        /* JADX INFO: compiled from: NavigatorLicense.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/model/NavigatorLicense$Status$Pending;", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Pending extends Status {
            public static final Pending INSTANCE = new Pending();

            private Pending() {
                super("pending", null);
            }
        }

        private Status(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: compiled from: NavigatorLicense.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/model/NavigatorLicense$Status$Active;", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Active extends Status {
            public static final Active INSTANCE = new Active();

            private Active() {
                super(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, null);
            }
        }

        /* JADX INFO: compiled from: NavigatorLicense.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/model/NavigatorLicense$Status$Expired;", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Expired extends Status {
            public static final Expired INSTANCE = new Expired();

            private Expired() {
                super("expired", null);
            }
        }

        /* JADX INFO: compiled from: NavigatorLicense.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/model/NavigatorLicense$Status$NotFound;", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NotFound extends Status {
            public static final NotFound INSTANCE = new NotFound();

            private NotFound() {
                super("not_found", null);
            }
        }

        /* JADX INFO: compiled from: NavigatorLicense.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/model/NavigatorLicense$Status$Companion;", "", "<init>", "()V", "convertFromValue", "Lcom/piaggio/bike/data/model/NavigatorLicense$Status;", "value", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final Status convertFromValue(String value) {
                if (Intrinsics.areEqual(value, Pending.INSTANCE.getValue())) {
                    return Pending.INSTANCE;
                }
                if (Intrinsics.areEqual(value, Active.INSTANCE.getValue())) {
                    return Active.INSTANCE;
                }
                return Intrinsics.areEqual(value, Expired.INSTANCE.getValue()) ? Expired.INSTANCE : NotFound.INSTANCE;
            }
        }

        public boolean equals(Object other) {
            if (other instanceof Status) {
                return Intrinsics.areEqual(this.value, ((Status) other).value);
            }
            return super.equals(other);
        }

        public int hashCode() {
            return this.value.hashCode();
        }
    }
}
