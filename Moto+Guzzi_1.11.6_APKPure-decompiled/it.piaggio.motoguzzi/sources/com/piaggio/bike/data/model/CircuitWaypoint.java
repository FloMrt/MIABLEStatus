package com.piaggio.bike.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JF\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u0003J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006*"}, d2 = {"Lcom/piaggio/bike/data/model/CircuitWaypoint;", "Landroid/os/Parcelable;", "type", "", "name", "", "heading", "", "lat", "long", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;DD)V", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "()Ljava/lang/String;", "getHeading", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLat", "()D", "getLong", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Double;DD)Lcom/piaggio/bike/data/model/CircuitWaypoint;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CircuitWaypoint implements Parcelable {
    public static final Parcelable.Creator<CircuitWaypoint> CREATOR = new Creator();
    private final Double heading;
    private final double lat;
    private final double long;
    private final String name;
    private final Integer type;

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CircuitWaypoint> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CircuitWaypoint createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CircuitWaypoint(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readDouble(), parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CircuitWaypoint[] newArray(int i) {
            return new CircuitWaypoint[i];
        }
    }

    public static /* synthetic */ CircuitWaypoint copy$default(CircuitWaypoint circuitWaypoint, Integer num, String str, Double d, double d2, double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = circuitWaypoint.type;
        }
        if ((i & 2) != 0) {
            str = circuitWaypoint.name;
        }
        if ((i & 4) != 0) {
            d = circuitWaypoint.heading;
        }
        if ((i & 8) != 0) {
            d2 = circuitWaypoint.lat;
        }
        if ((i & 16) != 0) {
            d3 = circuitWaypoint.long;
        }
        double d4 = d3;
        Double d5 = d;
        return circuitWaypoint.copy(num, str, d5, d2, d4);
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
    public final double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getLong() {
        return this.long;
    }

    public final CircuitWaypoint copy(Integer type, String name, Double heading, double lat, double d) {
        return new CircuitWaypoint(type, name, heading, lat, d);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircuitWaypoint)) {
            return false;
        }
        CircuitWaypoint circuitWaypoint = (CircuitWaypoint) other;
        return Intrinsics.areEqual(this.type, circuitWaypoint.type) && Intrinsics.areEqual(this.name, circuitWaypoint.name) && Intrinsics.areEqual((Object) this.heading, (Object) circuitWaypoint.heading) && Double.compare(this.lat, circuitWaypoint.lat) == 0 && Double.compare(this.long, circuitWaypoint.long) == 0;
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.heading;
        return ((((iHashCode2 + (d != null ? d.hashCode() : 0)) * 31) + Double.hashCode(this.lat)) * 31) + Double.hashCode(this.long);
    }

    public String toString() {
        return "CircuitWaypoint(type=" + this.type + ", name=" + this.name + ", heading=" + this.heading + ", lat=" + this.lat + ", long=" + this.long + Constants.CLOSER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.type;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.name);
        Double d = this.heading;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        dest.writeDouble(this.lat);
        dest.writeDouble(this.long);
    }

    public CircuitWaypoint(Integer num, String str, Double d, double d2, double d3) {
        this.type = num;
        this.name = str;
        this.heading = d;
        this.lat = d2;
        this.long = d3;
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

    public final double getLat() {
        return this.lat;
    }

    public final double getLong() {
        return this.long;
    }
}
