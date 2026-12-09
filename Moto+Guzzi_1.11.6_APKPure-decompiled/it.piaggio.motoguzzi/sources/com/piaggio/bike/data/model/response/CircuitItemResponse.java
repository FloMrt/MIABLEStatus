package com.piaggio.bike.data.model.response;

import com.facebook.internal.ServerProtocol;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchCircuitsResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/piaggio/bike/data/model/response/CircuitItemResponse;", "", "circuitId", "", "countryCode", "flagUrl", "latitude", "", "longitude", "name", "thumbnailUrl", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCircuitId", "()Ljava/lang/String;", "getCountryCode", "getFlagUrl", "getLatitude", "()D", "getLongitude", "getName", "getThumbnailUrl", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CircuitItemResponse {

    @SerializedName("circuit_id")
    private final String circuitId;

    @SerializedName("country_code")
    private final String countryCode;

    @SerializedName("flag_url")
    private final String flagUrl;
    private final double latitude;
    private final double longitude;
    private final String name;

    @SerializedName("thumbnail_url")
    private final String thumbnailUrl;
    private final String version;

    public static /* synthetic */ CircuitItemResponse copy$default(CircuitItemResponse circuitItemResponse, String str, String str2, String str3, double d, double d2, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = circuitItemResponse.circuitId;
        }
        if ((i & 2) != 0) {
            str2 = circuitItemResponse.countryCode;
        }
        if ((i & 4) != 0) {
            str3 = circuitItemResponse.flagUrl;
        }
        if ((i & 8) != 0) {
            d = circuitItemResponse.latitude;
        }
        if ((i & 16) != 0) {
            d2 = circuitItemResponse.longitude;
        }
        if ((i & 32) != 0) {
            str4 = circuitItemResponse.name;
        }
        if ((i & 64) != 0) {
            str5 = circuitItemResponse.thumbnailUrl;
        }
        if ((i & 128) != 0) {
            str6 = circuitItemResponse.version;
        }
        String str7 = str6;
        String str8 = str4;
        double d3 = d2;
        double d4 = d;
        String str9 = str3;
        return circuitItemResponse.copy(str, str2, str9, d4, d3, str8, str5, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCircuitId() {
        return this.circuitId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFlagUrl() {
        return this.flagUrl;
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
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final CircuitItemResponse copy(String circuitId, String countryCode, String flagUrl, double latitude, double longitude, String name, String thumbnailUrl, String version) {
        Intrinsics.checkNotNullParameter(circuitId, "circuitId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(flagUrl, "flagUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(version, "version");
        return new CircuitItemResponse(circuitId, countryCode, flagUrl, latitude, longitude, name, thumbnailUrl, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircuitItemResponse)) {
            return false;
        }
        CircuitItemResponse circuitItemResponse = (CircuitItemResponse) other;
        return Intrinsics.areEqual(this.circuitId, circuitItemResponse.circuitId) && Intrinsics.areEqual(this.countryCode, circuitItemResponse.countryCode) && Intrinsics.areEqual(this.flagUrl, circuitItemResponse.flagUrl) && Double.compare(this.latitude, circuitItemResponse.latitude) == 0 && Double.compare(this.longitude, circuitItemResponse.longitude) == 0 && Intrinsics.areEqual(this.name, circuitItemResponse.name) && Intrinsics.areEqual(this.thumbnailUrl, circuitItemResponse.thumbnailUrl) && Intrinsics.areEqual(this.version, circuitItemResponse.version);
    }

    public int hashCode() {
        return (((((((((((((this.circuitId.hashCode() * 31) + this.countryCode.hashCode()) * 31) + this.flagUrl.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31) + this.name.hashCode()) * 31) + this.thumbnailUrl.hashCode()) * 31) + this.version.hashCode();
    }

    public String toString() {
        return "CircuitItemResponse(circuitId=" + this.circuitId + ", countryCode=" + this.countryCode + ", flagUrl=" + this.flagUrl + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", name=" + this.name + ", thumbnailUrl=" + this.thumbnailUrl + ", version=" + this.version + Constants.CLOSER;
    }

    public CircuitItemResponse(String circuitId, String countryCode, String flagUrl, double d, double d2, String name, String thumbnailUrl, String version) {
        Intrinsics.checkNotNullParameter(circuitId, "circuitId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(flagUrl, "flagUrl");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(version, "version");
        this.circuitId = circuitId;
        this.countryCode = countryCode;
        this.flagUrl = flagUrl;
        this.latitude = d;
        this.longitude = d2;
        this.name = name;
        this.thumbnailUrl = thumbnailUrl;
        this.version = version;
    }

    public final String getCircuitId() {
        return this.circuitId;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getFlagUrl() {
        return this.flagUrl;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getName() {
        return this.name;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final String getVersion() {
        return this.version;
    }
}
