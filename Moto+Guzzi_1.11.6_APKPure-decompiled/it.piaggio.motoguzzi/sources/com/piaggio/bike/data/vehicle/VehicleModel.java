package com.piaggio.bike.data.vehicle;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.google.gson.annotations.SerializedName;
import com.piaggio.bike.R;
import com.piaggio.bike.data.notification.AppAlertManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: VehicleModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001hB\u008d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n\u0012\b\b\u0002\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\n\u0010)\u001a\u00020\u0004H\u0096\u0080\u0004J\u000e\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020,J\u0006\u0010-\u001a\u00020\u0004J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u0002000/H\u0016J\u000e\u00101\u001a\b\u0012\u0004\u0012\u0002020/H\u0016J\b\u00103\u001a\u00020\nH\u0016J\n\u00104\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u00105\u001a\u00020\nH\u0016J\b\u0010<\u001a\u00020\nH\u0016J\b\u0010=\u001a\u00020\nH\u0016J\b\u0010>\u001a\u00020\nH\u0016J\b\u0010?\u001a\u00020\nH\u0016J\b\u0010@\u001a\u00020\nH\u0016J\t\u0010M\u001a\u00020\u0004HÆ\u0003J\t\u0010N\u001a\u00020\u0004HÆ\u0003J\t\u0010O\u001a\u00020\u0004HÆ\u0003J\t\u0010P\u001a\u00020\u0004HÆ\u0003J\t\u0010Q\u001a\u00020\u0004HÆ\u0003J\t\u0010R\u001a\u00020\nHÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010T\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010U\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010V\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010 J\t\u0010W\u001a\u00020\u0004HÆ\u0003J\t\u0010X\u001a\u00020\nHÆ\u0003J\t\u0010Y\u001a\u00020\u0012HÆ\u0003J\t\u0010Z\u001a\u00020\nHÆ\u0003J\t\u0010[\u001a\u00020\nHÆ\u0003J¬\u0001\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u0010]J\u0006\u0010^\u001a\u00020\u0012J\u0014\u0010_\u001a\u00020\n2\b\u0010`\u001a\u0004\u0018\u00010aHÖ\u0083\u0004J\n\u0010b\u001a\u00020\u0012HÖ\u0081\u0004J\u0016\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020\u0012R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0016\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 R\u001a\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\r\u0010 R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u000e\u0010 R\u0016\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0016\u0010\u0010\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0016\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0013\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0016\u0010\u0014\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0014\u00106\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010:\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00109R\u0014\u0010A\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u001eR\u0014\u0010C\u001a\u00020D8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010&R\u0014\u0010I\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u001eR\u0014\u0010K\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u001e¨\u0006i"}, d2 = {"Lcom/piaggio/bike/data/vehicle/VehicleModel;", "Landroid/os/Parcelable;", "Lcom/piaggio/bike/data/vehicle/IVehicleModel;", "modelId", "", "modelFamily", "modelName", "engineSize", "engineSizeUnit", "hasNavigator", "", "fallDetection", "hasPrimaryContact", "isPMP3", "isPMP4", "dbcFileName", "displayHandleDevices", "featureBitmask", "", "supportHandlebarNavi", "supportNaviCommands", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;ZIZZ)V", "getModelId", "()Ljava/lang/String;", "getModelFamily", "getModelName", "getEngineSize", "getEngineSizeUnit", "getHasNavigator", "()Z", "getFallDetection", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasPrimaryContact", "getDbcFileName", "getDisplayHandleDevices", "getFeatureBitmask", "()I", "getSupportHandlebarNavi", "getSupportNaviCommands", "toString", "getDBCRawResourceId", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "getVehiclePictureResourceName", "getNotificationList", "", "Lcom/piaggio/bike/data/notification/AppAlertManager$NotificationType;", "getBluetoothRoleList", "Lcom/piaggio/bike/data/vehicle/IVehicleModel$BluetoothRoleType;", "dataUnitsFromAppSettings", "dealersFilter", "canManageDevices", "firstServiceKm", "", "getFirstServiceKm", "()D", "otherServiceKm", "getOtherServiceKm", "enableClockSync", "hasSeatOpener", "enableFollowMe", "hasTwoLines", "supportsHighRate", "totalMileageFromOdometer", "getTotalMileageFromOdometer", "dashboardModel", "Lcom/piaggio/bike/data/vehicle/IVehicleModel$DashboardModel;", "getDashboardModel", "()Lcom/piaggio/bike/data/vehicle/IVehicleModel$DashboardModel;", "servicesFileRawResourceId", "getServicesFileRawResourceId", "hasSearchGasStation", "getHasSearchGasStation", "advancedFeatureEnabled", "getAdvancedFeatureEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;ZIZZ)Lcom/piaggio/bike/data/vehicle/VehicleModel;", "describeContents", "equals", "other", "", "hashCode", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleModel implements Parcelable, IVehicleModel {
    public static final String ID_MG_V100 = "v100";
    public static final String ID_MG_V100_STELVIO = "v100_stelvio";
    public static final String ID_MG_V85 = "mg_v85";
    public static final String ID_MG_V85_2023 = "mg_v85_2023";
    public static final String ID_V7_EURO4 = "v7_euro4";
    public static final String ID_V7_SPECIAL = "v7_special";
    public static final String ID_V7_STONE = "v7_stone";
    public static final String ID_V7_STONE_E5 = "v7_stone_e5";
    public static final String ID_V9_EURO4 = "v9_euro4";
    public static final String ID_V9_EURO5 = "v9_euro5";

    @SerializedName("dbc_filename")
    private final String dbcFileName;

    @SerializedName("display_handle_devices")
    private final boolean displayHandleDevices;

    @SerializedName("engine_size")
    private final String engineSize;

    @SerializedName("engine_size_unit")
    private final String engineSizeUnit;

    @SerializedName("fall_detection")
    private final Boolean fallDetection;

    @SerializedName("feature_bitmask")
    private final int featureBitmask;

    @SerializedName("navigator")
    private final boolean hasNavigator;

    @SerializedName("has_primary_contact")
    private final Boolean hasPrimaryContact;

    @SerializedName("is_pmp3")
    private final Boolean isPMP3;

    @SerializedName("is_pmp4")
    private final Boolean isPMP4;

    @SerializedName("model_family")
    private final String modelFamily;

    @SerializedName("model_id")
    private final String modelId;

    @SerializedName("model_name")
    private final String modelName;

    @SerializedName("handlebar_navi")
    private final boolean supportHandlebarNavi;

    @SerializedName("navi_commands")
    private final boolean supportNaviCommands;
    public static final Parcelable.Creator<VehicleModel> CREATOR = new Creator();

    /* JADX INFO: compiled from: VehicleModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VehicleModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VehicleModel createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            boolean z5 = true;
            if (parcel.readInt() == 0) {
                z5 = false;
            }
            Boolean boolValueOf4 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0 ? z5 : false);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0 ? z5 : false);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0 ? z5 : false);
            }
            if (parcel.readInt() != 0) {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0 ? z5 : false);
            }
            Boolean bool = boolValueOf3;
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = false;
                z2 = true;
            } else {
                z = false;
                z2 = false;
            }
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z3 = z;
                z4 = z5;
            } else {
                z3 = z;
                z4 = z3;
            }
            if (parcel.readInt() != 0) {
                z3 = z5;
            }
            return new VehicleModel(string, string2, string3, string4, string5, z5, boolValueOf, boolValueOf2, bool, boolValueOf4, string6, z2, i, z4, z3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VehicleModel[] newArray(int i) {
            return new VehicleModel[i];
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsPMP4() {
        return this.isPMP4;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDbcFileName() {
        return this.dbcFileName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getDisplayHandleDevices() {
        return this.displayHandleDevices;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getFeatureBitmask() {
        return this.featureBitmask;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getSupportHandlebarNavi() {
        return this.supportHandlebarNavi;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getSupportNaviCommands() {
        return this.supportNaviCommands;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelFamily() {
        return this.modelFamily;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEngineSize() {
        return this.engineSize;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEngineSizeUnit() {
        return this.engineSizeUnit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasNavigator() {
        return this.hasNavigator;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getFallDetection() {
        return this.fallDetection;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getHasPrimaryContact() {
        return this.hasPrimaryContact;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsPMP3() {
        return this.isPMP3;
    }

    public final VehicleModel copy(String modelId, String modelFamily, String modelName, String engineSize, String engineSizeUnit, boolean hasNavigator, Boolean fallDetection, Boolean hasPrimaryContact, Boolean isPMP3, Boolean isPMP4, String dbcFileName, boolean displayHandleDevices, int featureBitmask, boolean supportHandlebarNavi, boolean supportNaviCommands) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(modelFamily, "modelFamily");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(engineSize, "engineSize");
        Intrinsics.checkNotNullParameter(engineSizeUnit, "engineSizeUnit");
        Intrinsics.checkNotNullParameter(dbcFileName, "dbcFileName");
        return new VehicleModel(modelId, modelFamily, modelName, engineSize, engineSizeUnit, hasNavigator, fallDetection, hasPrimaryContact, isPMP3, isPMP4, dbcFileName, displayHandleDevices, featureBitmask, supportHandlebarNavi, supportNaviCommands);
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean dataUnitsFromAppSettings() {
        return true;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public String dealersFilter() {
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean enableClockSync() {
        return false;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean enableFollowMe() {
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleModel)) {
            return false;
        }
        VehicleModel vehicleModel = (VehicleModel) other;
        return Intrinsics.areEqual(this.modelId, vehicleModel.modelId) && Intrinsics.areEqual(this.modelFamily, vehicleModel.modelFamily) && Intrinsics.areEqual(this.modelName, vehicleModel.modelName) && Intrinsics.areEqual(this.engineSize, vehicleModel.engineSize) && Intrinsics.areEqual(this.engineSizeUnit, vehicleModel.engineSizeUnit) && this.hasNavigator == vehicleModel.hasNavigator && Intrinsics.areEqual(this.fallDetection, vehicleModel.fallDetection) && Intrinsics.areEqual(this.hasPrimaryContact, vehicleModel.hasPrimaryContact) && Intrinsics.areEqual(this.isPMP3, vehicleModel.isPMP3) && Intrinsics.areEqual(this.isPMP4, vehicleModel.isPMP4) && Intrinsics.areEqual(this.dbcFileName, vehicleModel.dbcFileName) && this.displayHandleDevices == vehicleModel.displayHandleDevices && this.featureBitmask == vehicleModel.featureBitmask && this.supportHandlebarNavi == vehicleModel.supportHandlebarNavi && this.supportNaviCommands == vehicleModel.supportNaviCommands;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public double getFirstServiceKm() {
        return 1500.0d;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean getHasSearchGasStation() {
        return false;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean getTotalMileageFromOdometer() {
        return true;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean hasSeatOpener() {
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.modelId.hashCode() * 31) + this.modelFamily.hashCode()) * 31) + this.modelName.hashCode()) * 31) + this.engineSize.hashCode()) * 31) + this.engineSizeUnit.hashCode()) * 31) + Boolean.hashCode(this.hasNavigator)) * 31;
        Boolean bool = this.fallDetection;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasPrimaryContact;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isPMP3;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.isPMP4;
        return ((((((((((iHashCode4 + (bool4 != null ? bool4.hashCode() : 0)) * 31) + this.dbcFileName.hashCode()) * 31) + Boolean.hashCode(this.displayHandleDevices)) * 31) + Integer.hashCode(this.featureBitmask)) * 31) + Boolean.hashCode(this.supportHandlebarNavi)) * 31) + Boolean.hashCode(this.supportNaviCommands);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.modelId);
        dest.writeString(this.modelFamily);
        dest.writeString(this.modelName);
        dest.writeString(this.engineSize);
        dest.writeString(this.engineSizeUnit);
        dest.writeInt(this.hasNavigator ? 1 : 0);
        Boolean bool = this.fallDetection;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.hasPrimaryContact;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.isPMP3;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.isPMP4;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.dbcFileName);
        dest.writeInt(this.displayHandleDevices ? 1 : 0);
        dest.writeInt(this.featureBitmask);
        dest.writeInt(this.supportHandlebarNavi ? 1 : 0);
        dest.writeInt(this.supportNaviCommands ? 1 : 0);
    }

    public VehicleModel(String modelId, String modelFamily, String modelName, String engineSize, String engineSizeUnit, boolean z, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String dbcFileName, boolean z2, int i, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(modelFamily, "modelFamily");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(engineSize, "engineSize");
        Intrinsics.checkNotNullParameter(engineSizeUnit, "engineSizeUnit");
        Intrinsics.checkNotNullParameter(dbcFileName, "dbcFileName");
        this.modelId = modelId;
        this.modelFamily = modelFamily;
        this.modelName = modelName;
        this.engineSize = engineSize;
        this.engineSizeUnit = engineSizeUnit;
        this.hasNavigator = z;
        this.fallDetection = bool;
        this.hasPrimaryContact = bool2;
        this.isPMP3 = bool3;
        this.isPMP4 = bool4;
        this.dbcFileName = dbcFileName;
        this.displayHandleDevices = z2;
        this.featureBitmask = i;
        this.supportHandlebarNavi = z3;
        this.supportNaviCommands = z4;
    }

    public /* synthetic */ VehicleModel(String str, String str2, String str3, String str4, String str5, boolean z, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str6, boolean z2, int i, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, z, bool, bool2, bool3, bool4, str6, z2, (i2 & 4096) != 0 ? 0 : i, (i2 & 8192) != 0 ? false : z3, (i2 & 16384) != 0 ? false : z4);
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final String getModelFamily() {
        return this.modelFamily;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getEngineSize() {
        return this.engineSize;
    }

    public final String getEngineSizeUnit() {
        return this.engineSizeUnit;
    }

    public final boolean getHasNavigator() {
        return this.hasNavigator;
    }

    public final Boolean getFallDetection() {
        return this.fallDetection;
    }

    public final Boolean getHasPrimaryContact() {
        return this.hasPrimaryContact;
    }

    public final Boolean isPMP3() {
        return this.isPMP3;
    }

    public final Boolean isPMP4() {
        return this.isPMP4;
    }

    public final String getDbcFileName() {
        return this.dbcFileName;
    }

    public final boolean getDisplayHandleDevices() {
        return this.displayHandleDevices;
    }

    public final int getFeatureBitmask() {
        return this.featureBitmask;
    }

    public final boolean getSupportHandlebarNavi() {
        return this.supportHandlebarNavi;
    }

    public final boolean getSupportNaviCommands() {
        return this.supportNaviCommands;
    }

    public String toString() {
        return this.modelName;
    }

    public final int getDBCRawResourceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return XRResourcesUtils.INSTANCE.getRawResourceIdFromName(context, this.dbcFileName);
    }

    public final String getVehiclePictureResourceName() {
        return "ph_" + this.modelId;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_EURO4) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100_STELVIO) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_SPECIAL) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE_E5) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V85_2023) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009e, code lost:
    
        return kotlin.collections.CollectionsKt.arrayListOf(com.piaggio.bike.data.notification.AppAlertManager.NotificationType.BATTERY_ISSUE, com.piaggio.bike.data.notification.AppAlertManager.NotificationType.ENGINE_ISSUE, com.piaggio.bike.data.notification.AppAlertManager.NotificationType.SERVICE_CHECK);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO5) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO4) != false) goto L35;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<AppAlertManager.NotificationType> getNotificationList() {
        String str = this.modelId;
        switch (str.hashCode()) {
            case -2009301808:
                break;
            case -2001189240:
                break;
            case -1989745413:
                break;
            case -1076321842:
                if (str.equals(ID_MG_V85)) {
                    return CollectionsKt.arrayListOf(AppAlertManager.NotificationType.BATTERY_ISSUE, AppAlertManager.NotificationType.ENGINE_ISSUE, AppAlertManager.NotificationType.LOW_FUEL, AppAlertManager.NotificationType.SERVICE_CHECK);
                }
                throw new IllegalStateException("Unhandled vehicle " + this.modelId);
            case -1041036848:
                break;
            case -417072215:
                break;
            case -404175577:
                break;
            case 3563963:
                break;
            case 1357935147:
                break;
            case 1357935148:
                break;
            default:
                throw new IllegalStateException("Unhandled vehicle " + this.modelId);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public List<IVehicleModel.BluetoothRoleType> getBluetoothRoleList() {
        return CollectionsKt.arrayListOf(IVehicleModel.BluetoothRoleType.APP_ONLY, IVehicleModel.BluetoothRoleType.SMARTPHONE, IVehicleModel.BluetoothRoleType.HANDSFREE_DRIVER, IVehicleModel.BluetoothRoleType.HANDSFREE_PASSENGER);
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean canManageDevices() {
        String str = this.modelId;
        switch (str.hashCode()) {
            case -2009301808:
                return !str.equals(ID_MG_V85_2023);
            case -1989745413:
                return !str.equals(ID_V7_SPECIAL);
            case -417072215:
                return !str.equals(ID_V7_EURO4);
            case 1357935147:
                return !str.equals(ID_V9_EURO4);
            default:
                return true;
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public double getOtherServiceKm() {
        String str = this.modelId;
        int iHashCode = str.hashCode();
        if (iHashCode == -2009301808) {
            return !str.equals(ID_MG_V85_2023) ? 10000.0d : 12000.0d;
        }
        if (iHashCode != -1041036848) {
            return (iHashCode == 3563963 && str.equals(ID_MG_V100)) ? 12000.0d : 10000.0d;
        }
        return !str.equals(ID_MG_V100_STELVIO) ? 10000.0d : 12000.0d;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean hasTwoLines() {
        String str = this.modelId;
        int iHashCode = str.hashCode();
        if (iHashCode == -2009301808) {
            return str.equals(ID_MG_V85_2023);
        }
        if (iHashCode != -1041036848) {
            if (iHashCode != 3563963 || !str.equals(ID_MG_V100)) {
                return false;
            }
        } else if (!str.equals(ID_MG_V100_STELVIO)) {
            return false;
        }
        return true;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean supportsHighRate() {
        String str = this.modelId;
        int iHashCode = str.hashCode();
        if (iHashCode == -2009301808) {
            return str.equals(ID_MG_V85_2023);
        }
        if (iHashCode != -1041036848) {
            if (iHashCode != 3563963 || !str.equals(ID_MG_V100)) {
                return false;
            }
        } else if (!str.equals(ID_MG_V100_STELVIO)) {
            return false;
        }
        return true;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public IVehicleModel.DashboardModel getDashboardModel() {
        if (Intrinsics.areEqual(this.modelId, ID_MG_V85_2023)) {
            return IVehicleModel.DashboardModel.PMP3;
        }
        return IVehicleModel.DashboardModel.PMP2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public int getServicesFileRawResourceId() {
        String str = this.modelId;
        switch (str.hashCode()) {
            case -2009301808:
                if (str.equals(ID_MG_V85_2023)) {
                    return R.raw.service_v85_e4;
                }
                return 0;
            case -2001189240:
                if (!str.equals(ID_V7_STONE_E5)) {
                    return 0;
                }
                break;
            case -1989745413:
                if (str.equals(ID_V7_SPECIAL)) {
                    return R.raw.service_v7_v9_euro5;
                }
                return 0;
            case -1076321842:
                if (str.equals(ID_MG_V85)) {
                    return R.raw.service_v85_e4;
                }
                return 0;
            case -1041036848:
                if (str.equals(ID_MG_V100_STELVIO)) {
                    return R.raw.service_v85_e4;
                }
                return 0;
            case -417072215:
                if (str.equals(ID_V7_EURO4)) {
                    return R.raw.service_v7iii_e4;
                }
                return 0;
            case -404175577:
                if (!str.equals(ID_V7_STONE)) {
                    return 0;
                }
                break;
            case 3563963:
                if (str.equals(ID_MG_V100)) {
                    return R.raw.service_v85_e4;
                }
                return 0;
            case 1357935147:
                if (str.equals(ID_V9_EURO4)) {
                    return R.raw.service_v9_e4;
                }
                return 0;
            case 1357935148:
                if (str.equals(ID_V9_EURO5)) {
                    return R.raw.service_v7_v9_euro5;
                }
                return 0;
            default:
                return 0;
        }
        return R.raw.service_v7_v9_euro5;
    }

    @Override // com.piaggio.bike.data.vehicle.IVehicleModel
    public boolean getAdvancedFeatureEnabled() {
        return this.featureBitmask != 0;
    }
}
