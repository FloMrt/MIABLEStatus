package com.piaggio.bike.data.model.response;

import com.facebook.internal.ServerProtocol;
import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchCircuitDetailResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\bHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006("}, d2 = {"Lcom/piaggio/bike/data/model/response/CircuitDetailResponse;", "", "circuitId", "", "name", "heading", "", "type", "", "waypoints", "", "Lcom/piaggio/bike/data/model/response/CircuitDetailWaypointResponse;", "settingPoints", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;DILjava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getCircuitId", "()Ljava/lang/String;", "getName", "getHeading", "()D", "getType", "()I", "getWaypoints", "()Ljava/util/List;", "getSettingPoints", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CircuitDetailResponse {

    @SerializedName("circuit_id")
    private final String circuitId;
    private final double heading;
    private final String name;

    @SerializedName("setting_points")
    private final List<CircuitDetailWaypointResponse> settingPoints;
    private final int type;
    private final String version;
    private final List<CircuitDetailWaypointResponse> waypoints;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CircuitDetailResponse copy$default(CircuitDetailResponse circuitDetailResponse, String str, String str2, double d, int i, List list, List list2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = circuitDetailResponse.circuitId;
        }
        if ((i2 & 2) != 0) {
            str2 = circuitDetailResponse.name;
        }
        if ((i2 & 4) != 0) {
            d = circuitDetailResponse.heading;
        }
        if ((i2 & 8) != 0) {
            i = circuitDetailResponse.type;
        }
        if ((i2 & 16) != 0) {
            list = circuitDetailResponse.waypoints;
        }
        if ((i2 & 32) != 0) {
            list2 = circuitDetailResponse.settingPoints;
        }
        if ((i2 & 64) != 0) {
            str3 = circuitDetailResponse.version;
        }
        double d2 = d;
        return circuitDetailResponse.copy(str, str2, d2, i, list, list2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCircuitId() {
        return this.circuitId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final List<CircuitDetailWaypointResponse> component5() {
        return this.waypoints;
    }

    public final List<CircuitDetailWaypointResponse> component6() {
        return this.settingPoints;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final CircuitDetailResponse copy(String circuitId, String name, double heading, int type, List<CircuitDetailWaypointResponse> waypoints, List<CircuitDetailWaypointResponse> settingPoints, String version) {
        Intrinsics.checkNotNullParameter(circuitId, "circuitId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(waypoints, "waypoints");
        Intrinsics.checkNotNullParameter(settingPoints, "settingPoints");
        Intrinsics.checkNotNullParameter(version, "version");
        return new CircuitDetailResponse(circuitId, name, heading, type, waypoints, settingPoints, version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircuitDetailResponse)) {
            return false;
        }
        CircuitDetailResponse circuitDetailResponse = (CircuitDetailResponse) other;
        return Intrinsics.areEqual(this.circuitId, circuitDetailResponse.circuitId) && Intrinsics.areEqual(this.name, circuitDetailResponse.name) && Double.compare(this.heading, circuitDetailResponse.heading) == 0 && this.type == circuitDetailResponse.type && Intrinsics.areEqual(this.waypoints, circuitDetailResponse.waypoints) && Intrinsics.areEqual(this.settingPoints, circuitDetailResponse.settingPoints) && Intrinsics.areEqual(this.version, circuitDetailResponse.version);
    }

    public int hashCode() {
        return (((((((((((this.circuitId.hashCode() * 31) + this.name.hashCode()) * 31) + Double.hashCode(this.heading)) * 31) + Integer.hashCode(this.type)) * 31) + this.waypoints.hashCode()) * 31) + this.settingPoints.hashCode()) * 31) + this.version.hashCode();
    }

    public String toString() {
        return "CircuitDetailResponse(circuitId=" + this.circuitId + ", name=" + this.name + ", heading=" + this.heading + ", type=" + this.type + ", waypoints=" + this.waypoints + ", settingPoints=" + this.settingPoints + ", version=" + this.version + Constants.CLOSER;
    }

    public CircuitDetailResponse(String circuitId, String name, double d, int i, List<CircuitDetailWaypointResponse> waypoints, List<CircuitDetailWaypointResponse> settingPoints, String version) {
        Intrinsics.checkNotNullParameter(circuitId, "circuitId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(waypoints, "waypoints");
        Intrinsics.checkNotNullParameter(settingPoints, "settingPoints");
        Intrinsics.checkNotNullParameter(version, "version");
        this.circuitId = circuitId;
        this.name = name;
        this.heading = d;
        this.type = i;
        this.waypoints = waypoints;
        this.settingPoints = settingPoints;
        this.version = version;
    }

    public final String getCircuitId() {
        return this.circuitId;
    }

    public final String getName() {
        return this.name;
    }

    public final double getHeading() {
        return this.heading;
    }

    public final int getType() {
        return this.type;
    }

    public final List<CircuitDetailWaypointResponse> getWaypoints() {
        return this.waypoints;
    }

    public final List<CircuitDetailWaypointResponse> getSettingPoints() {
        return this.settingPoints;
    }

    public final String getVersion() {
        return this.version;
    }
}
