package com.piaggio.bike.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.ServerProtocol;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JK\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0006\u0010 \u001a\u00020\u0006J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006,"}, d2 = {"Lcom/piaggio/bike/data/model/CircuitDetail;", "Landroid/os/Parcelable;", "id", "", "name", "type", "", "waypoints", "", "Lcom/piaggio/bike/data/model/CircuitWaypoint;", "heading", "", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;DLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getType", "()I", "getWaypoints", "()Ljava/util/List;", "getHeading", "()D", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CircuitDetail implements Parcelable {
    public static final Parcelable.Creator<CircuitDetail> CREATOR = new Creator();
    private final double heading;
    private final String id;
    private final String name;
    private final int type;
    private final String version;
    private final List<CircuitWaypoint> waypoints;

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CircuitDetail> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CircuitDetail createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(CircuitWaypoint.CREATOR.createFromParcel(parcel));
            }
            return new CircuitDetail(string, string2, i, arrayList, parcel.readDouble(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CircuitDetail[] newArray(int i) {
            return new CircuitDetail[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CircuitDetail copy$default(CircuitDetail circuitDetail, String str, String str2, int i, List list, double d, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = circuitDetail.id;
        }
        if ((i2 & 2) != 0) {
            str2 = circuitDetail.name;
        }
        if ((i2 & 4) != 0) {
            i = circuitDetail.type;
        }
        if ((i2 & 8) != 0) {
            list = circuitDetail.waypoints;
        }
        if ((i2 & 16) != 0) {
            d = circuitDetail.heading;
        }
        if ((i2 & 32) != 0) {
            str3 = circuitDetail.version;
        }
        String str4 = str3;
        double d2 = d;
        return circuitDetail.copy(str, str2, i, list, d2, str4);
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
    public final int getType() {
        return this.type;
    }

    public final List<CircuitWaypoint> component4() {
        return this.waypoints;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final CircuitDetail copy(String id, String name, int type, List<CircuitWaypoint> waypoints, double heading, String version) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(waypoints, "waypoints");
        Intrinsics.checkNotNullParameter(version, "version");
        return new CircuitDetail(id, name, type, waypoints, heading, version);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircuitDetail)) {
            return false;
        }
        CircuitDetail circuitDetail = (CircuitDetail) other;
        return Intrinsics.areEqual(this.id, circuitDetail.id) && Intrinsics.areEqual(this.name, circuitDetail.name) && this.type == circuitDetail.type && Intrinsics.areEqual(this.waypoints, circuitDetail.waypoints) && Double.compare(this.heading, circuitDetail.heading) == 0 && Intrinsics.areEqual(this.version, circuitDetail.version);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + this.waypoints.hashCode()) * 31) + Double.hashCode(this.heading)) * 31) + this.version.hashCode();
    }

    public String toString() {
        return "CircuitDetail(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", waypoints=" + this.waypoints + ", heading=" + this.heading + ", version=" + this.version + Constants.CLOSER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeInt(this.type);
        List<CircuitWaypoint> list = this.waypoints;
        dest.writeInt(list.size());
        Iterator<CircuitWaypoint> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        dest.writeDouble(this.heading);
        dest.writeString(this.version);
    }

    public CircuitDetail(String id, String name, int i, List<CircuitWaypoint> waypoints, double d, String version) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(waypoints, "waypoints");
        Intrinsics.checkNotNullParameter(version, "version");
        this.id = id;
        this.name = name;
        this.type = i;
        this.waypoints = waypoints;
        this.heading = d;
        this.version = version;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public final List<CircuitWaypoint> getWaypoints() {
        return this.waypoints;
    }

    public final double getHeading() {
        return this.heading;
    }

    public final String getVersion() {
        return this.version;
    }
}
