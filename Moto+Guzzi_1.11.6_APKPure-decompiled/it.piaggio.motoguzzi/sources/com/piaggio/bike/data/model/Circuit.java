package com.piaggio.bike.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.UserDataStore;
import com.facebook.internal.ServerProtocol;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003Jm\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0006\u0010-\u001a\u00020.J\u0014\u0010/\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0083\u0004J\n\u00102\u001a\u00020.HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00069"}, d2 = {"Lcom/piaggio/bike/data/model/Circuit;", "Landroid/os/Parcelable;", "id", "", "name", "thumbnail", UserDataStore.COUNTRY, "latitude", "", "longitude", "flag", "lastUpdated", "", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "needUpdate", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;JLjava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getThumbnail", "getCountry", "getLatitude", "()D", "getLongitude", "getFlag", "getLastUpdated", "()J", "getVersion", "getNeedUpdate", "()Z", "setNeedUpdate", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Circuit implements Parcelable {
    public static final Parcelable.Creator<Circuit> CREATOR = new Creator();
    private final String country;
    private final String flag;
    private final String id;
    private final long lastUpdated;
    private final double latitude;
    private final double longitude;
    private final String name;
    private boolean needUpdate;
    private final String thumbnail;
    private final String version;

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Circuit> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Circuit createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Circuit(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Circuit[] newArray(int i) {
            return new Circuit[i];
        }
    }

    public static /* synthetic */ Circuit copy$default(Circuit circuit, String str, String str2, String str3, String str4, double d, double d2, String str5, long j, String str6, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = circuit.id;
        }
        return circuit.copy(str, (i & 2) != 0 ? circuit.name : str2, (i & 4) != 0 ? circuit.thumbnail : str3, (i & 8) != 0 ? circuit.country : str4, (i & 16) != 0 ? circuit.latitude : d, (i & 32) != 0 ? circuit.longitude : d2, (i & 64) != 0 ? circuit.flag : str5, (i & 128) != 0 ? circuit.lastUpdated : j, (i & 256) != 0 ? circuit.version : str6, (i & 512) != 0 ? circuit.needUpdate : z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getNeedUpdate() {
        return this.needUpdate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCountry() {
        return this.country;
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
    public final String getFlag() {
        return this.flag;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLastUpdated() {
        return this.lastUpdated;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final Circuit copy(String id, String name, String thumbnail, String country, double latitude, double longitude, String flag, long lastUpdated, String version, boolean needUpdate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(version, "version");
        return new Circuit(id, name, thumbnail, country, latitude, longitude, flag, lastUpdated, version, needUpdate);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Circuit)) {
            return false;
        }
        Circuit circuit = (Circuit) other;
        return Intrinsics.areEqual(this.id, circuit.id) && Intrinsics.areEqual(this.name, circuit.name) && Intrinsics.areEqual(this.thumbnail, circuit.thumbnail) && Intrinsics.areEqual(this.country, circuit.country) && Double.compare(this.latitude, circuit.latitude) == 0 && Double.compare(this.longitude, circuit.longitude) == 0 && Intrinsics.areEqual(this.flag, circuit.flag) && this.lastUpdated == circuit.lastUpdated && Intrinsics.areEqual(this.version, circuit.version) && this.needUpdate == circuit.needUpdate;
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.thumbnail.hashCode()) * 31) + this.country.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31) + this.flag.hashCode()) * 31) + Long.hashCode(this.lastUpdated)) * 31) + this.version.hashCode()) * 31) + Boolean.hashCode(this.needUpdate);
    }

    public String toString() {
        return "Circuit(id=" + this.id + ", name=" + this.name + ", thumbnail=" + this.thumbnail + ", country=" + this.country + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", flag=" + this.flag + ", lastUpdated=" + this.lastUpdated + ", version=" + this.version + ", needUpdate=" + this.needUpdate + Constants.CLOSER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.thumbnail);
        dest.writeString(this.country);
        dest.writeDouble(this.latitude);
        dest.writeDouble(this.longitude);
        dest.writeString(this.flag);
        dest.writeLong(this.lastUpdated);
        dest.writeString(this.version);
        dest.writeInt(this.needUpdate ? 1 : 0);
    }

    public Circuit(String id, String name, String thumbnail, String country, double d, double d2, String flag, long j, String version, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(version, "version");
        this.id = id;
        this.name = name;
        this.thumbnail = thumbnail;
        this.country = country;
        this.latitude = d;
        this.longitude = d2;
        this.flag = flag;
        this.lastUpdated = j;
        this.version = version;
        this.needUpdate = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Circuit(String str, String str2, String str3, String str4, double d, double d2, String str5, long j, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        if ((i & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str7 = string;
        } else {
            str7 = str;
        }
        this(str7, str2, str3, str4, d, d2, str5, (i & 128) != 0 ? System.currentTimeMillis() : j, str6, (i & 512) != 0 ? true : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getCountry() {
        return this.country;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getFlag() {
        return this.flag;
    }

    public final long getLastUpdated() {
        return this.lastUpdated;
    }

    public final String getVersion() {
        return this.version;
    }

    public final boolean getNeedUpdate() {
        return this.needUpdate;
    }

    public final void setNeedUpdate(boolean z) {
        this.needUpdate = z;
    }
}
