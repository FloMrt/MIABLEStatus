package com.piaggio.bike.database.entities;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteEntity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u00017Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\u008f\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00072\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\tHÆ\u0001J\u0014\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\u0011\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0016\u0010\u0012\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001c¨\u00068"}, d2 = {"Lcom/piaggio/bike/database/entities/RouteEntity;", "", "_id", "", "userId", "title", "waypointCount", "", TypedValues.TransitionType.S_DURATION, "", "distance", "thumbnailPath", "gpxPath", "status", "remainingPoints", "", "Lcom/piaggio/bike/database/entities/ParcelablePoints;", "displayOrderIndex", "createdAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILjava/lang/String;Ljava/lang/String;ILjava/util/List;IJ)V", "get_id", "()Ljava/lang/String;", "getUserId", "getTitle", "getWaypointCount", "()I", "getDuration", "()J", "getDistance", "getThumbnailPath", "getGpxPath", "getStatus", "getRemainingPoints", "()Ljava/util/List;", "getDisplayOrderIndex", "getCreatedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "PointConverter", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteEntity {
    private final String _id;
    private final long createdAt;
    private final int displayOrderIndex;
    private final int distance;
    private final long duration;
    private final String gpxPath;
    private final List<ParcelablePoints> remainingPoints;
    private final int status;
    private final String thumbnailPath;
    private final String title;
    private final String userId;
    private final int waypointCount;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_id() {
        return this._id;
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
    public final int getStatus() {
        return this.status;
    }

    public final RouteEntity copy(String _id, String userId, String title, int waypointCount, long duration, int distance, String thumbnailPath, String gpxPath, int status, List<ParcelablePoints> remainingPoints, int displayOrderIndex, long createdAt) {
        Intrinsics.checkNotNullParameter(_id, "_id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new RouteEntity(_id, userId, title, waypointCount, duration, distance, thumbnailPath, gpxPath, status, remainingPoints, displayOrderIndex, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteEntity)) {
            return false;
        }
        RouteEntity routeEntity = (RouteEntity) other;
        return Intrinsics.areEqual(this._id, routeEntity._id) && Intrinsics.areEqual(this.userId, routeEntity.userId) && Intrinsics.areEqual(this.title, routeEntity.title) && this.waypointCount == routeEntity.waypointCount && this.duration == routeEntity.duration && this.distance == routeEntity.distance && Intrinsics.areEqual(this.thumbnailPath, routeEntity.thumbnailPath) && Intrinsics.areEqual(this.gpxPath, routeEntity.gpxPath) && this.status == routeEntity.status && Intrinsics.areEqual(this.remainingPoints, routeEntity.remainingPoints) && this.displayOrderIndex == routeEntity.displayOrderIndex && this.createdAt == routeEntity.createdAt;
    }

    public int hashCode() {
        int iHashCode = ((this._id.hashCode() * 31) + this.userId.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.waypointCount)) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.distance)) * 31;
        String str2 = this.thumbnailPath;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gpxPath;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.status)) * 31;
        List<ParcelablePoints> list = this.remainingPoints;
        return ((((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + Integer.hashCode(this.displayOrderIndex)) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "RouteEntity(_id=" + this._id + ", userId=" + this.userId + ", title=" + this.title + ", waypointCount=" + this.waypointCount + ", duration=" + this.duration + ", distance=" + this.distance + ", thumbnailPath=" + this.thumbnailPath + ", gpxPath=" + this.gpxPath + ", status=" + this.status + ", remainingPoints=" + this.remainingPoints + ", displayOrderIndex=" + this.displayOrderIndex + ", createdAt=" + this.createdAt + Constants.CLOSER;
    }

    public RouteEntity(String _id, String userId, String str, int i, long j, int i2, String str2, String str3, int i3, List<ParcelablePoints> list, int i4, long j2) {
        Intrinsics.checkNotNullParameter(_id, "_id");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this._id = _id;
        this.userId = userId;
        this.title = str;
        this.waypointCount = i;
        this.duration = j;
        this.distance = i2;
        this.thumbnailPath = str2;
        this.gpxPath = str3;
        this.status = i3;
        this.remainingPoints = list;
        this.displayOrderIndex = i4;
        this.createdAt = j2;
    }

    public final String get_id() {
        return this._id;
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

    public final int getStatus() {
        return this.status;
    }

    public final List<ParcelablePoints> getRemainingPoints() {
        return this.remainingPoints;
    }

    public final int getDisplayOrderIndex() {
        return this.displayOrderIndex;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: compiled from: RouteEntity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007J\u001a\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/database/entities/RouteEntity$PointConverter;", "", "<init>", "()V", "fromList", "", "value", "", "Lcom/piaggio/bike/database/entities/ParcelablePoints;", "toList", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PointConverter {
        public final String fromList(List<ParcelablePoints> value) {
            if (value == null) {
                return null;
            }
            return new Gson().toJson(value);
        }

        public final List<ParcelablePoints> toList(String value) {
            if (value == null) {
                return null;
            }
            Object objFromJson = new Gson().fromJson(value, new TypeToken<ParcelablePoints[]>() { // from class: com.piaggio.bike.database.entities.RouteEntity$PointConverter$toList$type$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return ArraysKt.toList((Object[]) objFromJson);
        }
    }
}
