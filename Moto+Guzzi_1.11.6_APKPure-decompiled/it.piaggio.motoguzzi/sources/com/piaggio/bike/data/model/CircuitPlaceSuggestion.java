package com.piaggio.bike.data.model;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006$"}, d2 = {"Lcom/piaggio/bike/data/model/CircuitPlaceSuggestion;", "", "id", "", "name", "city", "countryCode", "postCode", "latitude", "", "longitude", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DD)V", "getId", "()Ljava/lang/String;", "getName", "getCity", "getCountryCode", "getPostCode", "getLatitude", "()D", "getLongitude", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CircuitPlaceSuggestion {
    private final String city;
    private final String countryCode;
    private final String id;
    private final double latitude;
    private final double longitude;
    private final String name;
    private final String postCode;

    public static /* synthetic */ CircuitPlaceSuggestion copy$default(CircuitPlaceSuggestion circuitPlaceSuggestion, String str, String str2, String str3, String str4, String str5, double d, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = circuitPlaceSuggestion.id;
        }
        if ((i & 2) != 0) {
            str2 = circuitPlaceSuggestion.name;
        }
        if ((i & 4) != 0) {
            str3 = circuitPlaceSuggestion.city;
        }
        if ((i & 8) != 0) {
            str4 = circuitPlaceSuggestion.countryCode;
        }
        if ((i & 16) != 0) {
            str5 = circuitPlaceSuggestion.postCode;
        }
        if ((i & 32) != 0) {
            d = circuitPlaceSuggestion.latitude;
        }
        if ((i & 64) != 0) {
            d2 = circuitPlaceSuggestion.longitude;
        }
        double d3 = d2;
        double d4 = d;
        String str6 = str5;
        String str7 = str3;
        return circuitPlaceSuggestion.copy(str, str2, str7, str4, str6, d4, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPostCode() {
        return this.postCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    public final CircuitPlaceSuggestion copy(String id, String name, String city, String countryCode, String postCode, double latitude, double longitude) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(postCode, "postCode");
        return new CircuitPlaceSuggestion(id, name, city, countryCode, postCode, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircuitPlaceSuggestion)) {
            return false;
        }
        CircuitPlaceSuggestion circuitPlaceSuggestion = (CircuitPlaceSuggestion) other;
        return Intrinsics.areEqual(this.id, circuitPlaceSuggestion.id) && Intrinsics.areEqual(this.name, circuitPlaceSuggestion.name) && Intrinsics.areEqual(this.city, circuitPlaceSuggestion.city) && Intrinsics.areEqual(this.countryCode, circuitPlaceSuggestion.countryCode) && Intrinsics.areEqual(this.postCode, circuitPlaceSuggestion.postCode) && Double.compare(this.latitude, circuitPlaceSuggestion.latitude) == 0 && Double.compare(this.longitude, circuitPlaceSuggestion.longitude) == 0;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.city.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + this.postCode.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude);
    }

    public String toString() {
        return "CircuitPlaceSuggestion(id=" + this.id + ", name=" + this.name + ", city=" + this.city + ", countryCode=" + this.countryCode + ", postCode=" + this.postCode + ", latitude=" + this.latitude + ", longitude=" + this.longitude + Constants.CLOSER;
    }

    public CircuitPlaceSuggestion(String id, String name, String city, String countryCode, String postCode, double d, double d2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(postCode, "postCode");
        this.id = id;
        this.name = name;
        this.city = city;
        this.countryCode = countryCode;
        this.postCode = postCode;
        this.latitude = d;
        this.longitude = d2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CircuitPlaceSuggestion(String str, String str2, String str3, String str4, String str5, double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, str2, str3, str4, str5, d, d2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getPostCode() {
        return this.postCode;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }
}
