package com.piaggio.bike.database.entities;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.internal.security.CertificateUtil;
import com.piaggio.bike.data.service.VehicleService;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Vehicle.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\bO\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u008a\u00012\u00020\u00012\u00020\u0002:\u0002\u008a\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010y\u001a\u00020\u0004H\u0096\u0080\u0004J\u0006\u0010z\u001a\u00020\u0004J\n\u0010\u0083\u0001\u001a\u00020\u0004HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0004HÆ\u0003J\u001e\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0017\u0010\u0086\u0001\u001a\u00020\u000f2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001HÖ\u0083\u0004J\u000b\u0010\u0089\u0001\u001a\u00020\u001dHÖ\u0081\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u000bR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u000bR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010#\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\t\"\u0004\b%\u0010\u000bR\u001e\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001c\u00104\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\t\"\u0004\b6\u0010\u000bR\u001c\u00107\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\t\"\u0004\b9\u0010\u000bR\u001c\u0010:\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\t\"\u0004\b<\u0010\u000bR\u001c\u0010=\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\t\"\u0004\b?\u0010\u000bR\u001c\u0010@\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\t\"\u0004\bB\u0010\u000bR\u001e\u0010C\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010H\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001e\u0010I\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\bJ\u0010\u001f\"\u0004\bK\u0010!R\u001e\u0010L\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\bM\u0010\u001f\"\u0004\bN\u0010!R\u001e\u0010O\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\bP\u0010\u001f\"\u0004\bQ\u0010!R\u001e\u0010R\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010H\u001a\u0004\bS\u0010E\"\u0004\bT\u0010GR\u001e\u0010U\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\bV\u00100\"\u0004\bW\u00102R\u001a\u0010X\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0010\"\u0004\bY\u0010\u0012R\u001a\u0010Z\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0010\"\u0004\b[\u0010\u0012R\u001e\u0010\\\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b]\u0010\u001f\"\u0004\b^\u0010!R\u001e\u0010_\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\b`\u00100\"\u0004\ba\u00102R\u001e\u0010b\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\bc\u00100\"\u0004\bd\u00102R\u001e\u0010e\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\bf\u00100\"\u0004\bg\u00102R\u001e\u0010h\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\bi\u0010\u001f\"\u0004\bj\u0010!R\u001e\u0010k\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\bl\u0010\u001f\"\u0004\bm\u0010!R\u001e\u0010n\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\bo\u00100\"\u0004\bp\u00102R\u001e\u0010q\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u0010\n\u0002\u00103\u001a\u0004\br\u00100\"\u0004\bs\u00102R\u001a\u0010t\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u0014\u0010{\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010\tR\u0015\u0010}\u001a\u00020~8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\u0081\u0001\u001a\u00020'8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010v¨\u0006\u008b\u0001"}, d2 = {"Lcom/piaggio/bike/database/entities/Vehicle;", "Ljava/io/Serializable;", "Lcom/piaggio/bike/database/entities/Synchronizable;", VehicleService.EXTRA_VEHICLE_SERIAL, "", "userId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSerial", "()Ljava/lang/String;", "setSerial", "(Ljava/lang/String;)V", "getUserId", "setUserId", "isBTPaired", "", "()Z", "setBTPaired", "(Z)V", "name", "getName", "setName", "vin", "getVin", "setVin", "realVin", "getRealVin", "setRealVin", "dbs", "", "getDbs", "()Ljava/lang/Integer;", "setDbs", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "modelYear", "getModelYear", "setModelYear", "lastServiceDate", "", "getLastServiceDate", "()Ljava/lang/Long;", "setLastServiceDate", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "lastServiceKm", "", "getLastServiceKm", "()Ljava/lang/Double;", "setLastServiceKm", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "engine", "getEngine", "setEngine", "imageFileName", "getImageFileName", "setImageFileName", "registrationImageFileName", "getRegistrationImageFileName", "setRegistrationImageFileName", DeviceRequestsHelper.DEVICE_INFO_MODEL, "getModel", "setModel", "modelId", "getModelId", "setModelId", "hasNavigator", "getHasNavigator", "()Ljava/lang/Boolean;", "setHasNavigator", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "idModelV", "getIdModelV", "setIdModelV", "veicfg2", "getVeicfg2", "setVeicfg2", "gpsPresent", "getGpsPresent", "setGpsPresent", "cbcFlag", "getCbcFlag", "setCbcFlag", "totalMileage", "getTotalMileage", "setTotalMileage", "isImperialDistance", "setImperialDistance", "isImperialTemperature", "setImperialTemperature", "fuelLevel", "getFuelLevel", "setFuelLevel", "batteryLevel", "getBatteryLevel", "setBatteryLevel", "totalEvaluation", "getTotalEvaluation", "setTotalEvaluation", "soc", "getSoc", "setSoc", "engineAlarm", "getEngineAlarm", "setEngineAlarm", "chargesNumber", "getChargesNumber", "setChargesNumber", "lastDateForCharge", "getLastDateForCharge", "setLastDateForCharge", "batteryCapacity", "getBatteryCapacity", "setBatteryCapacity", "updateTimestamp", "getUpdateTimestamp", "()J", "setUpdateTimestamp", "(J)V", "toString", "toStringExtended", "syncId", "getSyncId", "syncType", "Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "getSyncType", "()Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "syncTimestampSec", "getSyncTimestampSec", "component1", "component2", "copy", "equals", "other", "", "hashCode", "Companion", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Vehicle implements Serializable, Synchronizable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Double batteryCapacity;
    private Double batteryLevel;
    private Boolean cbcFlag;
    private Integer chargesNumber;
    private Integer dbs;
    private String engine;
    private Integer engineAlarm;
    private Integer fuelLevel;
    private Integer gpsPresent;
    private Boolean hasNavigator;
    private Integer idModelV;
    private String imageFileName;
    private boolean isBTPaired;
    private boolean isImperialDistance;
    private boolean isImperialTemperature;
    private Double lastDateForCharge;
    private Long lastServiceDate;
    private Double lastServiceKm;
    private String model;
    private String modelId;
    private String modelYear;
    private String name;
    private String realVin;
    private String registrationImageFileName;
    private String serial;
    private Double soc;
    private Double totalEvaluation;
    private Double totalMileage;
    private long updateTimestamp;
    private String userId;
    private Integer veicfg2;
    private String vin;

    @JvmStatic
    public static final String convertBluetoothAddressToSerialNumber(String str) {
        return INSTANCE.convertBluetoothAddressToSerialNumber(str);
    }

    @JvmStatic
    public static final String convertSerialNumberToBluetoothAddress(String str) {
        return INSTANCE.convertSerialNumberToBluetoothAddress(str);
    }

    public static /* synthetic */ Vehicle copy$default(Vehicle vehicle, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vehicle.serial;
        }
        if ((i & 2) != 0) {
            str2 = vehicle.userId;
        }
        return vehicle.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSerial() {
        return this.serial;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final Vehicle copy(String serial, String userId) {
        Intrinsics.checkNotNullParameter(serial, "serial");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new Vehicle(serial, userId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Vehicle)) {
            return false;
        }
        Vehicle vehicle = (Vehicle) other;
        return Intrinsics.areEqual(this.serial, vehicle.serial) && Intrinsics.areEqual(this.userId, vehicle.userId);
    }

    public int hashCode() {
        return (this.serial.hashCode() * 31) + this.userId.hashCode();
    }

    public Vehicle(String serial, String userId) {
        Intrinsics.checkNotNullParameter(serial, "serial");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.serial = serial;
        this.userId = userId;
        this.updateTimestamp = System.currentTimeMillis();
    }

    public final String getSerial() {
        return this.serial;
    }

    public final void setSerial(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serial = str;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userId = str;
    }

    /* JADX INFO: renamed from: isBTPaired, reason: from getter */
    public final boolean getIsBTPaired() {
        return this.isBTPaired;
    }

    public final void setBTPaired(boolean z) {
        this.isBTPaired = z;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final String getVin() {
        return this.vin;
    }

    public final void setVin(String str) {
        this.vin = str;
    }

    public final String getRealVin() {
        return this.realVin;
    }

    public final void setRealVin(String str) {
        this.realVin = str;
    }

    public final Integer getDbs() {
        return this.dbs;
    }

    public final void setDbs(Integer num) {
        this.dbs = num;
    }

    public final String getModelYear() {
        return this.modelYear;
    }

    public final void setModelYear(String str) {
        this.modelYear = str;
    }

    public final Long getLastServiceDate() {
        return this.lastServiceDate;
    }

    public final void setLastServiceDate(Long l) {
        this.lastServiceDate = l;
    }

    public final Double getLastServiceKm() {
        return this.lastServiceKm;
    }

    public final void setLastServiceKm(Double d) {
        this.lastServiceKm = d;
    }

    public final String getEngine() {
        return this.engine;
    }

    public final void setEngine(String str) {
        this.engine = str;
    }

    public final String getImageFileName() {
        return this.imageFileName;
    }

    public final void setImageFileName(String str) {
        this.imageFileName = str;
    }

    public final String getRegistrationImageFileName() {
        return this.registrationImageFileName;
    }

    public final void setRegistrationImageFileName(String str) {
        this.registrationImageFileName = str;
    }

    public final String getModel() {
        return this.model;
    }

    public final void setModel(String str) {
        this.model = str;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final void setModelId(String str) {
        this.modelId = str;
    }

    public final Boolean getHasNavigator() {
        return this.hasNavigator;
    }

    public final void setHasNavigator(Boolean bool) {
        this.hasNavigator = bool;
    }

    public final Integer getIdModelV() {
        return this.idModelV;
    }

    public final void setIdModelV(Integer num) {
        this.idModelV = num;
    }

    public final Integer getVeicfg2() {
        return this.veicfg2;
    }

    public final void setVeicfg2(Integer num) {
        this.veicfg2 = num;
    }

    public final Integer getGpsPresent() {
        return this.gpsPresent;
    }

    public final void setGpsPresent(Integer num) {
        this.gpsPresent = num;
    }

    public final Boolean getCbcFlag() {
        return this.cbcFlag;
    }

    public final void setCbcFlag(Boolean bool) {
        this.cbcFlag = bool;
    }

    public final Double getTotalMileage() {
        return this.totalMileage;
    }

    public final void setTotalMileage(Double d) {
        this.totalMileage = d;
    }

    /* JADX INFO: renamed from: isImperialDistance, reason: from getter */
    public final boolean getIsImperialDistance() {
        return this.isImperialDistance;
    }

    public final void setImperialDistance(boolean z) {
        this.isImperialDistance = z;
    }

    /* JADX INFO: renamed from: isImperialTemperature, reason: from getter */
    public final boolean getIsImperialTemperature() {
        return this.isImperialTemperature;
    }

    public final void setImperialTemperature(boolean z) {
        this.isImperialTemperature = z;
    }

    public final Integer getFuelLevel() {
        return this.fuelLevel;
    }

    public final void setFuelLevel(Integer num) {
        this.fuelLevel = num;
    }

    public final Double getBatteryLevel() {
        return this.batteryLevel;
    }

    public final void setBatteryLevel(Double d) {
        this.batteryLevel = d;
    }

    public final Double getTotalEvaluation() {
        return this.totalEvaluation;
    }

    public final void setTotalEvaluation(Double d) {
        this.totalEvaluation = d;
    }

    public final Double getSoc() {
        return this.soc;
    }

    public final void setSoc(Double d) {
        this.soc = d;
    }

    public final Integer getEngineAlarm() {
        return this.engineAlarm;
    }

    public final void setEngineAlarm(Integer num) {
        this.engineAlarm = num;
    }

    public final Integer getChargesNumber() {
        return this.chargesNumber;
    }

    public final void setChargesNumber(Integer num) {
        this.chargesNumber = num;
    }

    public final Double getLastDateForCharge() {
        return this.lastDateForCharge;
    }

    public final void setLastDateForCharge(Double d) {
        this.lastDateForCharge = d;
    }

    public final Double getBatteryCapacity() {
        return this.batteryCapacity;
    }

    public final void setBatteryCapacity(Double d) {
        this.batteryCapacity = d;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public final void setUpdateTimestamp(long j) {
        this.updateTimestamp = j;
    }

    /* JADX INFO: compiled from: Vehicle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/database/entities/Vehicle$Companion;", "", "<init>", "()V", "convertBluetoothAddressToSerialNumber", "", "bluetoothAddress", "convertSerialNumberToBluetoothAddress", VehicleService.EXTRA_VEHICLE_SERIAL, "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final String convertBluetoothAddressToSerialNumber(String bluetoothAddress) {
            Intrinsics.checkNotNullParameter(bluetoothAddress, "bluetoothAddress");
            String str = bluetoothAddress;
            if (str.length() == 0) {
                return bluetoothAddress;
            }
            if (StringsKt.isBlank(str) || !StringsKt.contains$default((CharSequence) str, (CharSequence) CertificateUtil.DELIMITER, false, 2, (Object) null)) {
                return bluetoothAddress;
            }
            return "3000" + StringsKt.replace$default(bluetoothAddress, CertificateUtil.DELIMITER, "", false, 4, (Object) null);
        }

        @JvmStatic
        public final String convertSerialNumberToBluetoothAddress(String serial) {
            Intrinsics.checkNotNullParameter(serial, "serial");
            String str = serial;
            if (str.length() != 0 && !StringsKt.isBlank(str)) {
                int length = serial.length() % 2;
                if (length + ((((length ^ 2) & ((-length) | length)) >> 31) & 2) == 0) {
                    String strSubstring = serial.substring(4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return CollectionsKt.joinToString$default(StringsKt.chunked(strSubstring, 2), CertificateUtil.DELIMITER, null, null, 0, null, null, 62, null);
                }
            }
            return serial;
        }
    }

    public String toString() {
        String str = this.name;
        return str == null ? "" : str;
    }

    public final String toStringExtended() {
        return "serial: " + this.serial + ", userId; " + this.userId + ", name: " + this.name + ", isPaired: " + this.isBTPaired + ", totalMileage: " + this.totalMileage;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public String getSyncId() {
        return this.serial;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public Synchronizable.Type getSyncType() {
        return Synchronizable.Type.VEHICLES;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public long getSyncTimestampSec() {
        return this.updateTimestamp / ((long) 1000);
    }
}
