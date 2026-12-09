package com.piaggio.bike.data.model;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\u000fHÆ\u0003Jo\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0014\u0010,\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\rHÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/piaggio/bike/data/model/TelemetryFile;", "", "id", "", "name", "settingName", "lapTime", "", "circuitId", "vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "date", "versionCode", "", "isSelected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JIZ)V", "getId", "()Ljava/lang/String;", "getName", "getSettingName", "getLapTime", "()J", "getCircuitId", "getVin", "getModel", "getDate", "getVersionCode", "()I", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TelemetryFile {
    private final String circuitId;
    private final long date;
    private final String id;
    private boolean isSelected;
    private final long lapTime;
    private final String model;
    private final String name;
    private final String settingName;
    private final int versionCode;
    private final String vin;

    public static /* synthetic */ TelemetryFile copy$default(TelemetryFile telemetryFile, String str, String str2, String str3, long j, String str4, String str5, String str6, long j2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = telemetryFile.id;
        }
        if ((i2 & 2) != 0) {
            str2 = telemetryFile.name;
        }
        if ((i2 & 4) != 0) {
            str3 = telemetryFile.settingName;
        }
        if ((i2 & 8) != 0) {
            j = telemetryFile.lapTime;
        }
        if ((i2 & 16) != 0) {
            str4 = telemetryFile.circuitId;
        }
        if ((i2 & 32) != 0) {
            str5 = telemetryFile.vin;
        }
        if ((i2 & 64) != 0) {
            str6 = telemetryFile.model;
        }
        if ((i2 & 128) != 0) {
            j2 = telemetryFile.date;
        }
        if ((i2 & 256) != 0) {
            i = telemetryFile.versionCode;
        }
        if ((i2 & 512) != 0) {
            z = telemetryFile.isSelected;
        }
        long j3 = j2;
        String str7 = str6;
        String str8 = str4;
        long j4 = j;
        String str9 = str3;
        return telemetryFile.copy(str, str2, str9, j4, str8, str5, str7, j3, i, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSettingName() {
        return this.settingName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getLapTime() {
        return this.lapTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCircuitId() {
        return this.circuitId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getVersionCode() {
        return this.versionCode;
    }

    public final TelemetryFile copy(String id, String name, String settingName, long lapTime, String circuitId, String vin, String model, long date, int versionCode, boolean isSelected) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(circuitId, "circuitId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        return new TelemetryFile(id, name, settingName, lapTime, circuitId, vin, model, date, versionCode, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryFile)) {
            return false;
        }
        TelemetryFile telemetryFile = (TelemetryFile) other;
        return Intrinsics.areEqual(this.id, telemetryFile.id) && Intrinsics.areEqual(this.name, telemetryFile.name) && Intrinsics.areEqual(this.settingName, telemetryFile.settingName) && this.lapTime == telemetryFile.lapTime && Intrinsics.areEqual(this.circuitId, telemetryFile.circuitId) && Intrinsics.areEqual(this.vin, telemetryFile.vin) && Intrinsics.areEqual(this.model, telemetryFile.model) && this.date == telemetryFile.date && this.versionCode == telemetryFile.versionCode && this.isSelected == telemetryFile.isSelected;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.settingName;
        return ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.lapTime)) * 31) + this.circuitId.hashCode()) * 31) + this.vin.hashCode()) * 31) + this.model.hashCode()) * 31) + Long.hashCode(this.date)) * 31) + Integer.hashCode(this.versionCode)) * 31) + Boolean.hashCode(this.isSelected);
    }

    public String toString() {
        return "TelemetryFile(id=" + this.id + ", name=" + this.name + ", settingName=" + this.settingName + ", lapTime=" + this.lapTime + ", circuitId=" + this.circuitId + ", vin=" + this.vin + ", model=" + this.model + ", date=" + this.date + ", versionCode=" + this.versionCode + ", isSelected=" + this.isSelected + Constants.CLOSER;
    }

    public TelemetryFile(String id, String name, String str, long j, String circuitId, String vin, String model, long j2, int i, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(circuitId, "circuitId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        this.id = id;
        this.name = name;
        this.settingName = str;
        this.lapTime = j;
        this.circuitId = circuitId;
        this.vin = vin;
        this.model = model;
        this.date = j2;
        this.versionCode = i;
        this.isSelected = z;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSettingName() {
        return this.settingName;
    }

    public final long getLapTime() {
        return this.lapTime;
    }

    public final String getCircuitId() {
        return this.circuitId;
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getModel() {
        return this.model;
    }

    public final long getDate() {
        return this.date;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }
}
