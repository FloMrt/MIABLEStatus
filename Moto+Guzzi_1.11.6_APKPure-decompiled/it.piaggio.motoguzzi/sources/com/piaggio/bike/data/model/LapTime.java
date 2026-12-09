package com.piaggio.bike.data.model;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J[\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/piaggio/bike/data/model/LapTime;", "", "id", "", "circuitName", "settingId", "settingName", "vin", "lapTime", "", "date", "isHidden", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJZ)V", "getId", "()Ljava/lang/String;", "getCircuitName", "getSettingId", "getSettingName", "getVin", "getLapTime", "()J", "getDate", "()Z", "setHidden", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LapTime {
    private final String circuitName;
    private final long date;
    private final String id;
    private boolean isHidden;
    private final long lapTime;
    private final String settingId;
    private final String settingName;
    private final String vin;

    public static /* synthetic */ LapTime copy$default(LapTime lapTime, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lapTime.id;
        }
        if ((i & 2) != 0) {
            str2 = lapTime.circuitName;
        }
        if ((i & 4) != 0) {
            str3 = lapTime.settingId;
        }
        if ((i & 8) != 0) {
            str4 = lapTime.settingName;
        }
        if ((i & 16) != 0) {
            str5 = lapTime.vin;
        }
        if ((i & 32) != 0) {
            j = lapTime.lapTime;
        }
        if ((i & 64) != 0) {
            j2 = lapTime.date;
        }
        if ((i & 128) != 0) {
            z = lapTime.isHidden;
        }
        boolean z2 = z;
        long j3 = j2;
        long j4 = j;
        String str6 = str5;
        String str7 = str3;
        return lapTime.copy(str, str2, str7, str4, str6, j4, j3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCircuitName() {
        return this.circuitName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSettingId() {
        return this.settingId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSettingName() {
        return this.settingName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getLapTime() {
        return this.lapTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsHidden() {
        return this.isHidden;
    }

    public final LapTime copy(String id, String circuitName, String settingId, String settingName, String vin, long lapTime, long date, boolean isHidden) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(circuitName, "circuitName");
        Intrinsics.checkNotNullParameter(settingName, "settingName");
        Intrinsics.checkNotNullParameter(vin, "vin");
        return new LapTime(id, circuitName, settingId, settingName, vin, lapTime, date, isHidden);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LapTime)) {
            return false;
        }
        LapTime lapTime = (LapTime) other;
        return Intrinsics.areEqual(this.id, lapTime.id) && Intrinsics.areEqual(this.circuitName, lapTime.circuitName) && Intrinsics.areEqual(this.settingId, lapTime.settingId) && Intrinsics.areEqual(this.settingName, lapTime.settingName) && Intrinsics.areEqual(this.vin, lapTime.vin) && this.lapTime == lapTime.lapTime && this.date == lapTime.date && this.isHidden == lapTime.isHidden;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.circuitName.hashCode()) * 31;
        String str = this.settingId;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.settingName.hashCode()) * 31) + this.vin.hashCode()) * 31) + Long.hashCode(this.lapTime)) * 31) + Long.hashCode(this.date)) * 31) + Boolean.hashCode(this.isHidden);
    }

    public String toString() {
        return "LapTime(id=" + this.id + ", circuitName=" + this.circuitName + ", settingId=" + this.settingId + ", settingName=" + this.settingName + ", vin=" + this.vin + ", lapTime=" + this.lapTime + ", date=" + this.date + ", isHidden=" + this.isHidden + Constants.CLOSER;
    }

    public LapTime(String id, String circuitName, String str, String settingName, String vin, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(circuitName, "circuitName");
        Intrinsics.checkNotNullParameter(settingName, "settingName");
        Intrinsics.checkNotNullParameter(vin, "vin");
        this.id = id;
        this.circuitName = circuitName;
        this.settingId = str;
        this.settingName = settingName;
        this.vin = vin;
        this.lapTime = j;
        this.date = j2;
        this.isHidden = z;
    }

    public final String getId() {
        return this.id;
    }

    public final String getCircuitName() {
        return this.circuitName;
    }

    public final String getSettingId() {
        return this.settingId;
    }

    public final String getSettingName() {
        return this.settingName;
    }

    public final String getVin() {
        return this.vin;
    }

    public final long getLapTime() {
        return this.lapTime;
    }

    public final long getDate() {
        return this.date;
    }

    public final boolean isHidden() {
        return this.isHidden;
    }

    public final void setHidden(boolean z) {
        this.isHidden = z;
    }
}
