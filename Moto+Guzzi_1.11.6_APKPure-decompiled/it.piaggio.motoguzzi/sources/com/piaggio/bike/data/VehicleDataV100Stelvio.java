package com.piaggio.bike.data;

import com.dquid.sdk.core.DQData;
import com.dquid.sdk.core.DQProperty;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.data.vehicle.BaseVehicleData;
import com.piaggio.bike.utils.RadarAudioAlertManager;
import com.piaggio.bike.utils.extension.NumberExtensionKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTimeConstants;
import timber.log.Timber;

/* JADX INFO: compiled from: VehicleDataV100Stelvio.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\by\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 £\u00012\u00020\u0001:\u0004¢\u0001£\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u008f\u0001\u001a\u00030\u0090\u00012\u0016\u0010\u0091\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0093\u0001\u0012\u0005\u0012\u00030\u0094\u00010\u0092\u0001H\u0010¢\u0006\u0003\b\u0095\u0001J)\u0010\u0096\u0001\u001a\u00030\u0090\u00012\u001d\u0010\u0091\u0001\u001a\u0018\u0012\u0005\u0012\u00030\u0097\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0099\u00010\u0098\u00010\u0092\u0001H\u0016J\n\u0010\u009a\u0001\u001a\u00030\u0090\u0001H\u0002J\n\u0010\u009b\u0001\u001a\u00030\u0090\u0001H\u0002J\u0013\u0010\u009e\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u009f\u0001\u001a\u00020\u000bH\u0002J\n\u0010 \u0001\u001a\u00030\u0090\u0001H\u0014J\n\u0010¡\u0001\u001a\u00030\u0090\u0001H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R \u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b8F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0019\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u000e\u0010!\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\"\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u000e\u0010$\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\tR\u000e\u0010'\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u001e\u0010+\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019R\u000e\u0010-\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\rR\u000e\u0010/\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00100\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0019R \u00102\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00168F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0019R\u001a\u00104\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\t\"\u0004\b6\u00107R\u001a\u00108\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\t\"\u0004\b:\u00107R\u001a\u0010;\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\t\"\u0004\b=\u00107R\u001e\u0010>\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\rR\u001e\u0010?\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0019R\u000e\u0010A\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010B\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u0019R\u000e\u0010D\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010F\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0019R\u000e\u0010H\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010I\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0019R\u000e\u0010K\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010L\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0019R\u001e\u0010N\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\tR\u001e\u0010P\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\tR\u001e\u0010R\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\tR\u001e\u0010T\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\tR\u001e\u0010V\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0019R\u000e\u0010X\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010Y\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u0019R\u000e\u0010[\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\\\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00168F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0019R\u000e\u0010^\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010_\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b`\u0010\u0019R\u000e\u0010a\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010b\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bc\u0010\u0019R\u001e\u0010d\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\be\u0010\tR\u000e\u0010f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010n\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\u0019R\u000e\u0010p\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010r\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bs\u0010\u0019R\u001e\u0010t\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\tR\u001e\u0010v\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bw\u0010\u0019R\u001e\u0010x\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\by\u0010\u0019R\u001a\u0010z\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010\t\"\u0004\b|\u00107R\u001a\u0010}\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\t\"\u0004\b\u007f\u00107R\u001d\u0010\u0080\u0001\u001a\u00020\u0007X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\t\"\u0005\b\u0082\u0001\u00107R\u001d\u0010\u0083\u0001\u001a\u00020\u0007X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010\t\"\u0005\b\u0085\u0001\u00107R\u001d\u0010\u0086\u0001\u001a\u00020\u0007X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\t\"\u0005\b\u0088\u0001\u00107R\u001d\u0010\u0089\u0001\u001a\u00020\u0007X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010\t\"\u0005\b\u008b\u0001\u00107R\u001d\u0010\u008c\u0001\u001a\u00020\u0007X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010\t\"\u0005\b\u008e\u0001\u00107R\u000f\u0010\u009c\u0001\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¤\u0001"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataV100Stelvio;", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "mCommandListener", "Lcom/piaggio/bike/data/VehicleDataV100Stelvio$OnCommandListener;", "<init>", "(Lcom/piaggio/bike/data/VehicleDataV100Stelvio$OnCommandListener;)V", "navigatorInfoPopupBackgroundCode", "", "getNavigatorInfoPopupBackgroundCode", "()I", "hasUI", "", "getHasUI", "()Z", "commandListener", "getCommandListener", "()Lcom/piaggio/bike/data/VehicleDataV100Stelvio$OnCommandListener;", "setCommandListener", "value", "isBatteryLevelKo", "batteryErrorCount", "engineErrorCount", "", "odometerKm", "getOdometerKm", "()D", "tripDistanceTotalAppKm", "getTripDistanceTotalAppKm$app_motoguzziRelease", "setTripDistanceTotalAppKm$app_motoguzziRelease", "(D)V", "gas", "gasFiltered", "getGasFiltered", "rpm", "rpmFiltered", "getRpmFiltered", "rpmFiltered2", "fuelLevel", "getFuelLevel", "consumptionLh", "consumptionKml", "consumptionKmlFiltered", "getConsumptionKmlFiltered", "avgConsumptionKml", "getAvgConsumptionKml", "consumedLiters", "isEngineAlarm", "externalTemperature", "externalTemperatureCelsius", "getExternalTemperatureCelsius", "batteryLevel", "getBatteryLevel", "engineAlarm", "getEngineAlarm", "setEngineAlarm", "(I)V", "urgentService", "getUrgentService", "setUrgentService", "warningLamp", "getWarningLamp", "setWarningLamp", "isServiceNeeded", "residualRangeKm", "getResidualRangeKm", "acceleration", "accelerationFiltered", "getAccelerationFiltered", "speedometerPrev", "slip", "slipFiltered", "getSlipFiltered", "torque", "torqueFiltered", "getTorqueFiltered", "power", "powerFiltered", "getPowerFiltered", "tractionControlLevel", "getTractionControlLevel", "tractionControlStatus", "getTractionControlStatus", "tractionControlCounter", "getTractionControlCounter", "absMap", "getAbsMap", "brakePressureFront", "getBrakePressureFront", "brakePressureFrontPrev", "tipOverSensor", "getTipOverSensor", "rollAngle", "rollAngleFiltered", "getRollAngleFiltered", "lateralAcceleration", "lateralAccelerationFiltered", "getLateralAccelerationFiltered", "longitudinalAcceleration", "longitudinalAccelerationFiltered", "getLongitudinalAccelerationFiltered", "awcLevel", "getAwcLevel", "powerLimitation", "upShort", "downShort", "page", "centLong", "upShortPrev", "downShortPrev", "centLongPrev", "tripEvaluation", "getTripEvaluation", "wheelRatio", "frontSpeed", "gear", "getGear", "oilAlarm", "getOilAlarm", "engineTemp", "getEngineTemp", "oilTemp", "getOilTemp", "leftBlindSpotWarning", "getLeftBlindSpotWarning", "setLeftBlindSpotWarning", "rightBlindSpotWarning", "getRightBlindSpotWarning", "setRightBlindSpotWarning", "forwardCollisionWarning", "getForwardCollisionWarning", "setForwardCollisionWarning", "prevLeftBlindSpotWarning", "getPrevLeftBlindSpotWarning", "setPrevLeftBlindSpotWarning", "prevRightBlindSpotWarning", "getPrevRightBlindSpotWarning", "setPrevRightBlindSpotWarning", "prevForwardCollisionWarning", "getPrevForwardCollisionWarning", "setPrevForwardCollisionWarning", "fcwBuzzerToggle", "getFcwBuzzerToggle", "setFcwBuzzerToggle", "setData", "", "properties", "", "", "", "setData$app_motoguzziRelease", "updateData", "Lcom/dquid/sdk/core/DQProperty;", "", "Lcom/dquid/sdk/core/DQData;", "handleRadarValues", "updateValues", "countGas", "countRpm", "calculateValues", "isSimulating", "onLowLatencyDataRefresh", "calculateCommand", "OnCommandListener", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleDataV100Stelvio extends BaseVehicleData {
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
    private int centLongPrev;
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
    private int fcwBuzzerToggle;
    private int forwardCollisionWarning;
    private double frontSpeed;
    private int fuelLevel;
    private double gas;
    private double gasFiltered;
    private double gear;
    private final boolean hasUI;
    private boolean isBatteryLevelKo;
    private boolean isEngineAlarm;
    private boolean isServiceNeeded;
    private double lateralAcceleration;
    private double lateralAccelerationFiltered;
    private int leftBlindSpotWarning;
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
    private int prevForwardCollisionWarning;
    private int prevLeftBlindSpotWarning;
    private int prevRightBlindSpotWarning;
    private double residualRangeKm;
    private int rightBlindSpotWarning;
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
    private int urgentService;
    private int warningLamp;
    private double wheelRatio;
    private static final String TAG = VehicleDataV100Stelvio.class.getName();

    /* JADX INFO: compiled from: VehicleDataV100Stelvio.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataV100Stelvio$OnCommandListener;", "", "onCommandReceived", "", BLE.MusicManagement.NAME, "Lcom/piaggio/bike/data/VehicleDataV100Stelvio$OnCommandListener$Command;", "Command", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnCommandListener {

        /* JADX INFO: compiled from: VehicleDataV100Stelvio.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataV100Stelvio$OnCommandListener$Command;", "", "<init>", "(Ljava/lang/String;I)V", "UP", "CENTER_LONG", "DOWN", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum Command {
            UP,
            CENTER_LONG,
            DOWN;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<Command> getEntries() {
                return $ENTRIES;
            }
        }

        void onCommandReceived(Command command);
    }

    public VehicleDataV100Stelvio(OnCommandListener mCommandListener) {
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

    public final double getOilTemp() {
        return this.oilTemp;
    }

    public final int getLeftBlindSpotWarning() {
        return this.leftBlindSpotWarning;
    }

    public final void setLeftBlindSpotWarning(int i) {
        this.leftBlindSpotWarning = i;
    }

    public final int getRightBlindSpotWarning() {
        return this.rightBlindSpotWarning;
    }

    public final void setRightBlindSpotWarning(int i) {
        this.rightBlindSpotWarning = i;
    }

    public final int getForwardCollisionWarning() {
        return this.forwardCollisionWarning;
    }

    public final void setForwardCollisionWarning(int i) {
        this.forwardCollisionWarning = i;
    }

    public final int getPrevLeftBlindSpotWarning() {
        return this.prevLeftBlindSpotWarning;
    }

    public final void setPrevLeftBlindSpotWarning(int i) {
        this.prevLeftBlindSpotWarning = i;
    }

    public final int getPrevRightBlindSpotWarning() {
        return this.prevRightBlindSpotWarning;
    }

    public final void setPrevRightBlindSpotWarning(int i) {
        this.prevRightBlindSpotWarning = i;
    }

    public final int getPrevForwardCollisionWarning() {
        return this.prevForwardCollisionWarning;
    }

    public final void setPrevForwardCollisionWarning(int i) {
        this.prevForwardCollisionWarning = i;
    }

    public final int getFcwBuzzerToggle() {
        return this.fcwBuzzerToggle;
    }

    public final void setFcwBuzzerToggle(int i) {
        this.fcwBuzzerToggle = i;
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    public void setData$app_motoguzziRelease(Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        super.setData$app_motoguzziRelease(properties);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    public void updateData(Map<DQProperty, ? extends List<? extends DQData>> properties) {
        Double d;
        Intrinsics.checkNotNullParameter(properties, "properties");
        super.updateData(properties);
        for (DQProperty dQProperty : properties.keySet()) {
            List<? extends DQData> list = properties.get(dQProperty);
            Intrinsics.checkNotNull(list);
            for (DQData dQData : list) {
                String name = dQProperty.getName();
                if (name != null) {
                    switch (name.hashCode()) {
                        case -2142871152:
                            if (name.equals("WHEELRATIO")) {
                                this.wheelRatio = dQData.getDoubleValue() + 0.8d;
                            }
                            break;
                        case -2031425609:
                            if (name.equals("fcw_warning")) {
                                this.forwardCollisionWarning = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -1878423082:
                            if (name.equals("PowerLimit")) {
                                this.powerLimitation = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -1852980005:
                            if (name.equals("Warning_Lamp")) {
                                this.warningLamp = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -1644614366:
                            if (name.equals("FuelLevel_DSB")) {
                                this.fuelLevel = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -1470828464:
                            if (name.equals("WHELEVEL")) {
                                this.awcLevel = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -1455866191:
                            if (name.equals("front_speed")) {
                                Double dValueOf = Double.valueOf(dQData.getDoubleValue());
                                d = dValueOf.doubleValue() <= 500.0d ? dValueOf : null;
                                this.frontSpeed = d != null ? d.doubleValue() : 0.0d;
                            }
                            break;
                        case -992138556:
                            if (name.equals("PressureFront")) {
                                this.brakePressureFront = dQData.getDoubleValue();
                            }
                            break;
                        case -844114981:
                            if (name.equals("DSB_Odometer")) {
                                this.odometerKm = dQData.getDoubleValue();
                            }
                            break;
                        case -777114556:
                            if (name.equals("TRACLEVEL")) {
                                this.tractionControlLevel = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -741778066:
                            if (name.equals("FCW_buzzer_toggle")) {
                                this.fcwBuzzerToggle = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -740014501:
                            if (name.equals("FuelRange_DSB")) {
                                this.residualRangeKm = dQData.getDoubleValue();
                            }
                            break;
                        case -663858388:
                            if (name.equals("battery_voltage")) {
                                this.batteryLevel = dQData.getDoubleValue();
                                int i = getBatteryLevel() < 11.1d ? this.batteryErrorCount + 1 : 0;
                                this.batteryErrorCount = i;
                                this.isBatteryLevelKo = i > 30;
                            }
                            break;
                        case -592853626:
                            if (name.equals("TIPOVSW")) {
                                this.tipOverSensor = dQData.getDoubleValue();
                            }
                            break;
                        case -558676781:
                            if (name.equals("consumometro")) {
                                this.consumptionKml = dQData.getDoubleValue();
                            }
                            break;
                        case -502989350:
                            if (name.equals("AccX_IMUC")) {
                                this.acceleration = dQData.getDoubleValue();
                            }
                            break;
                        case -430452160:
                            if (name.equals("WHEEL_SPEED_REAR")) {
                                Double dValueOf2 = Double.valueOf(dQData.getDoubleValue());
                                d = dValueOf2.doubleValue() <= 500.0d ? dValueOf2 : null;
                                setSpeedometer(d != null ? d.doubleValue() : 0.0d);
                            }
                            break;
                        case -138427766:
                            if (name.equals("TempAir_DSB")) {
                                this.externalTemperature = dQData.getDoubleValue();
                            }
                            break;
                        case -135651288:
                            if (name.equals("sensore_folle")) {
                                this.gear = dQData.getDoubleValue() <= 7.0d ? dQData.getDoubleValue() : 0.0d;
                            }
                            break;
                        case 2095:
                            if (name.equals("B1")) {
                                setHasNavigator(true);
                            }
                            break;
                        case 70329:
                            if (name.equals("GAS")) {
                                this.gas = dQData.getDoubleValue();
                            }
                            break;
                        case 76336:
                            if (name.equals("MIL")) {
                                this.engineAlarm = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 64238562:
                            if (name.equals("CMELS")) {
                                this.torque = Math.max(0.0d, (dQData.getDoubleValue() * ((double) 105)) / ((double) 129));
                            }
                            break;
                        case 79771282:
                            if (name.equals("TH2OC")) {
                                this.engineTemp = dQData.getDoubleValue();
                            }
                            break;
                        case 80001829:
                            if (name.equals("TOILC")) {
                                this.oilTemp = dQData.getDoubleValue();
                            }
                            break;
                        case 557808156:
                            if (name.equals("APRC_STATO")) {
                                if (this.tractionControlStatus == 0 && ((int) dQData.getDoubleValue()) == 2) {
                                    this.tractionControlCounter++;
                                }
                                this.tractionControlStatus = ((int) dQData.getDoubleValue()) != 2 ? 0 : 1;
                            }
                            break;
                        case 593886103:
                            if (name.equals("URGENT_Service")) {
                                this.urgentService = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 765076308:
                            if (name.equals("OilAlarmSt_DSB")) {
                                this.oilAlarm = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1194664970:
                            if (name.equals("engine_speed")) {
                                this.rpm = dQData.getDoubleValue();
                            }
                            break;
                        case 1195726296:
                            if (name.equals("up_short")) {
                                this.upShort = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1573230363:
                            if (name.equals("RollAngle_IMUC")) {
                                this.rollAngle = dQData.getDoubleValue();
                            }
                            break;
                        case 1670875807:
                            if (name.equals("down_short")) {
                                this.downShort = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1671831590:
                            if (name.equals("center_long")) {
                                this.centLong = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1924427722:
                            if (name.equals("ABSmap")) {
                                this.absMap = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1950025001:
                            if (name.equals("ActivePage_DSB")) {
                                this.page = (int) dQData.getDoubleValue();
                            }
                            break;
                    }
                }
            }
        }
        updateValues();
        calculateValues(false);
        calculateCommand();
        handleRadarValues();
    }

    private final void handleRadarValues() {
        Timber.INSTANCE.d("blis_left_warning " + this.leftBlindSpotWarning, new Object[0]);
        Timber.INSTANCE.d("blis_right_warning " + this.rightBlindSpotWarning, new Object[0]);
        Timber.INSTANCE.d("fcw_warning " + this.forwardCollisionWarning, new Object[0]);
        Timber.INSTANCE.d("FCW_buzzer_toggle " + this.fcwBuzzerToggle, new Object[0]);
        if (this.fcwBuzzerToggle == 3) {
            RadarAudioAlertManager.INSTANCE.setBuzzerEnabled(true);
        } else {
            RadarAudioAlertManager.INSTANCE.setBuzzerEnabled(false);
        }
        if (RadarAudioAlertManager.INSTANCE.isBuzzerEnabled()) {
            if (this.leftBlindSpotWarning == 3 && this.prevLeftBlindSpotWarning != 3) {
                RadarAudioAlertManager.INSTANCE.blindSpotWarningLeft();
            }
            if (this.rightBlindSpotWarning == 3 && this.prevRightBlindSpotWarning != 3) {
                RadarAudioAlertManager.INSTANCE.blindSpotWarningRight();
            }
            if (this.forwardCollisionWarning == 3 && this.prevForwardCollisionWarning != 3) {
                RadarAudioAlertManager.INSTANCE.collisionWarning();
            }
        }
        this.prevLeftBlindSpotWarning = this.leftBlindSpotWarning;
        this.prevRightBlindSpotWarning = this.rightBlindSpotWarning;
        this.prevForwardCollisionWarning = this.forwardCollisionWarning;
    }

    private final void updateValues() {
        setSpeedometerKmH(getSpeedometer());
        this.externalTemperatureCelsius = this.externalTemperature;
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
            if (this.upShort == 1 && this.downShort == 0 && this.upShortPrev == 0) {
                commandUp();
            }
            if (this.downShort == 1 && this.upShort == 0 && this.downShortPrev == 0) {
                commandDown();
            }
            if (this.centLong == 1 && this.centLongPrev == 0) {
                commandCenter();
            }
        }
        this.upShortPrev = this.upShort;
        this.downShortPrev = this.downShort;
        this.centLongPrev = this.centLong;
    }
}
