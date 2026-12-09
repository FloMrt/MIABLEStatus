package com.piaggio.bike.ui.navigator;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.database.entities.ParcelablePoints;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenMode.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/ui/navigator/OpenMode;", "Landroid/os/Parcelable;", "<init>", "()V", "isGpxRoute", "", "()Z", "Normal", "FromCurrentLocationToLastDestination", "FromCurrentLocationToDestinationIndex", "AddNextStopGasStationAtIndex", "FromCurrentLocationToLocation", "GpxRoute", "Lcom/piaggio/bike/ui/navigator/OpenMode$AddNextStopGasStationAtIndex;", "Lcom/piaggio/bike/ui/navigator/OpenMode$FromCurrentLocationToDestinationIndex;", "Lcom/piaggio/bike/ui/navigator/OpenMode$FromCurrentLocationToLastDestination;", "Lcom/piaggio/bike/ui/navigator/OpenMode$FromCurrentLocationToLocation;", "Lcom/piaggio/bike/ui/navigator/OpenMode$GpxRoute;", "Lcom/piaggio/bike/ui/navigator/OpenMode$Normal;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OpenMode implements Parcelable {
    public /* synthetic */ OpenMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OpenMode() {
    }

    public final boolean isGpxRoute() {
        return this instanceof GpxRoute;
    }

    /* JADX INFO: compiled from: OpenMode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/OpenMode$Normal;", "Lcom/piaggio/bike/ui/navigator/OpenMode;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Normal extends OpenMode {
        public static final Normal INSTANCE = new Normal();
        public static final Parcelable.Creator<Normal> CREATOR = new Creator();

        /* JADX INFO: compiled from: OpenMode.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Normal> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Normal createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Normal.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Normal[] newArray(int i) {
                return new Normal[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private Normal() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OpenMode.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/OpenMode$FromCurrentLocationToLastDestination;", "Lcom/piaggio/bike/ui/navigator/OpenMode;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FromCurrentLocationToLastDestination extends OpenMode {
        public static final FromCurrentLocationToLastDestination INSTANCE = new FromCurrentLocationToLastDestination();
        public static final Parcelable.Creator<FromCurrentLocationToLastDestination> CREATOR = new Creator();

        /* JADX INFO: compiled from: OpenMode.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FromCurrentLocationToLastDestination> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FromCurrentLocationToLastDestination createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return FromCurrentLocationToLastDestination.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FromCurrentLocationToLastDestination[] newArray(int i) {
                return new FromCurrentLocationToLastDestination[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        private FromCurrentLocationToLastDestination() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OpenMode.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/ui/navigator/OpenMode$FromCurrentLocationToDestinationIndex;", "Lcom/piaggio/bike/ui/navigator/OpenMode;", FirebaseAnalytics.Param.INDEX, "", "<init>", "(I)V", "getIndex", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FromCurrentLocationToDestinationIndex extends OpenMode {
        public static final Parcelable.Creator<FromCurrentLocationToDestinationIndex> CREATOR = new Creator();
        private final int index;

        /* JADX INFO: compiled from: OpenMode.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FromCurrentLocationToDestinationIndex> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FromCurrentLocationToDestinationIndex createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new FromCurrentLocationToDestinationIndex(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FromCurrentLocationToDestinationIndex[] newArray(int i) {
                return new FromCurrentLocationToDestinationIndex[i];
            }
        }

        public static /* synthetic */ FromCurrentLocationToDestinationIndex copy$default(FromCurrentLocationToDestinationIndex fromCurrentLocationToDestinationIndex, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = fromCurrentLocationToDestinationIndex.index;
            }
            return fromCurrentLocationToDestinationIndex.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final FromCurrentLocationToDestinationIndex copy(int index) {
            return new FromCurrentLocationToDestinationIndex(index);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FromCurrentLocationToDestinationIndex) && this.index == ((FromCurrentLocationToDestinationIndex) other).index;
        }

        public int hashCode() {
            return Integer.hashCode(this.index);
        }

        public String toString() {
            return "FromCurrentLocationToDestinationIndex(index=" + this.index + Constants.CLOSER;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.index);
        }

        public FromCurrentLocationToDestinationIndex(int i) {
            super(null);
            this.index = i;
        }

        public final int getIndex() {
            return this.index;
        }
    }

    /* JADX INFO: compiled from: OpenMode.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u0003J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/ui/navigator/OpenMode$AddNextStopGasStationAtIndex;", "Lcom/piaggio/bike/ui/navigator/OpenMode;", FirebaseAnalytics.Param.INDEX, "", "<init>", "(I)V", "getIndex", "()I", "component1", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AddNextStopGasStationAtIndex extends OpenMode {
        public static final Parcelable.Creator<AddNextStopGasStationAtIndex> CREATOR = new Creator();
        private final int index;

        /* JADX INFO: compiled from: OpenMode.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AddNextStopGasStationAtIndex> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddNextStopGasStationAtIndex createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AddNextStopGasStationAtIndex(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddNextStopGasStationAtIndex[] newArray(int i) {
                return new AddNextStopGasStationAtIndex[i];
            }
        }

        public static /* synthetic */ AddNextStopGasStationAtIndex copy$default(AddNextStopGasStationAtIndex addNextStopGasStationAtIndex, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = addNextStopGasStationAtIndex.index;
            }
            return addNextStopGasStationAtIndex.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final AddNextStopGasStationAtIndex copy(int index) {
            return new AddNextStopGasStationAtIndex(index);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddNextStopGasStationAtIndex) && this.index == ((AddNextStopGasStationAtIndex) other).index;
        }

        public int hashCode() {
            return Integer.hashCode(this.index);
        }

        public String toString() {
            return "AddNextStopGasStationAtIndex(index=" + this.index + Constants.CLOSER;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.index);
        }

        public AddNextStopGasStationAtIndex(int i) {
            super(null);
            this.index = i;
        }

        public final int getIndex() {
            return this.index;
        }
    }

    /* JADX INFO: compiled from: OpenMode.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006!"}, d2 = {"Lcom/piaggio/bike/ui/navigator/OpenMode$FromCurrentLocationToLocation;", "Lcom/piaggio/bike/ui/navigator/OpenMode;", "lat", "", "lng", "address", "", "<init>", "(DDLjava/lang/String;)V", "getLat", "()D", "getLng", "getAddress", "()Ljava/lang/String;", "toSearchResult", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FromCurrentLocationToLocation extends OpenMode {
        public static final Parcelable.Creator<FromCurrentLocationToLocation> CREATOR = new Creator();
        private final String address;
        private final double lat;
        private final double lng;

        /* JADX INFO: compiled from: OpenMode.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FromCurrentLocationToLocation> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FromCurrentLocationToLocation createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new FromCurrentLocationToLocation(parcel.readDouble(), parcel.readDouble(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FromCurrentLocationToLocation[] newArray(int i) {
                return new FromCurrentLocationToLocation[i];
            }
        }

        public static /* synthetic */ FromCurrentLocationToLocation copy$default(FromCurrentLocationToLocation fromCurrentLocationToLocation, double d, double d2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                d = fromCurrentLocationToLocation.lat;
            }
            double d3 = d;
            if ((i & 2) != 0) {
                d2 = fromCurrentLocationToLocation.lng;
            }
            double d4 = d2;
            if ((i & 4) != 0) {
                str = fromCurrentLocationToLocation.address;
            }
            return fromCurrentLocationToLocation.copy(d3, d4, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getLat() {
            return this.lat;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLng() {
            return this.lng;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        public final FromCurrentLocationToLocation copy(double lat, double lng, String address) {
            Intrinsics.checkNotNullParameter(address, "address");
            return new FromCurrentLocationToLocation(lat, lng, address);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FromCurrentLocationToLocation)) {
                return false;
            }
            FromCurrentLocationToLocation fromCurrentLocationToLocation = (FromCurrentLocationToLocation) other;
            return Double.compare(this.lat, fromCurrentLocationToLocation.lat) == 0 && Double.compare(this.lng, fromCurrentLocationToLocation.lng) == 0 && Intrinsics.areEqual(this.address, fromCurrentLocationToLocation.address);
        }

        public int hashCode() {
            return (((Double.hashCode(this.lat) * 31) + Double.hashCode(this.lng)) * 31) + this.address.hashCode();
        }

        public String toString() {
            return "FromCurrentLocationToLocation(lat=" + this.lat + ", lng=" + this.lng + ", address=" + this.address + Constants.CLOSER;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeDouble(this.lat);
            dest.writeDouble(this.lng);
            dest.writeString(this.address);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FromCurrentLocationToLocation(double d, double d2, String address) {
            super(null);
            Intrinsics.checkNotNullParameter(address, "address");
            this.lat = d;
            this.lng = d2;
            this.address = address;
        }

        public final double getLat() {
            return this.lat;
        }

        public final double getLng() {
            return this.lng;
        }

        public final String getAddress() {
            return this.address;
        }

        public final SearchResult toSearchResult() {
            return new SearchResult(this.lat, this.lng, this.address, false, false, null, 56, null);
        }
    }

    /* JADX INFO: compiled from: OpenMode.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/piaggio/bike/ui/navigator/OpenMode$GpxRoute;", "Lcom/piaggio/bike/ui/navigator/OpenMode;", "routeId", "", "isResume", "", "resumeFromDashboard", "remainingPoints", "", "Lcom/piaggio/bike/database/entities/ParcelablePoints;", "<init>", "(Ljava/lang/String;ZZLjava/util/List;)V", "getRouteId", "()Ljava/lang/String;", "()Z", "getResumeFromDashboard", "getRemainingPoints", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GpxRoute extends OpenMode {
        public static final Parcelable.Creator<GpxRoute> CREATOR = new Creator();
        private final boolean isResume;
        private final List<ParcelablePoints> remainingPoints;
        private final boolean resumeFromDashboard;
        private final String routeId;

        /* JADX INFO: compiled from: OpenMode.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GpxRoute> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GpxRoute createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                boolean z = parcel.readInt() != 0;
                boolean z2 = parcel.readInt() != 0;
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList2.add(parcel.readParcelable(GpxRoute.class.getClassLoader()));
                    }
                    arrayList = arrayList2;
                }
                return new GpxRoute(string, z, z2, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GpxRoute[] newArray(int i) {
                return new GpxRoute[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GpxRoute copy$default(GpxRoute gpxRoute, String str, boolean z, boolean z2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gpxRoute.routeId;
            }
            if ((i & 2) != 0) {
                z = gpxRoute.isResume;
            }
            if ((i & 4) != 0) {
                z2 = gpxRoute.resumeFromDashboard;
            }
            if ((i & 8) != 0) {
                list = gpxRoute.remainingPoints;
            }
            return gpxRoute.copy(str, z, z2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRouteId() {
            return this.routeId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsResume() {
            return this.isResume;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getResumeFromDashboard() {
            return this.resumeFromDashboard;
        }

        public final List<ParcelablePoints> component4() {
            return this.remainingPoints;
        }

        public final GpxRoute copy(String routeId, boolean isResume, boolean resumeFromDashboard, List<ParcelablePoints> remainingPoints) {
            Intrinsics.checkNotNullParameter(routeId, "routeId");
            return new GpxRoute(routeId, isResume, resumeFromDashboard, remainingPoints);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GpxRoute)) {
                return false;
            }
            GpxRoute gpxRoute = (GpxRoute) other;
            return Intrinsics.areEqual(this.routeId, gpxRoute.routeId) && this.isResume == gpxRoute.isResume && this.resumeFromDashboard == gpxRoute.resumeFromDashboard && Intrinsics.areEqual(this.remainingPoints, gpxRoute.remainingPoints);
        }

        public int hashCode() {
            int iHashCode = ((((this.routeId.hashCode() * 31) + Boolean.hashCode(this.isResume)) * 31) + Boolean.hashCode(this.resumeFromDashboard)) * 31;
            List<ParcelablePoints> list = this.remainingPoints;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "GpxRoute(routeId=" + this.routeId + ", isResume=" + this.isResume + ", resumeFromDashboard=" + this.resumeFromDashboard + ", remainingPoints=" + this.remainingPoints + Constants.CLOSER;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.routeId);
            dest.writeInt(this.isResume ? 1 : 0);
            dest.writeInt(this.resumeFromDashboard ? 1 : 0);
            List<ParcelablePoints> list = this.remainingPoints;
            if (list == null) {
                dest.writeInt(0);
                return;
            }
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ParcelablePoints> it2 = list.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), flags);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GpxRoute(String routeId, boolean z, boolean z2, List<ParcelablePoints> list) {
            super(null);
            Intrinsics.checkNotNullParameter(routeId, "routeId");
            this.routeId = routeId;
            this.isResume = z;
            this.resumeFromDashboard = z2;
            this.remainingPoints = list;
        }

        public /* synthetic */ GpxRoute(String str, boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : list);
        }

        public final String getRouteId() {
            return this.routeId;
        }

        public final boolean isResume() {
            return this.isResume;
        }

        public final boolean getResumeFromDashboard() {
            return this.resumeFromDashboard;
        }

        public final List<ParcelablePoints> getRemainingPoints() {
            return this.remainingPoints;
        }
    }
}
