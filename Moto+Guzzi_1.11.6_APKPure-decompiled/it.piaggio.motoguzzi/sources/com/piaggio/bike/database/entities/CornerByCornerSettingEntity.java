package com.piaggio.bike.database.entities;

import com.facebook.internal.ServerProtocol;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCornerSettingEntity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006-"}, d2 = {"Lcom/piaggio/bike/database/entities/CornerByCornerSettingEntity;", "", "id", "", "circuitId", "createdBy", "name", "vehicleVin", "settings", "vehicleModel", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "createdAt", "", "modifiedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getId", "()Ljava/lang/String;", "getCircuitId", "getCreatedBy", "getName", "getVehicleVin", "getSettings", "getVehicleModel", "getVersion", "getCreatedAt", "()J", "getModifiedAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CornerByCornerSettingEntity {
    private final String circuitId;
    private final long createdAt;
    private final String createdBy;
    private final String id;
    private final long modifiedAt;
    private final String name;
    private final String settings;
    private final String vehicleModel;
    private final String vehicleVin;
    private final String version;

    public static /* synthetic */ CornerByCornerSettingEntity copy$default(CornerByCornerSettingEntity cornerByCornerSettingEntity, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cornerByCornerSettingEntity.id;
        }
        if ((i & 2) != 0) {
            str2 = cornerByCornerSettingEntity.circuitId;
        }
        if ((i & 4) != 0) {
            str3 = cornerByCornerSettingEntity.createdBy;
        }
        if ((i & 8) != 0) {
            str4 = cornerByCornerSettingEntity.name;
        }
        if ((i & 16) != 0) {
            str5 = cornerByCornerSettingEntity.vehicleVin;
        }
        if ((i & 32) != 0) {
            str6 = cornerByCornerSettingEntity.settings;
        }
        if ((i & 64) != 0) {
            str7 = cornerByCornerSettingEntity.vehicleModel;
        }
        if ((i & 128) != 0) {
            str8 = cornerByCornerSettingEntity.version;
        }
        if ((i & 256) != 0) {
            j = cornerByCornerSettingEntity.createdAt;
        }
        if ((i & 512) != 0) {
            j2 = cornerByCornerSettingEntity.modifiedAt;
        }
        long j3 = j2;
        long j4 = j;
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return cornerByCornerSettingEntity.copy(str, str2, str3, str4, str11, str12, str9, str10, j4, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getModifiedAt() {
        return this.modifiedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCircuitId() {
        return this.circuitId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreatedBy() {
        return this.createdBy;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSettings() {
        return this.settings;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final CornerByCornerSettingEntity copy(String id, String circuitId, String createdBy, String name, String vehicleVin, String settings, String vehicleModel, String version, long createdAt, long modifiedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(circuitId, "circuitId");
        Intrinsics.checkNotNullParameter(createdBy, "createdBy");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(vehicleVin, "vehicleVin");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(version, "version");
        return new CornerByCornerSettingEntity(id, circuitId, createdBy, name, vehicleVin, settings, vehicleModel, version, createdAt, modifiedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CornerByCornerSettingEntity)) {
            return false;
        }
        CornerByCornerSettingEntity cornerByCornerSettingEntity = (CornerByCornerSettingEntity) other;
        return Intrinsics.areEqual(this.id, cornerByCornerSettingEntity.id) && Intrinsics.areEqual(this.circuitId, cornerByCornerSettingEntity.circuitId) && Intrinsics.areEqual(this.createdBy, cornerByCornerSettingEntity.createdBy) && Intrinsics.areEqual(this.name, cornerByCornerSettingEntity.name) && Intrinsics.areEqual(this.vehicleVin, cornerByCornerSettingEntity.vehicleVin) && Intrinsics.areEqual(this.settings, cornerByCornerSettingEntity.settings) && Intrinsics.areEqual(this.vehicleModel, cornerByCornerSettingEntity.vehicleModel) && Intrinsics.areEqual(this.version, cornerByCornerSettingEntity.version) && this.createdAt == cornerByCornerSettingEntity.createdAt && this.modifiedAt == cornerByCornerSettingEntity.modifiedAt;
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + this.circuitId.hashCode()) * 31) + this.createdBy.hashCode()) * 31) + this.name.hashCode()) * 31) + this.vehicleVin.hashCode()) * 31) + this.settings.hashCode()) * 31) + this.vehicleModel.hashCode()) * 31) + this.version.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.modifiedAt);
    }

    public String toString() {
        return "CornerByCornerSettingEntity(id=" + this.id + ", circuitId=" + this.circuitId + ", createdBy=" + this.createdBy + ", name=" + this.name + ", vehicleVin=" + this.vehicleVin + ", settings=" + this.settings + ", vehicleModel=" + this.vehicleModel + ", version=" + this.version + ", createdAt=" + this.createdAt + ", modifiedAt=" + this.modifiedAt + Constants.CLOSER;
    }

    public CornerByCornerSettingEntity(String id, String circuitId, String createdBy, String name, String vehicleVin, String settings, String vehicleModel, String version, long j, long j2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(circuitId, "circuitId");
        Intrinsics.checkNotNullParameter(createdBy, "createdBy");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(vehicleVin, "vehicleVin");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(version, "version");
        this.id = id;
        this.circuitId = circuitId;
        this.createdBy = createdBy;
        this.name = name;
        this.vehicleVin = vehicleVin;
        this.settings = settings;
        this.vehicleModel = vehicleModel;
        this.version = version;
        this.createdAt = j;
        this.modifiedAt = j2;
    }

    public final String getId() {
        return this.id;
    }

    public final String getCircuitId() {
        return this.circuitId;
    }

    public final String getCreatedBy() {
        return this.createdBy;
    }

    public final String getName() {
        return this.name;
    }

    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public final String getSettings() {
        return this.settings;
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final String getVersion() {
        return this.version;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getModifiedAt() {
        return this.modifiedAt;
    }
}
