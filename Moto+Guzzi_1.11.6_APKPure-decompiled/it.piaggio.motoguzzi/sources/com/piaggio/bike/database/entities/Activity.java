package com.piaggio.bike.database.entities;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: Activity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002lmB'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB1\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0006\u0010a\u001a\u00020\u0004J\t\u0010b\u001a\u00020\u0004HÆ\u0003J\t\u0010c\u001a\u00020\u0004HÆ\u0003J\t\u0010d\u001a\u00020\u0004HÆ\u0003J\t\u0010e\u001a\u00020\bHÆ\u0003J1\u0010f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010g\u001a\u00020\f2\b\u0010h\u001a\u0004\u0018\u00010iHÖ\u0083\u0004J\n\u0010j\u001a\u00020*HÖ\u0081\u0004J\n\u0010k\u001a\u00020\u0004HÖ\u0081\u0004R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010/\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00102\"\u0004\b7\u00104R\u001a\u00108\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\u001a\u0010;\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00102\"\u0004\b=\u00104R\u001a\u0010>\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00102\"\u0004\b@\u00104R\u001a\u0010A\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00102\"\u0004\bC\u00104R\u001a\u0010D\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u00102\"\u0004\bF\u00104R\u001a\u0010G\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u00102\"\u0004\bI\u00104R\u001a\u0010J\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u00102\"\u0004\bL\u00104R\u001e\u0010M\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u0010\n\u0002\u0010R\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001a\u0010S\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u001d\"\u0004\bU\u0010\u001fR\u0011\u0010V\u001a\u0002008F¢\u0006\u0006\u001a\u0004\bW\u00102R\u0011\u0010X\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bX\u0010&R\u0014\u0010Y\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010\u000fR\u0014\u0010[\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010_\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010\u001d¨\u0006n"}, d2 = {"Lcom/piaggio/bike/database/entities/Activity;", "Ljava/io/Serializable;", "Lcom/piaggio/bike/database/entities/Synchronizable;", "id", "", "vehicleId", "userId", "type", "Lcom/piaggio/bike/database/entities/Activity$Type;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/database/entities/Activity$Type;)V", "isAlarmOn", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/piaggio/bike/database/entities/Activity$Type;Z)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getVehicleId", "setVehicleId", "getUserId", "setUserId", "getType", "()Lcom/piaggio/bike/database/entities/Activity$Type;", "setType", "(Lcom/piaggio/bike/database/entities/Activity$Type;)V", "timestamp", "", "getTimestamp", "()J", "setTimestamp", "(J)V", "endTimestamp", "getEndTimestamp", "()Ljava/lang/Long;", "setEndTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "()Z", "setAlarmOn", "(Z)V", "fuelLevel", "", "getFuelLevel", "()I", "setFuelLevel", "(I)V", "startingValue", "", "getStartingValue", "()D", "setStartingValue", "(D)V", "updatedValue", "getUpdatedValue", "setUpdatedValue", "avgTripFuelConsumption", "getAvgTripFuelConsumption", "setAvgTripFuelConsumption", "avgTripEnergyConsumption", "getAvgTripEnergyConsumption", "setAvgTripEnergyConsumption", "soc", "getSoc", "setSoc", "ecoLevelTrip", "getEcoLevelTrip", "setEcoLevelTrip", "tripEnergyCons", "getTripEnergyCons", "setTripEnergyCons", "tripEarnedKm", "getTripEarnedKm", "setTripEarnedKm", "tripRecoveredEnergy", "getTripRecoveredEnergy", "setTripRecoveredEnergy", "tractionControlCounter", "getTractionControlCounter", "()Ljava/lang/Integer;", "setTractionControlCounter", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "updateTimestamp", "getUpdateTimestamp", "setUpdateTimestamp", "consumedLiters", "getConsumedLiters", "isTripActivity", "syncId", "getSyncId", "syncType", "Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "getSyncType", "()Lcom/piaggio/bike/database/entities/Synchronizable$Type;", "syncTimestampSec", "getSyncTimestampSec", "getFormattedTimeStamp", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", XmlMetadataConstants.EDM_TYPE, "TypeConv", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Activity implements Serializable, Synchronizable {
    private double avgTripEnergyConsumption;
    private double avgTripFuelConsumption;
    private double ecoLevelTrip;
    private Long endTimestamp;
    private int fuelLevel;
    private String id;
    private boolean isAlarmOn;
    private double soc;
    private double startingValue;
    private long timestamp;
    private Integer tractionControlCounter;
    private double tripEarnedKm;
    private double tripEnergyCons;
    private double tripRecoveredEnergy;
    private Type type;
    private long updateTimestamp;
    private double updatedValue;
    private String userId;
    private String vehicleId;

    public static /* synthetic */ Activity copy$default(Activity activity, String str, String str2, String str3, Type type, int i, Object obj) {
        if ((i & 1) != 0) {
            str = activity.id;
        }
        if ((i & 2) != 0) {
            str2 = activity.vehicleId;
        }
        if ((i & 4) != 0) {
            str3 = activity.userId;
        }
        if ((i & 8) != 0) {
            type = activity.type;
        }
        return activity.copy(str, str2, str3, type);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVehicleId() {
        return this.vehicleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    public final Activity copy(String id, String vehicleId, String userId, Type type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(vehicleId, "vehicleId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Activity(id, vehicleId, userId, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) other;
        return Intrinsics.areEqual(this.id, activity.id) && Intrinsics.areEqual(this.vehicleId, activity.vehicleId) && Intrinsics.areEqual(this.userId, activity.userId) && this.type == activity.type;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.vehicleId.hashCode()) * 31) + this.userId.hashCode()) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "Activity(id=" + this.id + ", vehicleId=" + this.vehicleId + ", userId=" + this.userId + ", type=" + this.type + Constants.CLOSER;
    }

    public Activity(String id, String vehicleId, String userId, Type type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(vehicleId, "vehicleId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.vehicleId = vehicleId;
        this.userId = userId;
        this.type = type;
        this.tractionControlCounter = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.timestamp = jCurrentTimeMillis;
        this.updateTimestamp = jCurrentTimeMillis;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final String getVehicleId() {
        return this.vehicleId;
    }

    public final void setVehicleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleId = str;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userId = str;
    }

    public final Type getType() {
        return this.type;
    }

    public final void setType(Type type) {
        Intrinsics.checkNotNullParameter(type, "<set-?>");
        this.type = type;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final void setEndTimestamp(Long l) {
        this.endTimestamp = l;
    }

    /* JADX INFO: renamed from: isAlarmOn, reason: from getter */
    public final boolean getIsAlarmOn() {
        return this.isAlarmOn;
    }

    public final void setAlarmOn(boolean z) {
        this.isAlarmOn = z;
    }

    public final int getFuelLevel() {
        return this.fuelLevel;
    }

    public final void setFuelLevel(int i) {
        this.fuelLevel = i;
    }

    public final double getStartingValue() {
        return this.startingValue;
    }

    public final void setStartingValue(double d) {
        this.startingValue = d;
    }

    public final double getUpdatedValue() {
        return this.updatedValue;
    }

    public final void setUpdatedValue(double d) {
        this.updatedValue = d;
    }

    public final double getAvgTripFuelConsumption() {
        return this.avgTripFuelConsumption;
    }

    public final void setAvgTripFuelConsumption(double d) {
        this.avgTripFuelConsumption = d;
    }

    public final double getAvgTripEnergyConsumption() {
        return this.avgTripEnergyConsumption;
    }

    public final void setAvgTripEnergyConsumption(double d) {
        this.avgTripEnergyConsumption = d;
    }

    public final double getSoc() {
        return this.soc;
    }

    public final void setSoc(double d) {
        this.soc = d;
    }

    public final double getEcoLevelTrip() {
        return this.ecoLevelTrip;
    }

    public final void setEcoLevelTrip(double d) {
        this.ecoLevelTrip = d;
    }

    public final double getTripEnergyCons() {
        return this.tripEnergyCons;
    }

    public final void setTripEnergyCons(double d) {
        this.tripEnergyCons = d;
    }

    public final double getTripEarnedKm() {
        return this.tripEarnedKm;
    }

    public final void setTripEarnedKm(double d) {
        this.tripEarnedKm = d;
    }

    public final double getTripRecoveredEnergy() {
        return this.tripRecoveredEnergy;
    }

    public final void setTripRecoveredEnergy(double d) {
        this.tripRecoveredEnergy = d;
    }

    public final Integer getTractionControlCounter() {
        return this.tractionControlCounter;
    }

    public final void setTractionControlCounter(Integer num) {
        this.tractionControlCounter = num;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public final void setUpdateTimestamp(long j) {
        this.updateTimestamp = j;
    }

    public final double getConsumedLiters() {
        double d = this.avgTripFuelConsumption;
        if (d > 0.0d) {
            return this.updatedValue / d;
        }
        return 0.0d;
    }

    public final boolean isTripActivity() {
        return this.type == Type.TRIP;
    }

    /* JADX INFO: compiled from: Activity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/database/entities/Activity$Type;", "", "code", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "TRIP", "REFILLED", "LOW_FUEL", "BATTERY_KO", "ENGINE_CHECK", "SERVICE_CHECK", "RECHARGED", "LOW_SOC", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        TRIP("trip"),
        REFILLED("refill"),
        LOW_FUEL("lowFuel"),
        BATTERY_KO("batteryKO"),
        ENGINE_CHECK("engineCheck"),
        SERVICE_CHECK("serviceCheck"),
        RECHARGED("recharge"),
        LOW_SOC("lowSOC");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String code;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        Type(String str) {
            this.code = str;
        }

        public final String getCode() {
            return this.code;
        }
    }

    /* JADX INFO: compiled from: Activity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/database/entities/Activity$TypeConv;", "", "<init>", "()V", "toType", "Lcom/piaggio/bike/database/entities/Activity$Type;", "code", "", "toString", "status", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TypeConv {
        public final Type toType(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            for (Type type : Type.values()) {
                if (Intrinsics.areEqual(type.getCode(), code)) {
                    return type;
                }
            }
            return null;
        }

        public final String toString(Type status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return status.getCode();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Activity(String id, String vehicleId, String userId, Type type, boolean z) {
        this(id, vehicleId, userId, type);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(vehicleId, "vehicleId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.isAlarmOn = z;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public String getSyncId() {
        return this.id;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public Synchronizable.Type getSyncType() {
        return Synchronizable.Type.ACTIVITIES;
    }

    @Override // com.piaggio.bike.database.entities.Synchronizable
    public long getSyncTimestampSec() {
        return this.updateTimestamp / ((long) 1000);
    }

    public final String getFormattedTimeStamp() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm", Locale.getDefault());
        Date date = new Date(this.timestamp);
        return simpleDateFormat.format(date) + " " + simpleDateFormat2.format(date);
    }
}
