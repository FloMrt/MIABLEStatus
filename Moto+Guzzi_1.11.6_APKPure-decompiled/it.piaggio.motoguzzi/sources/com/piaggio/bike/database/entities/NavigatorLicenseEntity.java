package com.piaggio.bike.database.entities;

import com.facebook.AuthenticationTokenClaims;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigatorLicenseEntity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J[\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/piaggio/bike/database/entities/NavigatorLicenseEntity;", "", "_id", "", "userId", "vid", "ts", "", AuthenticationTokenClaims.JSON_KEY_EXP, "brand", DeviceRequestsHelper.DEVICE_INFO_MODEL, "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "get_id", "()Ljava/lang/String;", "getUserId", "getVid", "getTs", "()J", "getExp", "getBrand", "getModel", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigatorLicenseEntity {
    private final String _id;
    private final String brand;
    private final long exp;
    private final String model;
    private final String status;
    private final long ts;
    private final String userId;
    private final String vid;

    public static /* synthetic */ NavigatorLicenseEntity copy$default(NavigatorLicenseEntity navigatorLicenseEntity, String str, String str2, String str3, long j, long j2, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = navigatorLicenseEntity._id;
        }
        if ((i & 2) != 0) {
            str2 = navigatorLicenseEntity.userId;
        }
        if ((i & 4) != 0) {
            str3 = navigatorLicenseEntity.vid;
        }
        if ((i & 8) != 0) {
            j = navigatorLicenseEntity.ts;
        }
        if ((i & 16) != 0) {
            j2 = navigatorLicenseEntity.exp;
        }
        if ((i & 32) != 0) {
            str4 = navigatorLicenseEntity.brand;
        }
        if ((i & 64) != 0) {
            str5 = navigatorLicenseEntity.model;
        }
        if ((i & 128) != 0) {
            str6 = navigatorLicenseEntity.status;
        }
        String str7 = str6;
        String str8 = str4;
        long j3 = j2;
        long j4 = j;
        String str9 = str3;
        return navigatorLicenseEntity.copy(str, str2, str9, j4, j3, str8, str5, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_id() {
        return this._id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVid() {
        return this.vid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTs() {
        return this.ts;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getExp() {
        return this.exp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBrand() {
        return this.brand;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final NavigatorLicenseEntity copy(String _id, String userId, String vid, long ts, long exp, String brand, String model, String status) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(status, "status");
        return new NavigatorLicenseEntity(_id, userId, vid, ts, exp, brand, model, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigatorLicenseEntity)) {
            return false;
        }
        NavigatorLicenseEntity navigatorLicenseEntity = (NavigatorLicenseEntity) other;
        return Intrinsics.areEqual(this._id, navigatorLicenseEntity._id) && Intrinsics.areEqual(this.userId, navigatorLicenseEntity.userId) && Intrinsics.areEqual(this.vid, navigatorLicenseEntity.vid) && this.ts == navigatorLicenseEntity.ts && this.exp == navigatorLicenseEntity.exp && Intrinsics.areEqual(this.brand, navigatorLicenseEntity.brand) && Intrinsics.areEqual(this.model, navigatorLicenseEntity.model) && Intrinsics.areEqual(this.status, navigatorLicenseEntity.status);
    }

    public int hashCode() {
        String str = this._id;
        return ((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.vid.hashCode()) * 31) + Long.hashCode(this.ts)) * 31) + Long.hashCode(this.exp)) * 31) + this.brand.hashCode()) * 31) + this.model.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "NavigatorLicenseEntity(_id=" + this._id + ", userId=" + this.userId + ", vid=" + this.vid + ", ts=" + this.ts + ", exp=" + this.exp + ", brand=" + this.brand + ", model=" + this.model + ", status=" + this.status + Constants.CLOSER;
    }

    public NavigatorLicenseEntity(String str, String userId, String vid, long j, long j2, String brand, String model, String status) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(status, "status");
        this._id = str;
        this.userId = userId;
        this.vid = vid;
        this.ts = j;
        this.exp = j2;
        this.brand = brand;
        this.model = model;
        this.status = status;
    }

    public final String get_id() {
        return this._id;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getVid() {
        return this.vid;
    }

    public final long getTs() {
        return this.ts;
    }

    public final long getExp() {
        return this.exp;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getStatus() {
        return this.status;
    }
}
