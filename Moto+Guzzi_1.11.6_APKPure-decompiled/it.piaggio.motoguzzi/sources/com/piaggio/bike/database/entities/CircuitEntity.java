package com.piaggio.bike.database.entities;

import com.facebook.appevents.UserDataStore;
import com.facebook.internal.ServerProtocol;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitEntity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006/"}, d2 = {"Lcom/piaggio/bike/database/entities/CircuitEntity;", "", "id", "", "name", "thumbnail", UserDataStore.COUNTRY, "latitude", "", "longitude", "flag", "lastUpdated", "", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "detailData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getThumbnail", "getCountry", "getLatitude", "()D", "getLongitude", "getFlag", "getLastUpdated", "()J", "getVersion", "getDetailData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CircuitEntity {
    private final String country;
    private final String detailData;
    private final String flag;
    private final String id;
    private final long lastUpdated;
    private final double latitude;
    private final double longitude;
    private final String name;
    private final String thumbnail;
    private final String version;

    public static /* synthetic */ CircuitEntity copy$default(CircuitEntity circuitEntity, String str, String str2, String str3, String str4, double d, double d2, String str5, long j, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = circuitEntity.id;
        }
        return circuitEntity.copy(str, (i & 2) != 0 ? circuitEntity.name : str2, (i & 4) != 0 ? circuitEntity.thumbnail : str3, (i & 8) != 0 ? circuitEntity.country : str4, (i & 16) != 0 ? circuitEntity.latitude : d, (i & 32) != 0 ? circuitEntity.longitude : d2, (i & 64) != 0 ? circuitEntity.flag : str5, (i & 128) != 0 ? circuitEntity.lastUpdated : j, (i & 256) != 0 ? circuitEntity.version : str6, (i & 512) != 0 ? circuitEntity.detailData : str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDetailData() {
        return this.detailData;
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

    public final CircuitEntity copy(String id, String name, String thumbnail, String country, double latitude, double longitude, String flag, long lastUpdated, String version, String detailData) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(detailData, "detailData");
        return new CircuitEntity(id, name, thumbnail, country, latitude, longitude, flag, lastUpdated, version, detailData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircuitEntity)) {
            return false;
        }
        CircuitEntity circuitEntity = (CircuitEntity) other;
        return Intrinsics.areEqual(this.id, circuitEntity.id) && Intrinsics.areEqual(this.name, circuitEntity.name) && Intrinsics.areEqual(this.thumbnail, circuitEntity.thumbnail) && Intrinsics.areEqual(this.country, circuitEntity.country) && Double.compare(this.latitude, circuitEntity.latitude) == 0 && Double.compare(this.longitude, circuitEntity.longitude) == 0 && Intrinsics.areEqual(this.flag, circuitEntity.flag) && this.lastUpdated == circuitEntity.lastUpdated && Intrinsics.areEqual(this.version, circuitEntity.version) && Intrinsics.areEqual(this.detailData, circuitEntity.detailData);
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.thumbnail.hashCode()) * 31) + this.country.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31) + this.flag.hashCode()) * 31) + Long.hashCode(this.lastUpdated)) * 31) + this.version.hashCode()) * 31) + this.detailData.hashCode();
    }

    public String toString() {
        return "CircuitEntity(id=" + this.id + ", name=" + this.name + ", thumbnail=" + this.thumbnail + ", country=" + this.country + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", flag=" + this.flag + ", lastUpdated=" + this.lastUpdated + ", version=" + this.version + ", detailData=" + this.detailData + Constants.CLOSER;
    }

    public CircuitEntity(String id, String name, String thumbnail, String country, double d, double d2, String flag, long j, String version, String detailData) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(detailData, "detailData");
        this.id = id;
        this.name = name;
        this.thumbnail = thumbnail;
        this.country = country;
        this.latitude = d;
        this.longitude = d2;
        this.flag = flag;
        this.lastUpdated = j;
        this.version = version;
        this.detailData = detailData;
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

    public final String getDetailData() {
        return this.detailData;
    }
}
