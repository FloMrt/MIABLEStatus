package com.piaggio.bike.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.ServerProtocol;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\t\u0010,\u001a\u00020\u0011HÆ\u0003J}\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0006\u0010.\u001a\u00020/J\u0014\u00100\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u000102HÖ\u0083\u0004J\n\u00103\u001a\u00020/HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010!¨\u0006:"}, d2 = {"Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "Landroid/os/Parcelable;", "id", "", "circuitId", "createdBy", "name", "vehicleVin", "settings", "", "Lcom/piaggio/bike/data/model/CornerByCornerSettingPoint;", "vehicleModel", ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "createdAt", "", "modifiedAt", "isLastSettingPushed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JJZ)V", "getId", "()Ljava/lang/String;", "getCircuitId", "getCreatedBy", "getName", "getVehicleVin", "getSettings", "()Ljava/util/List;", "getVehicleModel", "getVersion", "getCreatedAt", "()J", "getModifiedAt", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CornerByCornerSetting implements Parcelable {
    public static final Parcelable.Creator<CornerByCornerSetting> CREATOR = new Creator();
    private final String circuitId;
    private final long createdAt;
    private final String createdBy;
    private final String id;
    private final boolean isLastSettingPushed;
    private final long modifiedAt;
    private final String name;
    private final List<CornerByCornerSettingPoint> settings;
    private final String vehicleModel;
    private final String vehicleVin;
    private final String version;

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CornerByCornerSetting> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CornerByCornerSetting createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(CornerByCornerSettingPoint.CREATOR.createFromParcel(parcel));
            }
            return new CornerByCornerSetting(string, string2, string3, string4, string5, arrayList, parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CornerByCornerSetting[] newArray(int i) {
            return new CornerByCornerSetting[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CornerByCornerSetting copy$default(CornerByCornerSetting cornerByCornerSetting, String str, String str2, String str3, String str4, String str5, List list, String str6, String str7, long j, long j2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cornerByCornerSetting.id;
        }
        return cornerByCornerSetting.copy(str, (i & 2) != 0 ? cornerByCornerSetting.circuitId : str2, (i & 4) != 0 ? cornerByCornerSetting.createdBy : str3, (i & 8) != 0 ? cornerByCornerSetting.name : str4, (i & 16) != 0 ? cornerByCornerSetting.vehicleVin : str5, (i & 32) != 0 ? cornerByCornerSetting.settings : list, (i & 64) != 0 ? cornerByCornerSetting.vehicleModel : str6, (i & 128) != 0 ? cornerByCornerSetting.version : str7, (i & 256) != 0 ? cornerByCornerSetting.createdAt : j, (i & 512) != 0 ? cornerByCornerSetting.modifiedAt : j2, (i & 1024) != 0 ? cornerByCornerSetting.isLastSettingPushed : z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getModifiedAt() {
        return this.modifiedAt;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsLastSettingPushed() {
        return this.isLastSettingPushed;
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

    public final List<CornerByCornerSettingPoint> component6() {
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

    public final CornerByCornerSetting copy(String id, String circuitId, String createdBy, String name, String vehicleVin, List<CornerByCornerSettingPoint> settings, String vehicleModel, String version, long createdAt, long modifiedAt, boolean isLastSettingPushed) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(circuitId, "circuitId");
        Intrinsics.checkNotNullParameter(createdBy, "createdBy");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(vehicleVin, "vehicleVin");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(version, "version");
        return new CornerByCornerSetting(id, circuitId, createdBy, name, vehicleVin, settings, vehicleModel, version, createdAt, modifiedAt, isLastSettingPushed);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CornerByCornerSetting)) {
            return false;
        }
        CornerByCornerSetting cornerByCornerSetting = (CornerByCornerSetting) other;
        return Intrinsics.areEqual(this.id, cornerByCornerSetting.id) && Intrinsics.areEqual(this.circuitId, cornerByCornerSetting.circuitId) && Intrinsics.areEqual(this.createdBy, cornerByCornerSetting.createdBy) && Intrinsics.areEqual(this.name, cornerByCornerSetting.name) && Intrinsics.areEqual(this.vehicleVin, cornerByCornerSetting.vehicleVin) && Intrinsics.areEqual(this.settings, cornerByCornerSetting.settings) && Intrinsics.areEqual(this.vehicleModel, cornerByCornerSetting.vehicleModel) && Intrinsics.areEqual(this.version, cornerByCornerSetting.version) && this.createdAt == cornerByCornerSetting.createdAt && this.modifiedAt == cornerByCornerSetting.modifiedAt && this.isLastSettingPushed == cornerByCornerSetting.isLastSettingPushed;
    }

    public int hashCode() {
        return (((((((((((((((((((this.id.hashCode() * 31) + this.circuitId.hashCode()) * 31) + this.createdBy.hashCode()) * 31) + this.name.hashCode()) * 31) + this.vehicleVin.hashCode()) * 31) + this.settings.hashCode()) * 31) + this.vehicleModel.hashCode()) * 31) + this.version.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.modifiedAt)) * 31) + Boolean.hashCode(this.isLastSettingPushed);
    }

    public String toString() {
        return "CornerByCornerSetting(id=" + this.id + ", circuitId=" + this.circuitId + ", createdBy=" + this.createdBy + ", name=" + this.name + ", vehicleVin=" + this.vehicleVin + ", settings=" + this.settings + ", vehicleModel=" + this.vehicleModel + ", version=" + this.version + ", createdAt=" + this.createdAt + ", modifiedAt=" + this.modifiedAt + ", isLastSettingPushed=" + this.isLastSettingPushed + Constants.CLOSER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.circuitId);
        dest.writeString(this.createdBy);
        dest.writeString(this.name);
        dest.writeString(this.vehicleVin);
        List<CornerByCornerSettingPoint> list = this.settings;
        dest.writeInt(list.size());
        Iterator<CornerByCornerSettingPoint> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.vehicleModel);
        dest.writeString(this.version);
        dest.writeLong(this.createdAt);
        dest.writeLong(this.modifiedAt);
        dest.writeInt(this.isLastSettingPushed ? 1 : 0);
    }

    public CornerByCornerSetting(String id, String circuitId, String createdBy, String name, String vehicleVin, List<CornerByCornerSettingPoint> settings, String vehicleModel, String version, long j, long j2, boolean z) {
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
        this.isLastSettingPushed = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CornerByCornerSetting(String str, String str2, String str3, String str4, String str5, List list, String str6, String str7, long j, long j2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        if ((i & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str8 = string;
        } else {
            str8 = str;
        }
        this(str8, str2, str3, (i & 8) != 0 ? "unnamed" : str4, str5, list, str6, str7, (i & 256) != 0 ? System.currentTimeMillis() : j, (i & 512) != 0 ? System.currentTimeMillis() : j2, (i & 1024) != 0 ? false : z);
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

    public final List<CornerByCornerSettingPoint> getSettings() {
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

    public final boolean isLastSettingPushed() {
        return this.isLastSettingPushed;
    }
}
