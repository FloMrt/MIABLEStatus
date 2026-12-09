package com.piaggio.bike.data;

import android.util.Log;
import com.google.common.base.Ascii;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.vehicle.BaseVehicleData;
import com.piaggio.bike.utils.extension.NumberExtensionKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UByteArray;
import kotlin.UnsignedKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.joda.time.DateTimeConstants;
import timber.log.Timber;

/* JADX INFO: compiled from: VehicleDataV85EuroPlus.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\bl\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 ¨\u00012\u00020\u0001:\u0004§\u0001¨\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u0016\u0010\u0084\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u0085\u0001H\u0010¢\u0006\u0003\b\u0088\u0001J\u001d\u0010\u0089\u0001\u001a\u00030\u0083\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\n\u0010\u008e\u0001\u001a\u00030\u0083\u0001H\u0002J)\u0010\u008f\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0090\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J)\u0010\u0095\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0090\u00012\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0094\u0001J\u001c\u0010\u0097\u0001\u001a\u00020\u00162\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J%\u0010\u009a\u0001\u001a\u00020\u00072\b\u0010\u0091\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009e\u0001\u001a\u00020\u00072\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0013\u0010£\u0001\u001a\u00030\u0083\u00012\u0007\u0010¤\u0001\u001a\u00020\u000bH\u0002J\n\u0010¥\u0001\u001a\u00030\u0083\u0001H\u0014J\n\u0010¦\u0001\u001a\u00030\u0083\u0001H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R \u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b8F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0019\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u000e\u0010!\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u000e\u0010$\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\tR\u000e\u0010'\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u001e\u0010+\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019R\u000e\u0010-\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\rR\u000e\u0010/\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00100\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0019R \u00102\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00168F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0019R\u001a\u00104\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\t\"\u0004\b6\u00107R\u001a\u00108\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\t\"\u0004\b:\u00107R\u001a\u0010;\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u0010\u001dR\u001a\u0010>\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\t\"\u0004\b@\u00107R\u001e\u0010A\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\rR\u001e\u0010B\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0019R\u000e\u0010D\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010E\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u0019R\u000e\u0010G\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010I\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0019R\u000e\u0010K\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010L\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0019R\u000e\u0010N\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010O\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\u0019R\u001e\u0010Q\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\tR\u001e\u0010S\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bT\u0010\tR\u001e\u0010U\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\tR\u001e\u0010W\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\tR\u001e\u0010Y\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u0019R\u000e\u0010[\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\\\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0019R\u001a\u0010^\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0019\"\u0004\b`\u0010\u001dR \u0010a\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00168F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bb\u0010\u0019R\u000e\u0010c\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010d\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u0019R\u000e\u0010f\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010g\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bh\u0010\u0019R\u001e\u0010i\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bj\u0010\tR\u000e\u0010k\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010t\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\u0019R\u000e\u0010v\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010x\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\by\u0010\u0019R\u001e\u0010z\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b{\u0010\tR\u001e\u0010|\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b}\u0010\u0019R\u001e\u0010~\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\tR \u0010\u0080\u0001\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0019R\u000f\u0010¡\u0001\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006©\u0001"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus;", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "mCommandListener", "Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus$OnCommandListener;", "<init>", "(Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus$OnCommandListener;)V", "navigatorInfoPopupBackgroundCode", "", "getNavigatorInfoPopupBackgroundCode", "()I", "hasUI", "", "getHasUI", "()Z", "commandListener", "getCommandListener", "()Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus$OnCommandListener;", "setCommandListener", "value", "isBatteryLevelKo", "batteryErrorCount", "engineErrorCount", "", "odometerKm", "getOdometerKm", "()D", "tripDistanceTotalAppKm", "getTripDistanceTotalAppKm$app_motoguzziRelease", "setTripDistanceTotalAppKm$app_motoguzziRelease", "(D)V", "gas", "gasFiltered", "getGasFiltered", "rpm", "rpmFiltered", "getRpmFiltered", "rpmFiltered2", "fuelLevel", "getFuelLevel", "consumptionLh", "consumptionKml", "consumptionKmlFiltered", "getConsumptionKmlFiltered", "avgConsumptionKml", "getAvgConsumptionKml", "consumedLiters", "isEngineAlarm", "externalTemperature", "externalTemperatureCelsius", "getExternalTemperatureCelsius", "batteryLevel", "getBatteryLevel", "engineAlarm", "getEngineAlarm", "setEngineAlarm", "(I)V", "urgentService", "getUrgentService", "setUrgentService", "urgentMil", "getUrgentMil", "setUrgentMil", "warningLamp", "getWarningLamp", "setWarningLamp", "isServiceNeeded", "residualRangeKm", "getResidualRangeKm", "acceleration", "accelerationFiltered", "getAccelerationFiltered", "speedometerPrev", "slip", "slipFiltered", "getSlipFiltered", "torque", "torqueFiltered", "getTorqueFiltered", "power", "powerFiltered", "getPowerFiltered", "tractionControlLevel", "getTractionControlLevel", "tractionControlStatus", "getTractionControlStatus", "tractionControlCounter", "getTractionControlCounter", "absMap", "getAbsMap", "brakePressureFront", "getBrakePressureFront", "brakePressureFrontPrev", "tipOverSensor", "getTipOverSensor", "rollAngle", "getRollAngle", "setRollAngle", "rollAngleFiltered", "getRollAngleFiltered", "lateralAcceleration", "lateralAccelerationFiltered", "getLateralAccelerationFiltered", "longitudinalAcceleration", "longitudinalAccelerationFiltered", "getLongitudinalAccelerationFiltered", "awcLevel", "getAwcLevel", "powerLimitation", "upShort", "downShort", "leftShort", "rightShort", "page", "centLong", "upShortPrev", "downShortPrev", "tripEvaluation", "getTripEvaluation", "wheelRatio", "frontSpeed", "gear", "getGear", "oilAlarm", "getOilAlarm", "engineTemp", "getEngineTemp", "idModelV", "getIdModelV", "oilTemp", "getOilTemp", "setData", "", "properties", "", "", "", "setData$app_motoguzziRelease", "updateData", "data", "Lkotlin/UByteArray;", "updateData-GBYM_sE", "([B)V", "updateValues", "extractUrgentServiceMil", "Lkotlin/Pair;", "byteValue", "Lkotlin/UByte;", "extractUrgentServiceMil-7apg3OU", "(B)Lkotlin/Pair;", "extractFuelLevelAndRange", "extractFuelLevelAndRange-7apg3OU", "getLower4BitsAsDouble", "getLower4BitsAsDouble-7apg3OU", "(B)D", "getBit", "position", "getBit-0ky7B_Q", "(BI)I", "getBits0To1", "getBits0To1-7apg3OU", "(B)I", "countGas", "countRpm", "calculateValues", "isSimulating", "onLowLatencyDataRefresh", "calculateCommand", "OnCommandListener", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleDataV85Euro5Plus extends BaseVehicleData {
    private static final int ERROR_MAX_CONSECUTIVE_COUNT = 30;
    private static final double K_ACC = 0.1d;
    private static final double K_FUEL = 0.07d;
    private static final double K_GAS = 0.3d;
    private static final double K_LATERAL_ACC = 0.35d;
    private static final double K_LEAN_ANGLE = 0.3d;
    private static final double K_LONGITUDINAL_ACC = 0.1d;
    private static final double K_RPM = 0.1d;
    private static final double K_SLIP = 0.1d;
    private static final double K_SPEED = 0.35d;
    private static final double K_TORQUE = 0.3d;
    private static final double SIMULATE_MULTIPLIER_CONSUMPTION = 2.5d;
    private int absMap;
    private double acceleration;
    private double accelerationFiltered;
    private double avgConsumptionKml;
    private int awcLevel;
    private int batteryErrorCount;
    private double batteryLevel;
    private double brakePressureFront;
    private double brakePressureFrontPrev;
    private int centLong;
    private OnCommandListener commandListener;
    private double consumedLiters;
    private double consumptionKml;
    private double consumptionKmlFiltered;
    private double consumptionLh;
    private int countGas;
    private double countRpm;
    private int downShort;
    private int downShortPrev;
    private int engineAlarm;
    private int engineErrorCount;
    private double engineTemp;
    private double externalTemperature;
    private double externalTemperatureCelsius;
    private double frontSpeed;
    private int fuelLevel;
    private double gas;
    private double gasFiltered;
    private double gear;
    private final boolean hasUI;
    private int idModelV;
    private boolean isBatteryLevelKo;
    private boolean isEngineAlarm;
    private boolean isServiceNeeded;
    private double lateralAcceleration;
    private double lateralAccelerationFiltered;
    private int leftShort;
    private double longitudinalAcceleration;
    private double longitudinalAccelerationFiltered;
    private final int navigatorInfoPopupBackgroundCode;
    private double odometerKm;
    private int oilAlarm;
    private double oilTemp;
    private int page;
    private double power;
    private double powerFiltered;
    private int powerLimitation;
    private double residualRangeKm;
    private int rightShort;
    private double rollAngle;
    private double rollAngleFiltered;
    private double rpm;
    private double rpmFiltered;
    private double rpmFiltered2;
    private double slip;
    private double slipFiltered;
    private double speedometerPrev;
    private double tipOverSensor;
    private double torque;
    private double torqueFiltered;
    private int tractionControlCounter;
    private int tractionControlLevel;
    private int tractionControlStatus;
    private double tripDistanceTotalAppKm;
    private double tripEvaluation;
    private int upShort;
    private int upShortPrev;
    private double urgentMil;
    private int urgentService;
    private int warningLamp;
    private double wheelRatio;
    private static final String TAG = VehicleDataRs660.class.getName();

    /* JADX INFO: compiled from: VehicleDataV85EuroPlus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus$OnCommandListener;", "", "onCommandReceived", "", BLE.MusicManagement.NAME, "Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus$OnCommandListener$Command;", "Command", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnCommandListener {

        /* JADX INFO: compiled from: VehicleDataV85EuroPlus.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus$OnCommandListener$Command;", "", "<init>", "(Ljava/lang/String;I)V", "UP", "CENTER_LONG", "DOWN", "LEFT", "RIGHT", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum Command {
            UP,
            CENTER_LONG,
            DOWN,
            LEFT,
            RIGHT;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<Command> getEntries() {
                return $ENTRIES;
            }
        }

        void onCommandReceived(Command command);
    }

    /* JADX INFO: renamed from: getBits0To1-7apg3OU, reason: not valid java name */
    private final int m960getBits0To17apg3OU(byte byteValue) {
        return byteValue & 3;
    }

    /* JADX INFO: renamed from: getLower4BitsAsDouble-7apg3OU, reason: not valid java name */
    private final double m961getLower4BitsAsDouble7apg3OU(byte byteValue) {
        return byteValue & Ascii.SI;
    }

    public VehicleDataV85Euro5Plus(OnCommandListener mCommandListener) {
        Intrinsics.checkNotNullParameter(mCommandListener, "mCommandListener");
        this.navigatorInfoPopupBackgroundCode = 2;
        this.hasUI = true;
        this.commandListener = mCommandListener;
        this.fuelLevel = -1;
        this.rollAngle = -170.0d;
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    public int getNavigatorInfoPopupBackgroundCode() {
        return this.navigatorInfoPopupBackgroundCode;
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    public boolean getHasUI() {
        return this.hasUI;
    }

    public final OnCommandListener getCommandListener() {
        return this.commandListener;
    }

    public final void setCommandListener(OnCommandListener onCommandListener) {
        Intrinsics.checkNotNullParameter(onCommandListener, "<set-?>");
        this.commandListener = onCommandListener;
    }

    public final boolean isBatteryLevelKo() {
        return !isInDebounceTime() && this.isBatteryLevelKo;
    }

    public final double getOdometerKm() {
        return this.odometerKm;
    }

    /* JADX INFO: renamed from: getTripDistanceTotalAppKm$app_motoguzziRelease, reason: from getter */
    public final double getTripDistanceTotalAppKm() {
        return this.tripDistanceTotalAppKm;
    }

    public final void setTripDistanceTotalAppKm$app_motoguzziRelease(double d) {
        this.tripDistanceTotalAppKm = d;
    }

    public final double getGasFiltered() {
        return this.gasFiltered;
    }

    public final double getRpmFiltered() {
        return this.rpmFiltered;
    }

    public final int getFuelLevel() {
        return this.fuelLevel;
    }

    public final double getConsumptionKmlFiltered() {
        return this.consumptionKmlFiltered;
    }

    public final double getAvgConsumptionKml() {
        return this.avgConsumptionKml;
    }

    /* JADX INFO: renamed from: isEngineAlarm, reason: from getter */
    public final boolean getIsEngineAlarm() {
        return this.isEngineAlarm;
    }

    public final double getExternalTemperatureCelsius() {
        return this.externalTemperatureCelsius;
    }

    public final double getBatteryLevel() {
        if (isInDebounceTime()) {
            return 0.0d;
        }
        return this.batteryLevel;
    }

    public final int getEngineAlarm() {
        return this.engineAlarm;
    }

    public final void setEngineAlarm(int i) {
        this.engineAlarm = i;
    }

    public final int getUrgentService() {
        return this.urgentService;
    }

    public final void setUrgentService(int i) {
        this.urgentService = i;
    }

    public final double getUrgentMil() {
        return this.urgentMil;
    }

    public final void setUrgentMil(double d) {
        this.urgentMil = d;
    }

    public final int getWarningLamp() {
        return this.warningLamp;
    }

    public final void setWarningLamp(int i) {
        this.warningLamp = i;
    }

    /* JADX INFO: renamed from: isServiceNeeded, reason: from getter */
    public final boolean getIsServiceNeeded() {
        return this.isServiceNeeded;
    }

    public final double getResidualRangeKm() {
        return this.residualRangeKm;
    }

    public final double getAccelerationFiltered() {
        return this.accelerationFiltered;
    }

    public final double getSlipFiltered() {
        return this.slipFiltered;
    }

    public final double getTorqueFiltered() {
        return this.torqueFiltered;
    }

    public final double getPowerFiltered() {
        return this.powerFiltered;
    }

    public final int getTractionControlLevel() {
        return this.tractionControlLevel;
    }

    public final int getTractionControlStatus() {
        return this.tractionControlStatus;
    }

    public final int getTractionControlCounter() {
        return this.tractionControlCounter;
    }

    public final int getAbsMap() {
        return this.absMap;
    }

    public final double getBrakePressureFront() {
        return this.brakePressureFront;
    }

    public final double getTipOverSensor() {
        return this.tipOverSensor;
    }

    public final double getRollAngle() {
        return this.rollAngle;
    }

    public final void setRollAngle(double d) {
        this.rollAngle = d;
    }

    public final double getRollAngleFiltered() {
        return NumberExtensionKt.convertCloseZeroNumber(this.rollAngleFiltered);
    }

    public final double getLateralAccelerationFiltered() {
        return this.lateralAccelerationFiltered;
    }

    public final double getLongitudinalAccelerationFiltered() {
        return this.longitudinalAccelerationFiltered;
    }

    public final int getAwcLevel() {
        return this.awcLevel;
    }

    public final double getTripEvaluation() {
        return this.tripEvaluation;
    }

    public final double getGear() {
        return this.gear;
    }

    public final int getOilAlarm() {
        return this.oilAlarm;
    }

    public final double getEngineTemp() {
        return this.engineTemp;
    }

    public final int getIdModelV() {
        return this.idModelV;
    }

    public final double getOilTemp() {
        return this.oilTemp;
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    public void setData$app_motoguzziRelease(Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        super.setData$app_motoguzziRelease(properties);
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    /* JADX INFO: renamed from: updateData-GBYM_sE, reason: not valid java name */
    public void mo962updateDataGBYM_sE(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.mo962updateDataGBYM_sE(data);
        Log.d(TAG, "updateData");
        setHasNavigator(true);
        this.consumptionKml = UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 0) & 255) * 0.2d;
        this.rpm = (UByteArray.m1449getw2LRezQ(data, 2) & 255) + ((UByteArray.m1449getw2LRezQ(data, 1) & 255) * 256);
        double dIntValue = BaseVehicleData.INSTANCE.m1001extractHighAndLowParts7apg3OU(UByteArray.m1449getw2LRezQ(data, 3)).component1().intValue();
        this.gear = dIntValue;
        if (dIntValue > 7.0d) {
            dIntValue = 0.0d;
        }
        this.gear = dIntValue;
        Pair<Integer, Integer> pairM958extractUrgentServiceMil7apg3OU = m958extractUrgentServiceMil7apg3OU(UByteArray.m1449getw2LRezQ(data, 4));
        int iIntValue = pairM958extractUrgentServiceMil7apg3OU.component1().intValue();
        int iIntValue2 = pairM958extractUrgentServiceMil7apg3OU.component2().intValue();
        this.urgentService = iIntValue;
        this.urgentMil = iIntValue2;
        double d = 256;
        setSpeedometer((UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 6) & 255) + (UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 5) & 255) * d)) * 0.01d);
        setSpeedometer(getSpeedometer() > 500.0d ? 0.0d : getSpeedometer());
        double dUintToDouble = (UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 8) & 255) + (UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 7) & 255) * d)) * 0.01d;
        this.frontSpeed = dUintToDouble;
        if (dUintToDouble > 500.0d) {
            dUintToDouble = 0.0d;
        }
        this.frontSpeed = dUintToDouble;
        this.gas = UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 9) & 255);
        this.wheelRatio = ((UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 11) & 255) + (UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 10) & 255) * d)) * 0.001d) + 0.8d;
        this.oilAlarm = m959getBit0ky7B_Q(UByteArray.m1449getw2LRezQ(data, 12), 4);
        this.odometerKm = (UByteArray.m1449getw2LRezQ(data, 15) & 255) + ((UByteArray.m1449getw2LRezQ(data, 14) & 255) * 256) + ((UByteArray.m1449getw2LRezQ(data, 13) & 255) * 65536);
        this.page = UByteArray.m1449getw2LRezQ(data, 16) & 255;
        Pair<Integer, Integer> pairM957extractFuelLevelAndRange7apg3OU = m957extractFuelLevelAndRange7apg3OU(UByteArray.m1449getw2LRezQ(data, 17));
        int iIntValue3 = pairM957extractFuelLevelAndRange7apg3OU.component1().intValue();
        this.residualRangeKm = (((double) pairM957extractFuelLevelAndRange7apg3OU.component2().intValue()) * d) + UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 18) & 255);
        this.fuelLevel = iIntValue3;
        this.externalTemperature = UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 19) & 255) - 40.0d;
        Pair<Integer, Integer> pairM1001extractHighAndLowParts7apg3OU = BaseVehicleData.INSTANCE.m1001extractHighAndLowParts7apg3OU(UByteArray.m1449getw2LRezQ(data, 20));
        int iIntValue4 = pairM1001extractHighAndLowParts7apg3OU.component1().intValue();
        this.awcLevel = pairM1001extractHighAndLowParts7apg3OU.component2().intValue();
        this.tractionControlLevel = iIntValue4;
        Timber.INSTANCE.d("traction awcLevel " + this.awcLevel, new Object[0]);
        Timber.INSTANCE.d("traction tractionControlLevel " + this.tractionControlLevel, new Object[0]);
        int iM960getBits0To17apg3OU = m960getBits0To17apg3OU(UByteArray.m1449getw2LRezQ(data, 21));
        if (this.tractionControlStatus == 0 && iM960getBits0To17apg3OU == 2) {
            this.tractionControlCounter++;
        }
        this.tractionControlStatus = iM960getBits0To17apg3OU == 2 ? 1 : 0;
        this.absMap = BaseVehicleData.INSTANCE.m1001extractHighAndLowParts7apg3OU(UByteArray.m1449getw2LRezQ(data, 22)).component1().intValue();
        this.brakePressureFront = 0.0d;
        this.batteryLevel = UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 25) & 255) * 0.1d;
        int i = getBatteryLevel() < 11.1d ? this.batteryErrorCount + 1 : 0;
        this.batteryErrorCount = i;
        this.isBatteryLevelKo = i > 30;
        this.engineTemp = UnsignedKt.uintToDouble(UByteArray.m1449getw2LRezQ(data, 26) & 255) - 40.0d;
        this.idModelV = UByteArray.m1449getw2LRezQ(data, 27) & 255;
        PersistentPreferences persistentPreferences = PersistentPreferences.INSTANCE;
        String string = Integer.toString(this.idModelV, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        persistentPreferences.setIdmodelv(string);
        double d2 = this.rpm / ((double) 1000);
        this.torque = (((((((-0.801d) * d2) * d2) + (d2 * 9.9d)) + 12.394d) * 1.01d) * this.gas) / ((double) 100);
        this.powerLimitation = UByteArray.m1449getw2LRezQ(data, 30) & 255;
        if (getMUpdateDeltaTimeSec() > 0.0d) {
            this.acceleration = (((getSpeedometer() - this.speedometerPrev) / getMUpdateDeltaTimeSec()) / 3.6d) / 9.81d;
        }
        this.tipOverSensor = m959getBit0ky7B_Q(UByteArray.m1449getw2LRezQ(data, 33), 4);
        this.rollAngle = (((double) ((UByteArray.m1449getw2LRezQ(data, 34) & 255) + ((UByteArray.m1449getw2LRezQ(data, 35) & 255) * 256))) * 0.00549316d) - ((double) 180);
        Timber.INSTANCE.d("roll angle " + this.rollAngle, new Object[0]);
        Timber.INSTANCE.d("roll angle data[34] " + (UByteArray.m1449getw2LRezQ(data, 34) & 255), new Object[0]);
        Timber.INSTANCE.d("roll angle data[35] " + (UByteArray.m1449getw2LRezQ(data, 35) & 255), new Object[0]);
        byte bM1449getw2LRezQ = UByteArray.m1449getw2LRezQ(data, 36);
        byte bM1449getw2LRezQ2 = UByteArray.m1449getw2LRezQ(data, 37);
        this.upShort = m959getBit0ky7B_Q(bM1449getw2LRezQ, 7);
        this.downShort = m959getBit0ky7B_Q(bM1449getw2LRezQ, 5);
        this.leftShort = m959getBit0ky7B_Q(bM1449getw2LRezQ2, 7);
        this.rightShort = m959getBit0ky7B_Q(bM1449getw2LRezQ, 1);
        updateValues();
        calculateValues(false);
        calculateCommand();
    }

    private final void updateValues() {
        setSpeedometerKmH(getSpeedometer());
        this.externalTemperatureCelsius = this.externalTemperature;
    }

    /* JADX INFO: renamed from: extractUrgentServiceMil-7apg3OU, reason: not valid java name */
    private final Pair<Integer, Integer> m958extractUrgentServiceMil7apg3OU(byte byteValue) {
        return new Pair<>(Integer.valueOf((byteValue & 192) >>> 6), Integer.valueOf((byteValue & Ascii.FF) >>> 2));
    }

    /* JADX INFO: renamed from: extractFuelLevelAndRange-7apg3OU, reason: not valid java name */
    private final Pair<Integer, Integer> m957extractFuelLevelAndRange7apg3OU(byte byteValue) {
        return new Pair<>(Integer.valueOf((byteValue & 240) >>> 4), Integer.valueOf(byteValue & 7));
    }

    /* JADX INFO: renamed from: getBit-0ky7B_Q, reason: not valid java name */
    private final int m959getBit0ky7B_Q(byte byteValue, int position) {
        if (position < 0 || position >= 8) {
            throw new IllegalArgumentException("Position must be in the range 0 to 7".toString());
        }
        return (((byte) (1 << position)) & (byteValue & 255)) >>> position;
    }

    private final void calculateValues(boolean isSimulating) {
        double d;
        double d2;
        if (isSimulating) {
            d = 3.14d;
            setSpeedometerKmH(Math.abs(((double) 100) * Math.sin(getMTripTimeSec() / ((double) 40))));
            this.rpm = getSpeedometerKmH() * ((double) 60);
            d2 = 0.3d;
            this.gas = Math.max(0.0d, Math.min(((double) 200) * Math.sin(getMTripTimeSec() / ((double) 4)), 100.0d));
            this.externalTemperatureCelsius = 25.0d;
            this.consumptionLh = ((((getSpeedometerKmHFiltered() / ((double) 300)) + 0.3d) + ((getSpeedometerKmHFiltered() * getSpeedometerKmHFiltered()) / ((double) 2000))) / ((double) 3)) * SIMULATE_MULTIPLIER_CONSUMPTION;
            int i = this.countGas + 1;
            this.countGas = i;
            double d3 = this.countRpm + ((double) 10);
            this.countRpm = d3;
            if (i >= 101) {
                this.countGas = 0;
            }
            if (d3 >= 8500.0d) {
                this.countRpm = 0.0d;
            }
            this.acceleration = Math.sin(getMTripTimeSec() * 0.5d * 3.14d);
            this.rollAngle = Math.cos(getMTripTimeSec() * 0.5d * 3.14d) * ((double) 45);
        } else {
            d = 3.14d;
            d2 = 0.3d;
        }
        if (getMUpdateDeltaTimeSec() > 0.0d && this.rollAngle <= -160.0d) {
            this.acceleration = (((getSpeedometer() - this.speedometerPrev) / getMUpdateDeltaTimeSec()) / 3.6d) / 9.81d;
        }
        this.speedometerPrev = getSpeedometer();
        if (this.acceleration > 1.2d) {
            this.acceleration = 1.2d;
        }
        if (this.acceleration < -1.2d) {
            this.acceleration = -1.2d;
        }
        double dTan = Math.tan((this.rollAngle / 180.0d) * d) * 0.94d;
        this.lateralAcceleration = dTan;
        if (dTan > 1.2d) {
            this.lateralAcceleration = 1.2d;
        }
        if (this.lateralAcceleration < -1.2d) {
            this.lateralAcceleration = -1.2d;
        }
        double d4 = this.accelerationFiltered;
        this.longitudinalAcceleration = d4;
        if (d4 > 1.2d) {
            this.longitudinalAcceleration = 1.2d;
        }
        if (this.longitudinalAcceleration < -1.2d) {
            this.longitudinalAcceleration = -1.2d;
        }
        double tripDistanceKm = getTripDistanceKm();
        double speedometerKmHFiltered = getSpeedometerKmHFiltered() * getMUpdateDeltaTimeSec();
        double d5 = DateTimeConstants.SECONDS_PER_HOUR;
        setTripDistanceKm(tripDistanceKm + (speedometerKmHFiltered / d5));
        this.tripDistanceTotalAppKm = getTripDistanceTotalAppStartKm() + getTripDistanceKm();
        setAvgSpeedKmH(getMTripTimeSec() >= 1.0d ? getTripDistanceKm() / (getMTripTimeSec() / d5) : 0.0d);
        if ((this.engineAlarm == 1 || this.urgentService == 1 || this.warningLamp == 1) && this.rpmFiltered2 > 1500.0d) {
            int i2 = this.engineErrorCount;
            if (i2 >= 30) {
                this.isEngineAlarm = true;
            }
            this.engineErrorCount = i2 + 1;
        } else {
            this.engineErrorCount = 0;
        }
        double d6 = this.brakePressureFront;
        if (d6 > 100.0d) {
            this.brakePressureFront = this.brakePressureFrontPrev;
        } else {
            this.brakePressureFrontPrev = d6;
        }
        if (isSimulating) {
            this.torque = (((double) this.countGas) * 50.0d) / ((double) 100);
        }
        this.power = ((((this.torque * this.rpm) / ((double) 60)) * 6.28d) / ((double) 1000)) * 1.04d;
        if (this.consumptionKml > 50.0d) {
            this.consumptionKml = 50.0d;
        }
        if (this.consumptionKml > 4607182418800017408) {
            this.consumptionLh = getSpeedometerKmHFiltered() / this.consumptionKml;
        }
        if (this.consumptionKml >= 50.0d && this.rpm > 2000.0d) {
            this.consumptionLh = 0.0d;
        }
        double d7 = this.rpm;
        if (d7 > 600.0d && d7 < 1600.0d) {
            this.consumptionLh = d2;
        }
        double mUpdateDeltaTimeSec = this.consumedLiters + ((this.consumptionLh * getMUpdateDeltaTimeSec()) / d5);
        this.consumedLiters = mUpdateDeltaTimeSec;
        double tripDistanceKm2 = mUpdateDeltaTimeSec >= 3.0E-4d ? getTripDistanceKm() / this.consumedLiters : 0.0d;
        this.avgConsumptionKml = tripDistanceKm2;
        this.tripEvaluation = (Math.max(0.0d, Math.min(120.0d, ((0.1d * tripDistanceKm2) * tripDistanceKm2) + (tripDistanceKm2 * 2.1d))) / ((double) 120)) * ((double) 7);
        this.slip = getSpeedometer() > 4.0d ? Math.max(0.0d, (((getSpeedometer() * this.wheelRatio) - this.frontSpeed) / (getSpeedometer() * this.wheelRatio)) * ((double) 100)) : 0.0d;
        this.tractionControlLevel = Math.max(0, this.tractionControlLevel - 1);
        this.awcLevel = Math.max(0, this.awcLevel - 1);
        this.absMap = Math.max(0, this.absMap - 1);
        if (this.leftShort == 1) {
            this.centLong++;
        } else {
            this.centLong = 0;
        }
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    protected void onLowLatencyDataRefresh() {
        super.onLowLatencyDataRefresh();
        double d = (this.gasFiltered * 0.7d) + (this.gas * 0.3d);
        this.gasFiltered = d;
        if (d > 99.5d) {
            this.gasFiltered = 100.0d;
        }
        setSpeedometerKmHFiltered((getSpeedometerKmHFiltered() * 0.65d) + (getSpeedometerKmH() * 0.35d));
        double d2 = this.rpmFiltered * 0.9d;
        double d3 = this.rpm;
        double d4 = d2 + (d3 * 0.1d);
        this.rpmFiltered = d4;
        this.rpmFiltered2 = (this.rpmFiltered2 * 0.995d) + (d3 * 0.005d);
        this.consumptionKmlFiltered = (this.consumptionKmlFiltered * 0.9299999999999999d) + (this.consumptionKml * K_FUEL);
        double d5 = (this.torqueFiltered * 0.7d) + (this.torque * 0.3d);
        this.torqueFiltered = d5;
        this.accelerationFiltered = (this.accelerationFiltered * 0.9d) + (this.acceleration * 0.1d);
        this.slipFiltered = (this.slipFiltered * 0.9d) + (this.slip * 0.1d);
        this.powerFiltered = (((d5 * d4) / ((double) 60)) * 6.28d) / ((double) 1000);
        this.rollAngleFiltered = (getRollAngleFiltered() * 0.7d) + (this.rollAngle * 0.3d);
        this.lateralAccelerationFiltered = (this.lateralAccelerationFiltered * 0.65d) + (this.lateralAcceleration * 0.35d);
        this.longitudinalAccelerationFiltered = (this.longitudinalAccelerationFiltered * 0.9d) + (this.longitudinalAcceleration * 0.1d);
        if (this.powerFiltered > 85.0d) {
            this.powerFiltered = 85.0d;
        }
    }

    private final void calculateCommand() {
        if (this.page == 132) {
            if (this.upShort == 1 && this.upShortPrev == 0) {
                commandUp();
            }
            if (this.downShort == 1 && this.downShortPrev == 0) {
                commandDown();
            }
            if (this.centLong == 8) {
                commandCenter();
            }
        }
        this.upShortPrev = this.upShort;
        this.downShortPrev = this.downShort;
    }
}
