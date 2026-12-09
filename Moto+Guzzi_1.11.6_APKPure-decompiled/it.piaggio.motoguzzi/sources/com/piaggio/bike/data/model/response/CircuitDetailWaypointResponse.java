package com.piaggio.bike.data.model.response;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchCircuitDetailResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JF\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lcom/piaggio/bike/data/model/response/CircuitDetailWaypointResponse;", "", "type", "", "name", "", "heading", "", "latitude", "longitude", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;DD)V", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "()Ljava/lang/String;", "getHeading", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLatitude", "()D", "getLongitude", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;DD)Lcom/piaggio/bike/data/model/response/CircuitDetailWaypointResponse;", "equals", "", "other", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CircuitDetailWaypointResponse {
    private final Double heading;
    private final double latitude;
    private final double longitude;
    private final String name;
    private final Integer type;

    public static /* synthetic */ CircuitDetailWaypointResponse copy$default(CircuitDetailWaypointResponse circuitDetailWaypointResponse, Integer num, String str, Double d, double d2, double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = circuitDetailWaypointResponse.type;
        }
        if ((i & 2) != 0) {
            str = circuitDetailWaypointResponse.name;
        }
        if ((i & 4) != 0) {
            d = circuitDetailWaypointResponse.heading;
        }
        if ((i & 8) != 0) {
            d2 = circuitDetailWaypointResponse.latitude;
        }
        if ((i & 16) != 0) {
            d3 = circuitDetailWaypointResponse.longitude;
        }
        double d4 = d3;
        Double d5 = d;
        return circuitDetailWaypointResponse.copy(num, str, d5, d2, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    public final CircuitDetailWaypointResponse copy(Integer type, String name, Double heading, double latitude, double longitude) {
        return new CircuitDetailWaypointResponse(type, name, heading, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircuitDetailWaypointResponse)) {
            return false;
        }
        CircuitDetailWaypointResponse circuitDetailWaypointResponse = (CircuitDetailWaypointResponse) other;
        return Intrinsics.areEqual(this.type, circuitDetailWaypointResponse.type) && Intrinsics.areEqual(this.name, circuitDetailWaypointResponse.name) && Intrinsics.areEqual((Object) this.heading, (Object) circuitDetailWaypointResponse.heading) && Double.compare(this.latitude, circuitDetailWaypointResponse.latitude) == 0 && Double.compare(this.longitude, circuitDetailWaypointResponse.longitude) == 0;
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.heading;
        return ((((iHashCode2 + (d != null ? d.hashCode() : 0)) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude);
    }

    public String toString() {
        return "CircuitDetailWaypointResponse(type=" + this.type + ", name=" + this.name + ", heading=" + this.heading + ", latitude=" + this.latitude + ", longitude=" + this.longitude + Constants.CLOSER;
    }

    public CircuitDetailWaypointResponse(Integer num, String str, Double d, double d2, double d3) {
        this.type = num;
        this.name = str;
        this.heading = d;
        this.latitude = d2;
        this.longitude = d3;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getName() {
        return this.name;
    }

    public final Double getHeading() {
        return this.heading;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }
}
