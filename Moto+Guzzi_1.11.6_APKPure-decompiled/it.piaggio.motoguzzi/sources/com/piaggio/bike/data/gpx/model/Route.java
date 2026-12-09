package com.piaggio.bike.data.gpx.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Location;
import com.here.time.Duration;
import com.piaggio.bike.database.entities.ParcelablePoints;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Route.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002GHB}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0014\u0010\u0018J\u0018\u00100\u001a\u0002012\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0007H\u0016J\b\u00103\u001a\u00020\u0007H\u0016J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\t\u0010?\u001a\u00020\tHÆ\u0003J\u008f\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\tHÆ\u0001J\u0014\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0083\u0004J\n\u0010E\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010F\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010.R\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 ¨\u0006I"}, d2 = {"Lcom/piaggio/bike/data/gpx/model/Route;", "Landroid/os/Parcelable;", "id", "", "userId", "title", "waypointCount", "", TypedValues.TransitionType.S_DURATION, "", "distance", "thumbnailPath", "gpxPath", "status", "Lcom/piaggio/bike/data/gpx/model/Route$Status;", "remainingPoints", "", "Lcom/piaggio/bike/database/entities/ParcelablePoints;", "displayOrderIndex", "createdAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILjava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/data/gpx/model/Route$Status;Ljava/util/List;IJ)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()Ljava/lang/String;", "getUserId", "getTitle", "getWaypointCount", "()I", "getDuration", "()J", "getDistance", "getThumbnailPath", "getGpxPath", "getStatus", "()Lcom/piaggio/bike/data/gpx/model/Route$Status;", "setStatus", "(Lcom/piaggio/bike/data/gpx/model/Route$Status;)V", "getRemainingPoints", "()Ljava/util/List;", "setRemainingPoints", "(Ljava/util/List;)V", "getDisplayOrderIndex", "setDisplayOrderIndex", "(I)V", "getCreatedAt", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "Status", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Route implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long createdAt;
    private int displayOrderIndex;
    private final int distance;
    private final long duration;
    private final String gpxPath;
    private final String id;
    private List<ParcelablePoints> remainingPoints;
    private Status status;
    private final String thumbnailPath;
    private final String title;
    private final String userId;
    private final int waypointCount;

    @JvmStatic
    public static final String getDistanceText(int i) {
        return INSTANCE.getDistanceText(i);
    }

    @JvmStatic
    public static final String getDurationText(Duration duration) {
        return INSTANCE.getDurationText(duration);
    }

    @JvmStatic
    private static final List<ParcelablePoints> readPointsList(Parcel parcel) {
        return INSTANCE.readPointsList(parcel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<ParcelablePoints> component10() {
        return this.remainingPoints;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getDisplayOrderIndex() {
        return this.displayOrderIndex;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getWaypointCount() {
        return this.waypointCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGpxPath() {
        return this.gpxPath;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    public final Route copy(String id, String userId, String title, int waypointCount, long duration, int distance, String thumbnailPath, String gpxPath, Status status, List<ParcelablePoints> remainingPoints, int displayOrderIndex, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new Route(id, userId, title, waypointCount, duration, distance, thumbnailPath, gpxPath, status, remainingPoints, displayOrderIndex, createdAt);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Route)) {
            return false;
        }
        Route route = (Route) other;
        return Intrinsics.areEqual(this.id, route.id) && Intrinsics.areEqual(this.userId, route.userId) && Intrinsics.areEqual(this.title, route.title) && this.waypointCount == route.waypointCount && this.duration == route.duration && this.distance == route.distance && Intrinsics.areEqual(this.thumbnailPath, route.thumbnailPath) && Intrinsics.areEqual(this.gpxPath, route.gpxPath) && Intrinsics.areEqual(this.status, route.status) && Intrinsics.areEqual(this.remainingPoints, route.remainingPoints) && this.displayOrderIndex == route.displayOrderIndex && this.createdAt == route.createdAt;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.userId.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.waypointCount)) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.distance)) * 31;
        String str2 = this.thumbnailPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gpxPath;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.status.hashCode()) * 31;
        List<ParcelablePoints> list = this.remainingPoints;
        return ((((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + Integer.hashCode(this.displayOrderIndex)) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "Route(id=" + this.id + ", userId=" + this.userId + ", title=" + this.title + ", waypointCount=" + this.waypointCount + ", duration=" + this.duration + ", distance=" + this.distance + ", thumbnailPath=" + this.thumbnailPath + ", gpxPath=" + this.gpxPath + ", status=" + this.status + ", remainingPoints=" + this.remainingPoints + ", displayOrderIndex=" + this.displayOrderIndex + ", createdAt=" + this.createdAt + Constants.CLOSER;
    }

    public Route(String id, String userId, String str, int i, long j, int i2, String str2, String str3, Status status, List<ParcelablePoints> list, int i3, long j2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.userId = userId;
        this.title = str;
        this.waypointCount = i;
        this.duration = j;
        this.distance = i2;
        this.thumbnailPath = str2;
        this.gpxPath = str3;
        this.status = status;
        this.remainingPoints = list;
        this.displayOrderIndex = i3;
        this.createdAt = j2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getWaypointCount() {
        return this.waypointCount;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public final String getGpxPath() {
        return this.gpxPath;
    }

    public /* synthetic */ Route(String str, String str2, String str3, int i, long j, int i2, String str4, String str5, Status status, List list, int i3, long j2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, j, i2, str4, str5, (i4 & 256) != 0 ? Status.Idle.INSTANCE : status, (i4 & 512) != 0 ? null : list, (i4 & 1024) != 0 ? -1 : i3, (i4 & 2048) != 0 ? System.currentTimeMillis() : j2);
    }

    public final Status getStatus() {
        return this.status;
    }

    public final void setStatus(Status status) {
        Intrinsics.checkNotNullParameter(status, "<set-?>");
        this.status = status;
    }

    public final List<ParcelablePoints> getRemainingPoints() {
        return this.remainingPoints;
    }

    public final void setRemainingPoints(List<ParcelablePoints> list) {
        this.remainingPoints = list;
    }

    public final int getDisplayOrderIndex() {
        return this.displayOrderIndex;
    }

    public final void setDisplayOrderIndex(int i) {
        this.displayOrderIndex = i;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Route(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        String string2 = parcel.readString();
        Intrinsics.checkNotNull(string2);
        this(string, string2, parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readString(), parcel.readString(), Status.INSTANCE.convertFromValue(parcel.readInt()), INSTANCE.readPointsList(parcel), parcel.readInt(), parcel.readLong());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.userId);
        parcel.writeString(this.title);
        parcel.writeInt(this.waypointCount);
        parcel.writeLong(this.duration);
        parcel.writeInt(this.distance);
        parcel.writeString(this.thumbnailPath);
        parcel.writeString(this.gpxPath);
        parcel.writeInt(this.status.getValue());
        parcel.writeList(this.remainingPoints);
        parcel.writeInt(this.displayOrderIndex);
        parcel.writeLong(this.createdAt);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.gpx.model.Route$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Route.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000bH\u0007J\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0014J\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00142\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\u0006\u001a\u00020\u0007H\u0003¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/data/gpx/model/Route$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/piaggio/bike/data/gpx/model/Route;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/piaggio/bike/data/gpx/model/Route;", "getDurationText", "", TypedValues.TransitionType.S_DURATION, "Lcom/here/time/Duration;", "getDistanceText", "distance", "getRemainingPointsAsLocations", "", "Lcom/here/sdk/core/Location;", "remainingPoints", "Lcom/piaggio/bike/database/entities/ParcelablePoints;", "convertLocationsToParcelablePoints", "locations", "readPointsList", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<Route> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Route createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Route(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Route[] newArray(int size) {
            return new Route[size];
        }

        @JvmStatic
        public final String getDurationText(Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            long hours = duration.toHours();
            long minutes = duration.toMinutes() % ((long) 60);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "%02dh %02dm", Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @JvmStatic
        public final String getDistanceText(int distance) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "%02d.%02d km", Arrays.copyOf(new Object[]{Integer.valueOf(distance / 1000), Integer.valueOf(distance % 1000)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final List<Location> getRemainingPointsAsLocations(List<ParcelablePoints> remainingPoints) {
            if (remainingPoints == null) {
                return null;
            }
            List<ParcelablePoints> list = remainingPoints;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ParcelablePoints parcelablePoints : list) {
                arrayList.add(new Location(new GeoCoordinates(parcelablePoints.getLatitude(), parcelablePoints.getLongitude())));
            }
            return arrayList;
        }

        public final List<ParcelablePoints> convertLocationsToParcelablePoints(List<Location> locations) {
            if (locations == null) {
                return null;
            }
            List<Location> list = locations;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Location location : list) {
                arrayList.add(new ParcelablePoints(location.coordinates.latitude, location.coordinates.longitude));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final List<ParcelablePoints> readPointsList(Parcel parcel) {
            ArrayList arrayList = new ArrayList();
            parcel.readList(arrayList, ParcelablePoints.class.getClassLoader());
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: Route.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \n2\u00020\u0001:\u0003\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/data/gpx/model/Route$Status;", "", "value", "", "<init>", "(I)V", "getValue", "()I", "Idle", "Ongoing", "Companion", "Lcom/piaggio/bike/data/gpx/model/Route$Status$Idle;", "Lcom/piaggio/bike/data/gpx/model/Route$Status$Ongoing;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Status {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int value;

        public /* synthetic */ Status(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        @JvmStatic
        public static final Status convertFromValue(int i) {
            return INSTANCE.convertFromValue(i);
        }

        private Status(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }

        /* JADX INFO: compiled from: Route.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/gpx/model/Route$Status$Idle;", "Lcom/piaggio/bike/data/gpx/model/Route$Status;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Idle extends Status {
            public static final Idle INSTANCE = new Idle();

            private Idle() {
                super(0, null);
            }
        }

        /* JADX INFO: compiled from: Route.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/gpx/model/Route$Status$Ongoing;", "Lcom/piaggio/bike/data/gpx/model/Route$Status;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Ongoing extends Status {
            public static final Ongoing INSTANCE = new Ongoing();

            private Ongoing() {
                super(1, null);
            }
        }

        /* JADX INFO: compiled from: Route.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/gpx/model/Route$Status$Companion;", "", "<init>", "()V", "convertFromValue", "Lcom/piaggio/bike/data/gpx/model/Route$Status;", "value", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            public final Status convertFromValue(int value) {
                return value == Ongoing.INSTANCE.getValue() ? Ongoing.INSTANCE : Idle.INSTANCE;
            }
        }
    }
}
