package com.piaggio.bike.data;

import android.util.Log;
import com.dquid.sdk.core.DQData;
import com.dquid.sdk.core.DQProperty;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.vehicle.BaseVehicleData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.joda.time.DateTimeConstants;

/* JADX INFO: compiled from: VehicleDataMotoguzzi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\bg\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u0000 \u0099\u00012\u00020\u0001:\u0004\u0098\u0001\u0099\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0080\u0001\u001a\u00030\u0081\u00012\u0016\u0010\u0082\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0084\u0001\u0012\u0005\u0012\u00030\u0085\u00010\u0083\u0001H\u0010¢\u0006\u0003\b\u0086\u0001J)\u0010\u0087\u0001\u001a\u00030\u0081\u00012\u001d\u0010\u0082\u0001\u001a\u0018\u0012\u0005\u0012\u00030\u0088\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u00010\u0083\u0001H\u0016J\n\u0010\u008b\u0001\u001a\u00030\u0081\u0001H\u0002J\u0013\u0010\u008e\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u008f\u0001\u001a\u00020\u000bH\u0002J\n\u0010\u0090\u0001\u001a\u00030\u0081\u0001H\u0014J\b\u0010\u0092\u0001\u001a\u00030\u0081\u0001J&\u0010\u0093\u0001\u001a\u00020\u00192\u0007\u0010\u0094\u0001\u001a\u00020\u00192\b\u0010\u0095\u0001\u001a\u00030\u0096\u00012\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R \u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b8F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u001a\u0010 \u001a\u00020\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001b\"\u0004\b\"\u0010\u001dR\u000e\u0010#\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010$\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u000e\u0010&\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010'\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u000e\u0010)\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\tR\u000e\u0010,\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00100\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001bR\u001e\u00102\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001bR\u000e\u00104\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00105\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\rR\u000e\u00106\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R \u00108\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00198F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u001bR \u0010:\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00198F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u001bR \u0010<\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00198F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u001bR\u001a\u0010>\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\t\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\t\"\u0004\bD\u0010AR\u001a\u0010E\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\t\"\u0004\bG\u0010AR\u001a\u0010H\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\t\"\u0004\bJ\u0010AR\u001a\u0010K\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\t\"\u0004\bM\u0010AR\u001e\u0010N\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\rR\u001e\u0010O\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\u001bR\u000e\u0010Q\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010T\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u001bR\u000e\u0010V\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010X\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u001bR\u000e\u0010Z\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010[\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u001bR\u000e\u0010]\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010^\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u001bR\u001e\u0010`\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\tR\u000e\u0010b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010d\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\be\u0010\tR\u000e\u0010f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010h\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bi\u0010\tR\u000e\u0010j\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010l\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\tR\u000e\u0010n\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010q\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\br\u0010\u001bR\u000e\u0010s\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010u\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bv\u0010\u001bR\u001e\u0010w\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bx\u0010\tR\u000e\u0010y\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010{\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b|\u0010\u001bR\u000e\u0010}\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0001\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0001\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u009a\u0001"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataMotoguzzi;", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "mCommandListener", "Lcom/piaggio/bike/data/VehicleDataMotoguzzi$OnCommandListener;", "<init>", "(Lcom/piaggio/bike/data/VehicleDataMotoguzzi$OnCommandListener;)V", "navigatorInfoPopupBackgroundCode", "", "getNavigatorInfoPopupBackgroundCode", "()I", "hasUI", "", "getHasUI", "()Z", "commandListener", "getCommandListener", "()Lcom/piaggio/bike/data/VehicleDataMotoguzzi$OnCommandListener;", "setCommandListener", "value", "isBatteryLevelKo", "batteryErrorCount", "batteryErrorCountE4", "batteryErrorCountE5", "engineErrorCount", "odometer", "", "getOdometer", "()D", "setOdometer", "(D)V", "odometerKm", "getOdometerKm", "tripDistanceTotalAppKm", "getTripDistanceTotalAppKm$app_motoguzziRelease", "setTripDistanceTotalAppKm$app_motoguzziRelease", "gas", "gasFiltered", "getGasFiltered", "rpm", "rpmFiltered", "getRpmFiltered", "rpmFiltered2", "fuelLevel", "getFuelLevel", "fuelLevelE4", "fuelLevelE5", "consumptionLh", "consumptionKml", "consumptionKmlFiltered", "getConsumptionKmlFiltered", "avgConsumptionKml", "getAvgConsumptionKml", "consumedLiters", "isEngineAlarm", "externalTemperature", "externalTemperatureCelsius", "batteryLevel", "getBatteryLevel", "batteryLevelE4", "getBatteryLevelE4", "batteryLevelE5", "getBatteryLevelE5", "engineAlarm", "getEngineAlarm", "setEngineAlarm", "(I)V", "urgentService", "getUrgentService", "setUrgentService", "urgentServiceE4", "getUrgentServiceE4", "setUrgentServiceE4", "urgentServiceE5", "getUrgentServiceE5", "setUrgentServiceE5", "warningLamp", "getWarningLamp", "setWarningLamp", "isServiceNeeded", "residualRangeKm", "getResidualRangeKm", "residualRangeKmE4", "residualRangeKmE5", "acceleration", "accelerationFiltered", "getAccelerationFiltered", "speedometerPrev", "slip", "slipFiltered", "getSlipFiltered", "torque", "torqueFiltered", "getTorqueFiltered", "power", "powerFiltered", "getPowerFiltered", "tractionControlLevel", "getTractionControlLevel", "tractionControlLevelE4", "tractionControlLevelE5", "tractionControlStatus", "getTractionControlStatus", "tractionControlStatusE4", "tractionControlStatusE5", "tractionControlCounter", "getTractionControlCounter", "tractionControlCounterE4", "tractionControlCounterE5", "absMap", "getAbsMap", "modeUp", "modeUpE4", "modeUpE5", "tripEvaluation", "getTripEvaluation", "wheelRatio", "frontSpeed", "gear", "getGear", "oilAlarm", "getOilAlarm", "oilAlarmE4", "oilAlarmE5", "engineTemp", "getEngineTemp", "engineTempE4", "engineTempE5", "idmodelv", "setData", "", "properties", "", "", "", "setData$app_motoguzziRelease", "updateData", "Lcom/dquid/sdk/core/DQProperty;", "", "Lcom/dquid/sdk/core/DQData;", "updateValues", "count_gas", "count_rpm", "calculateValues", "isSimulating", "onLowLatencyDataRefresh", "changed_long", "calculateCommand", "vectorComputation", "currentValue", "currentVector", "", "breakpoints", "OnCommandListener", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleDataMotoguzzi extends BaseVehicleData {
    private static final int ERROR_MAX_CONSECUTIVE_COUNT = 30;
    private static final double K_ACC = 0.05d;
    private static final double K_FUEL = 0.03d;
    private static final double K_GAS = 0.3d;
    private static final double K_RPM = 0.1d;
    private static final double K_SLIP = 0.1d;
    private static final double K_SPEED = 0.35d;
    private static final double K_TORQUE = 0.3d;
    private static final double SIMULATE_MULTIPLIER_CONSUMPTION = 2.5d;
    private int absMap;
    private double acceleration;
    private double accelerationFiltered;
    private double avgConsumptionKml;
    private int batteryErrorCount;
    private int batteryErrorCountE4;
    private int batteryErrorCountE5;
    private double batteryLevel;
    private double batteryLevelE4;
    private double batteryLevelE5;
    private double changed_long;
    private OnCommandListener commandListener;
    private double consumedLiters;
    private double consumptionKml;
    private double consumptionKmlFiltered;
    private double consumptionLh;
    private int count_gas;
    private double count_rpm;
    private int engineAlarm;
    private int engineErrorCount;
    private double engineTemp;
    private double engineTempE4;
    private double engineTempE5;
    private double externalTemperature;
    private double externalTemperatureCelsius;
    private double frontSpeed;
    private int fuelLevel;
    private int fuelLevelE4;
    private int fuelLevelE5;
    private double gas;
    private double gasFiltered;
    private double gear;
    private final boolean hasUI;
    private double idmodelv;
    private boolean isBatteryLevelKo;
    private boolean isEngineAlarm;
    private boolean isServiceNeeded;
    private double modeUp;
    private double modeUpE4;
    private double modeUpE5;
    private final int navigatorInfoPopupBackgroundCode;
    private double odometer;
    private double odometerKm;
    private int oilAlarm;
    private int oilAlarmE4;
    private int oilAlarmE5;
    private double power;
    private double powerFiltered;
    private double residualRangeKm;
    private double residualRangeKmE4;
    private double residualRangeKmE5;
    private double rpm;
    private double rpmFiltered;
    private double rpmFiltered2;
    private double slip;
    private double slipFiltered;
    private double speedometerPrev;
    private double torque;
    private double torqueFiltered;
    private int tractionControlCounter;
    private int tractionControlCounterE4;
    private int tractionControlCounterE5;
    private int tractionControlLevel;
    private int tractionControlLevelE4;
    private int tractionControlLevelE5;
    private int tractionControlStatus;
    private int tractionControlStatusE4;
    private int tractionControlStatusE5;
    private double tripDistanceTotalAppKm;
    private double tripEvaluation;
    private int urgentService;
    private int urgentServiceE4;
    private int urgentServiceE5;
    private int warningLamp;
    private double wheelRatio;
    private static final String TAG = VehicleDataMotoguzzi.class.getName();
    private static final int[] maxTorqueArray = {0, 45, 64, 66, 67, 71, 75, 78, 79, 80, 81, 82, 81, 81, 82, 82, 82, 80, 78, 76, 73, 70, 40};
    private static final int[] rpmArray = {800, 2000, 2808, 3050, 3302, 3560, 3816, 4072, 4329, 4586, 4842, 5099, 5353, 5610, 5867, 6122, 6374, 6630, 6887, 7142, 7398, 7655, 8500};

    /* JADX INFO: compiled from: VehicleDataMotoguzzi.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataMotoguzzi$OnCommandListener;", "", "onCommandReceived", "", BLE.MusicManagement.NAME, "Lcom/piaggio/bike/data/VehicleDataMotoguzzi$OnCommandListener$Command;", "Command", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnCommandListener {

        /* JADX INFO: compiled from: VehicleDataMotoguzzi.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataMotoguzzi$OnCommandListener$Command;", "", "<init>", "(Ljava/lang/String;I)V", "UP", "LONG_UP", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum Command {
            UP,
            LONG_UP;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<Command> getEntries() {
                return $ENTRIES;
            }
        }

        void onCommandReceived(Command command);
    }

    public VehicleDataMotoguzzi(OnCommandListener mCommandListener) {
        Intrinsics.checkNotNullParameter(mCommandListener, "mCommandListener");
        this.navigatorInfoPopupBackgroundCode = 2;
        this.commandListener = mCommandListener;
        this.fuelLevel = -1;
        this.fuelLevelE4 = -1;
        this.fuelLevelE5 = -1;
        this.idmodelv = 33.0d;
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

    public final double getOdometer() {
        return this.odometer;
    }

    public final void setOdometer(double d) {
        this.odometer = d;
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

    public final double getBatteryLevel() {
        if (isInDebounceTime()) {
            return 0.0d;
        }
        return this.batteryLevel;
    }

    public final double getBatteryLevelE4() {
        if (isInDebounceTime()) {
            return 0.0d;
        }
        return this.batteryLevelE4;
    }

    public final double getBatteryLevelE5() {
        if (isInDebounceTime()) {
            return 0.0d;
        }
        return this.batteryLevelE5;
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

    public final int getUrgentServiceE4() {
        return this.urgentServiceE4;
    }

    public final void setUrgentServiceE4(int i) {
        this.urgentServiceE4 = i;
    }

    public final int getUrgentServiceE5() {
        return this.urgentServiceE5;
    }

    public final void setUrgentServiceE5(int i) {
        this.urgentServiceE5 = i;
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

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    public void setData$app_motoguzziRelease(Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        super.setData$app_motoguzziRelease(properties);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    public void updateData(Map<DQProperty, ? extends List<? extends DQData>> properties) {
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
                        case -1852980005:
                            if (name.equals("Warning_Lamp")) {
                                this.warningLamp = 0;
                            }
                            break;
                        case -1455866191:
                            if (name.equals("front_speed")) {
                                this.frontSpeed = dQData.getDoubleValue() <= 500.0d ? dQData.getDoubleValue() : 0.0d;
                            }
                            break;
                        case -1315479470:
                            if (name.equals("battery_voltage_TOILC")) {
                                if (this.idmodelv <= 33.1d) {
                                    this.batteryLevelE4 = dQData.getDoubleValue() * 0.1d;
                                    int i = getBatteryLevelE4() < 11.1d ? this.batteryErrorCountE4 + 1 : 0;
                                    this.batteryErrorCountE4 = i;
                                    this.isBatteryLevelKo = i > 30;
                                } else {
                                    this.engineTempE5 = dQData.getDoubleValue() - ((double) 40);
                                }
                            }
                            break;
                        case -1145918870:
                            if (name.equals("TRACLEVEL_E4")) {
                                this.tractionControlLevelE4 = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -1145918869:
                            if (name.equals("TRACLEVEL_E5")) {
                                this.tractionControlLevelE5 = ((int) dQData.getDoubleValue()) - 1;
                            }
                            break;
                        case -1140644073:
                            if (name.equals("MODE_UP_E4")) {
                                this.modeUpE4 = dQData.getDoubleValue();
                            }
                            break;
                        case -1140644072:
                            if (name.equals("MODE_UP_E5")) {
                                this.modeUpE5 = dQData.getDoubleValue();
                            }
                            break;
                        case -1038693702:
                            if (name.equals("DSB_OilAlarmE4")) {
                                this.oilAlarmE4 = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -1038693701:
                            if (name.equals("DSB_OilAlarmE5")) {
                                this.oilAlarmE5 = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -844114981:
                            if (name.equals("DSB_Odometer")) {
                                this.odometer = dQData.getDoubleValue();
                            }
                            break;
                        case -558676781:
                            if (name.equals("consumometro")) {
                                this.consumptionKml = dQData.getDoubleValue();
                            }
                            break;
                        case -511955200:
                            if (name.equals("external_temperature")) {
                                this.externalTemperature = dQData.getDoubleValue();
                            }
                            break;
                        case -430452160:
                            if (name.equals("WHEEL_SPEED_REAR")) {
                                Double dValueOf = Double.valueOf(dQData.getDoubleValue());
                                if (dValueOf.doubleValue() > 500.0d) {
                                    dValueOf = null;
                                }
                                setSpeedometer(dValueOf != null ? dValueOf.doubleValue() : 0.0d);
                            }
                            break;
                        case -225584653:
                            if (name.equals("DSB_FuelRange_E4")) {
                                this.residualRangeKmE4 = dQData.getDoubleValue();
                            }
                            break;
                        case -225584652:
                            if (name.equals("DSB_FuelRange_E5")) {
                                this.residualRangeKmE5 = dQData.getDoubleValue();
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
                        case 81454148:
                            if (name.equals("VBATC") && this.idmodelv >= 33.1d) {
                                this.batteryLevelE5 = dQData.getDoubleValue();
                                int i2 = getBatteryLevelE5() < 11.6d ? this.batteryErrorCountE5 + 1 : 0;
                                this.batteryErrorCountE5 = i2;
                                this.isBatteryLevelKo = i2 > 30;
                            }
                            break;
                        case 434400658:
                            if (name.equals("APRC_STATO_E4")) {
                                if (this.tractionControlStatusE4 == 0 && ((int) dQData.getDoubleValue()) == 2) {
                                    this.tractionControlCounterE4++;
                                }
                                this.tractionControlStatusE4 = ((int) dQData.getDoubleValue()) != 2 ? 0 : 1;
                            }
                            break;
                        case 434400659:
                            if (name.equals("APRC_STATO_E5")) {
                                if (this.tractionControlStatusE5 == 0 && ((int) dQData.getDoubleValue()) == 2) {
                                    this.tractionControlCounterE5++;
                                }
                                this.tractionControlStatusE5 = ((int) dQData.getDoubleValue()) != 2 ? 0 : 1;
                            }
                            break;
                        case 464084622:
                            if (name.equals("MIU_IDMODELV")) {
                                this.idmodelv = dQData.getDoubleValue();
                            }
                            break;
                        case 1194664970:
                            if (name.equals("engine_speed")) {
                                this.rpm = dQData.getDoubleValue();
                            }
                            break;
                        case 1344590742:
                            if (name.equals("TOILC_CAN")) {
                                this.engineTempE4 = dQData.getDoubleValue();
                            }
                            break;
                        case 1490695735:
                            if (name.equals("URGENT_Service_E4")) {
                                this.urgentServiceE4 = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1490695736:
                            if (name.equals("URGENT_Service_E5")) {
                                this.urgentServiceE5 = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1684897356:
                            if (name.equals("DSB_FuelLevel_E4")) {
                                this.fuelLevelE4 = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1684897357:
                            if (name.equals("DSB_FuelLevel_E5")) {
                                this.fuelLevelE5 = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1924427722:
                            if (name.equals("ABSmap")) {
                                this.absMap = (int) dQData.getDoubleValue();
                            }
                            break;
                    }
                }
            }
        }
        PersistentPreferences persistentPreferences = PersistentPreferences.INSTANCE;
        String string = Integer.toString((int) this.idmodelv, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        persistentPreferences.setIdmodelv(string);
        updateValues();
        calculateValues(false);
        calculateCommand();
    }

    private final void updateValues() {
        this.odometerKm = this.odometer;
        setSpeedometerKmH(getSpeedometer());
    }

    private final void calculateValues(boolean isSimulating) {
        if (isSimulating) {
            setSpeedometerKmH(Math.abs(((double) 100) * Math.sin(getMTripTimeSec() / ((double) 40))));
            this.rpm = getSpeedometerKmH() * ((double) 60);
            this.gas = Math.max(0.0d, Math.min(((double) 200) * Math.sin(getMTripTimeSec() / ((double) 4)), 100.0d));
            this.externalTemperatureCelsius = 25.0d;
            this.consumptionLh = ((((getSpeedometerKmHFiltered() / ((double) 300)) + 0.3d) + ((getSpeedometerKmHFiltered() * getSpeedometerKmHFiltered()) / ((double) 2000))) / ((double) 3)) * SIMULATE_MULTIPLIER_CONSUMPTION;
            int i = this.count_gas + 1;
            this.count_gas = i;
            double d = this.count_rpm + ((double) 10);
            this.count_rpm = d;
            this.gear = 5.0d;
            if (i >= 101) {
                this.count_gas = 0;
            }
            if (d >= 8500.0d) {
                this.count_rpm = 0.0d;
            }
        }
        if (this.idmodelv >= 33.1d) {
            this.oilAlarm = this.oilAlarmE5;
            this.urgentService = this.urgentServiceE5;
            this.engineTemp = this.engineTempE5;
            this.batteryLevel = getBatteryLevelE5();
            this.tractionControlCounter = this.tractionControlCounterE5;
            this.tractionControlStatus = this.tractionControlStatusE5;
            this.tractionControlLevel = this.tractionControlLevelE5;
            this.fuelLevel = this.fuelLevelE5;
            this.residualRangeKm = this.residualRangeKmE5;
        } else {
            this.oilAlarm = this.oilAlarmE4;
            this.urgentService = this.urgentServiceE4;
            this.engineTemp = this.engineTempE4;
            this.batteryLevel = getBatteryLevelE4();
            this.tractionControlCounter = this.tractionControlCounterE4;
            this.tractionControlStatus = this.tractionControlStatusE4;
            this.tractionControlLevel = this.tractionControlLevelE4;
            this.fuelLevel = this.fuelLevelE4;
            this.residualRangeKm = this.residualRangeKmE4;
        }
        if (getMUpdateDeltaTimeSec() > 0.0d) {
            this.acceleration = (((getSpeedometer() - this.speedometerPrev) / getMUpdateDeltaTimeSec()) / 3.6d) / 9.81d;
        }
        if (this.acceleration > 1.1d) {
            this.acceleration = 1.1d;
        }
        if (this.acceleration < -1.1d) {
            this.acceleration = -1.1d;
        }
        this.speedometerPrev = getSpeedometer();
        double tripDistanceKm = getTripDistanceKm();
        double speedometerKmHFiltered = getSpeedometerKmHFiltered() * getMUpdateDeltaTimeSec();
        double d2 = DateTimeConstants.SECONDS_PER_HOUR;
        setTripDistanceKm(tripDistanceKm + (speedometerKmHFiltered / d2));
        this.tripDistanceTotalAppKm = getTripDistanceTotalAppStartKm() + getTripDistanceKm();
        setAvgSpeedKmH(getMTripTimeSec() >= 1.0d ? getTripDistanceKm() / (getMTripTimeSec() / d2) : 0.0d);
        if ((this.engineAlarm == 1 || this.urgentService == 1 || this.warningLamp == 1) && this.rpmFiltered2 > 1500.0d) {
            int i2 = this.engineErrorCount;
            if (i2 >= 30) {
                this.isEngineAlarm = true;
            }
            this.engineErrorCount = i2 + 1;
        } else {
            this.engineErrorCount = 0;
        }
        if (isSimulating) {
            this.torque = (((double) this.count_gas) * vectorComputation(this.count_rpm, maxTorqueArray, rpmArray)) / ((double) 100);
        } else {
            this.torque = (this.gas * vectorComputation(this.rpm, maxTorqueArray, rpmArray)) / ((double) 100);
        }
        this.power = Math.min(59.0d, ((((this.torque * this.rpm) / ((double) 60)) * 6.28d) / ((double) 1000)) * 1.04d);
        if (this.consumptionKml > 50.0d) {
            this.consumptionKml = 50.0d;
        }
        if (this.consumptionKml > 4607182418800017408) {
            this.consumptionLh = getSpeedometerKmHFiltered() / this.consumptionKml;
        }
        if (this.consumptionKml >= 49.0d && this.rpm > 2000.0d) {
            this.consumptionLh = 0.0d;
        }
        double d3 = this.rpm;
        if (d3 < 1600.0d && d3 > 600.0d) {
            this.consumptionLh = 0.3d;
        }
        double mUpdateDeltaTimeSec = this.consumedLiters + ((this.consumptionLh * getMUpdateDeltaTimeSec()) / d2);
        this.consumedLiters = mUpdateDeltaTimeSec;
        if (mUpdateDeltaTimeSec >= 3.0E-4d) {
            this.avgConsumptionKml = getTripDistanceKm() / this.consumedLiters;
        } else {
            this.avgConsumptionKml = 0.0d;
        }
        double d4 = this.avgConsumptionKml;
        this.tripEvaluation = (Math.max(0.0d, Math.min(120.0d, ((0.1d * d4) * d4) + (d4 * 2.1d))) / ((double) 120)) * ((double) 7);
        if (getSpeedometer() > 4.0d) {
            this.slip = Math.max(0.0d, (((getSpeedometer() * this.wheelRatio) - this.frontSpeed) / (getSpeedometer() * this.wheelRatio)) * ((double) 100));
        } else {
            this.slip = 0.0d;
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
        setSpeedometerKmHFiltered((getSpeedometerKmHFiltered() * 0.65d) + (getSpeedometerKmH() * K_SPEED));
        double d2 = this.rpmFiltered * 0.9d;
        double d3 = this.rpm;
        double d4 = d2 + (d3 * 0.1d);
        this.rpmFiltered = d4;
        this.rpmFiltered2 = (0.9666666666666667d * d4) + (d3 * 0.03333333333333333d);
        this.consumptionKmlFiltered = (this.consumptionKmlFiltered * 0.97d) + (this.consumptionKml * K_FUEL);
        double d5 = (this.torqueFiltered * 0.7d) + (this.torque * 0.3d);
        this.torqueFiltered = d5;
        this.accelerationFiltered = (this.accelerationFiltered * 0.95d) + (this.acceleration * K_ACC);
        this.slipFiltered = (this.slipFiltered * 0.9d) + (this.slip * 0.1d);
        this.powerFiltered = (((d5 * d4) / ((double) 60)) * 6.28d) / ((double) 1000);
    }

    public final void calculateCommand() {
        if (this.idmodelv < 33.1d) {
            this.modeUp = this.modeUpE4;
        } else if (this.modeUpE5 >= 0.99d) {
            this.modeUp = 1.0d;
        } else {
            this.modeUp = 0.0d;
        }
        String str = TAG;
        Log.d(str, "MODE UP = " + this.modeUp + ", changed_long = " + this.changed_long);
        if (this.modeUp == 1.0d) {
            double d = this.changed_long + 1.0d;
            this.changed_long = d;
            if (d == 13.0d) {
                Log.d(str, "UP command LONG");
                this.commandListener.onCommandReceived(OnCommandListener.Command.LONG_UP);
                return;
            }
            return;
        }
        this.changed_long = 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b A[PHI: r1
      0x000b: PHI (r1v4 int) = (r1v0 int), (r1v1 int) binds: [B:3:0x0009, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    private final double vectorComputation(double currentValue, int[] currentVector, int[] breakpoints) {
        double d;
        int i;
        int i2;
        double dIntValue;
        int length = breakpoints.length - 1;
        int i3 = breakpoints[length];
        if (currentValue >= i3) {
            d = i3;
        } else {
            i3 = breakpoints[0];
            if (currentValue <= i3) {
                d = i3;
            } else {
                d = currentValue;
            }
        }
        if (length >= 0) {
            double dAbs = 9999.0d;
            int i4 = 0;
            i = 0;
            while (true) {
                if (Math.abs(((double) breakpoints[i4]) - currentValue) <= dAbs) {
                    dAbs = Math.abs(((double) breakpoints[i4]) - currentValue);
                    i = i4;
                }
                if (i4 == length) {
                    break;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        int i5 = breakpoints[i];
        if (((double) i5) - d > 0.0d) {
            int i6 = i;
            i--;
            i2 = i6;
        } else {
            i2 = ((double) i5) - d < 0.0d ? i + 1 : i;
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 <= length) {
            length = i2;
        }
        Integer[] numArr = {Integer.valueOf(currentVector[i]), Integer.valueOf(currentVector[length])};
        double dIntValue2 = ((double) Math.abs(breakpoints[length] - breakpoints[i])) <= 0.1d ? 0.0d : ((double) (numArr[1].intValue() - numArr[0].intValue())) / ((double) (breakpoints[length] - breakpoints[i]));
        double d2 = d - ((double) breakpoints[i]);
        double d3 = ((double) breakpoints[length]) - d;
        if (d2 >= d3) {
            dIntValue = ((double) numArr[1].intValue()) - (dIntValue2 * d3);
        } else {
            dIntValue = ((double) numArr[0].intValue()) + (dIntValue2 * d2);
        }
        if (dIntValue < 0.0d) {
            return 0.0d;
        }
        return dIntValue;
    }
}
