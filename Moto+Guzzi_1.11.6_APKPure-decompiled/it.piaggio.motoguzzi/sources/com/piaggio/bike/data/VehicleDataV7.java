package com.piaggio.bike.data;

import android.util.Log;
import com.dquid.sdk.core.DQData;
import com.dquid.sdk.core.DQProperty;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.data.vehicle.BaseVehicleData;
import com.piaggio.bike.data.vehicle.VehicleModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.ws.rs.BindingPriority;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTimeConstants;

/* JADX INFO: compiled from: VehicleDataV7.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\bQ\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u0000 \u0084\u00012\u00020\u0001:\u0004\u0083\u0001\u0084\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010k\u001a\u00020l2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020p0nH\u0010¢\u0006\u0002\bqJ\"\u0010r\u001a\u00020l2\u0018\u0010m\u001a\u0014\u0012\u0004\u0012\u00020s\u0012\n\u0012\b\u0012\u0004\u0012\u00020u0t0nH\u0016J\b\u0010v\u001a\u00020lH\u0002J\u0010\u0010y\u001a\u00020l2\u0006\u0010z\u001a\u00020\u000bH\u0002J\b\u0010{\u001a\u00020lH\u0014J\u0006\u0010}\u001a\u00020lJ$\u0010~\u001a\u00020\u00172\u0006\u0010\u007f\u001a\u00020\u00172\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0005R \u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b8F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR\u000e\u0010!\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u000e\u0010%\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010&\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u000e\u0010(\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\tR\u000e\u0010+\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010.\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0019R\u001e\u00100\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0019R\u000e\u00102\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00103\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\rR\u000e\u00104\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R \u00106\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00178F@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0019R\u001a\u00108\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\t\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\t\"\u0004\b>\u0010;R\u001a\u0010?\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\t\"\u0004\bA\u0010;R\u001e\u0010B\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\rR\u001e\u0010C\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0019R\u000e\u0010E\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010F\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0019R\u000e\u0010H\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010J\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0019R\u000e\u0010L\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010M\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0019R\u000e\u0010O\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010P\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0019R\u001e\u0010R\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\tR\u001e\u0010T\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\tR\u001e\u0010V\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\tR\u001e\u0010X\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\tR\u000e\u0010Z\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010[\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u0019R\u000e\u0010]\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010_\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b`\u0010\u0019R\u001e\u0010a\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bb\u0010\tR\u001e\u0010c\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bd\u0010\u0019R\u001a\u0010e\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0019\"\u0004\bg\u0010\u001bR\u0010\u0010h\u001a\u0004\u0018\u00010iX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0085\u0001"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataV7;", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "mCommandListener", "Lcom/piaggio/bike/data/VehicleDataV7$OnCommandListener;", "<init>", "(Lcom/piaggio/bike/data/VehicleDataV7$OnCommandListener;)V", "navigatorInfoPopupBackgroundCode", "", "getNavigatorInfoPopupBackgroundCode", "()I", "hasUI", "", "getHasUI", "()Z", "commandListener", "getCommandListener", "()Lcom/piaggio/bike/data/VehicleDataV7$OnCommandListener;", "setCommandListener", "value", "isBatteryLevelKo", "batteryErrorCount", "engineErrorCount", "odometer", "", "getOdometer", "()D", "setOdometer", "(D)V", "odometerKm", "getOdometerKm", "tripDistanceTotalAppKm", "getTripDistanceTotalAppKm$app_motoguzziRelease", "setTripDistanceTotalAppKm$app_motoguzziRelease", "gas", "gasE5", "gasFiltered", "getGasFiltered", "rpm", "rpmFiltered", "getRpmFiltered", "rpmFiltered2", "fuelLevel", "getFuelLevel", "consumptionLh", "consumptionKml", "consumptionKmlE5", "consumptionKmlFiltered", "getConsumptionKmlFiltered", "avgConsumptionKml", "getAvgConsumptionKml", "consumedLiters", "isEngineAlarm", "externalTemperature", "externalTemperatureCelsius", "batteryLevel", "getBatteryLevel", "engineAlarm", "getEngineAlarm", "setEngineAlarm", "(I)V", "urgentService", "getUrgentService", "setUrgentService", "warningLamp", "getWarningLamp", "setWarningLamp", "isServiceNeeded", "residualRangeKm", "getResidualRangeKm", "acceleration", "accelerationFiltered", "getAccelerationFiltered", "speedometerPrev", "slip", "slipFiltered", "getSlipFiltered", "torque", "torqueFiltered", "getTorqueFiltered", "power", "powerFiltered", "getPowerFiltered", "tractionControlLevel", "getTractionControlLevel", "tractionControlStatus", "getTractionControlStatus", "tractionControlCounter", "getTractionControlCounter", "absMap", "getAbsMap", "modeUp", "tripEvaluation", "getTripEvaluation", "wheelRatio", "frontSpeed", "gear", "getGear", "oilAlarm", "getOilAlarm", "engineTemp", "getEngineTemp", "max_torque", "getMax_torque", "setMax_torque", "associatedVehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "idmodelv", "setData", "", "properties", "", "", "", "setData$app_motoguzziRelease", "updateData", "Lcom/dquid/sdk/core/DQProperty;", "", "Lcom/dquid/sdk/core/DQData;", "updateValues", "count_gas", "count_rpm", "calculateValues", "isSimulating", "onLowLatencyDataRefresh", "changed_long", "calculateCommand", "vectorComputation", "currentValue", "currentVector", "", "breakpoints", "OnCommandListener", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleDataV7 extends BaseVehicleData {
    private static final int ERROR_MAX_CONSECUTIVE_COUNT = 30;
    private static final double IDMODELV_E5_THRESHOLD = 16.0d;
    private static final double K_ACC = 0.15d;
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
    private VehicleModel associatedVehicleModel;
    private double avgConsumptionKml;
    private int batteryErrorCount;
    private double batteryLevel;
    private double changed_long;
    private OnCommandListener commandListener;
    private double consumedLiters;
    private double consumptionKml;
    private double consumptionKmlE5;
    private double consumptionKmlFiltered;
    private double consumptionLh;
    private int count_gas;
    private double count_rpm;
    private int engineAlarm;
    private int engineErrorCount;
    private double engineTemp;
    private double externalTemperature;
    private double externalTemperatureCelsius;
    private double frontSpeed;
    private int fuelLevel;
    private double gas;
    private double gasE5;
    private double gasFiltered;
    private double gear;
    private final boolean hasUI;
    private double idmodelv;
    private boolean isBatteryLevelKo;
    private boolean isEngineAlarm;
    private boolean isServiceNeeded;
    private double max_torque;
    private double modeUp;
    private final int navigatorInfoPopupBackgroundCode;
    private double odometer;
    private double odometerKm;
    private int oilAlarm;
    private double power;
    private double powerFiltered;
    private double residualRangeKm;
    private double rpm;
    private double rpmFiltered;
    private double rpmFiltered2;
    private double slip;
    private double slipFiltered;
    private double speedometerPrev;
    private double torque;
    private double torqueFiltered;
    private int tractionControlCounter;
    private int tractionControlLevel;
    private int tractionControlStatus;
    private double tripDistanceTotalAppKm;
    private double tripEvaluation;
    private int urgentService;
    private int warningLamp;
    private double wheelRatio;
    private static final String TAG = VehicleDataV7.class.getName();
    private static final int[] maxTorqueArray = {0, 45, 64, 66, 65, 65, 66, 70, 72, 74, 75, 75, 74, 74, 73, 71, 70, 69, 65, 62, 61, 55, 40};
    private static final int[] maxTorqueArrayV7E4 = {34, 43, 52, 56, 60, 61, 49};
    private static final int[] maxTorqueArrayV9E4 = {34, 51, 60, 61, 63, 63, 51};
    private static final int[] rpmArrayE4 = {1000, 2000, 3000, 4000, BindingPriority.HEADER_DECORATOR, BindingPriority.ENTITY_CODER, 7300};
    private static final int[] rpmArray = {800, 2000, 2808, 3140, 3402, 3650, 3916, 4182, 4429, 4686, 4942, 5214, 5453, 5710, 5967, 6222, 6474, 6750, 7019, 7142, 7398, 7655, 8500};

    /* JADX INFO: compiled from: VehicleDataV7.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataV7$OnCommandListener;", "", "onCommandReceived", "", BLE.MusicManagement.NAME, "Lcom/piaggio/bike/data/VehicleDataV7$OnCommandListener$Command;", "Command", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnCommandListener {

        /* JADX INFO: compiled from: VehicleDataV7.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/data/VehicleDataV7$OnCommandListener$Command;", "", "<init>", "(Ljava/lang/String;I)V", "UP", "LONG_UP", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    public VehicleDataV7(OnCommandListener mCommandListener) {
        Intrinsics.checkNotNullParameter(mCommandListener, "mCommandListener");
        this.navigatorInfoPopupBackgroundCode = 2;
        this.commandListener = mCommandListener;
        this.fuelLevel = -1;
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

    public final double getMax_torque() {
        return this.max_torque;
    }

    public final void setMax_torque(double d) {
        this.max_torque = d;
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    public void setData$app_motoguzziRelease(Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        super.setData$app_motoguzziRelease(properties);
    }

    /* JADX WARN: Code duplicated, block: B:160:0x02a9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.piaggio.bike.data.vehicle.BaseVehicleData
    public void updateData(Map<DQProperty, ? extends List<? extends DQData>> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        super.updateData(properties);
        Iterator<DQProperty> it2 = properties.keySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                VehicleModel vehicleModel = this.associatedVehicleModel;
                if (Intrinsics.areEqual(vehicleModel != null ? vehicleModel.getModelId() : null, VehicleModel.ID_V7_STONE)) {
                    setSpeedometer(this.frontSpeed);
                } else {
                    VehicleModel vehicleModel2 = this.associatedVehicleModel;
                    if (Intrinsics.areEqual(vehicleModel2 != null ? vehicleModel2.getModelId() : null, VehicleModel.ID_V7_SPECIAL)) {
                        setSpeedometer(this.frontSpeed);
                    } else {
                        VehicleModel vehicleModel3 = this.associatedVehicleModel;
                        if (Intrinsics.areEqual(vehicleModel3 != null ? vehicleModel3.getModelId() : null, VehicleModel.ID_V9_EURO5)) {
                            setSpeedometer(this.frontSpeed);
                        }
                    }
                }
                if (this.idmodelv > IDMODELV_E5_THRESHOLD) {
                    this.gas = this.gasE5;
                }
                updateValues();
                calculateValues(false);
                calculateCommand();
                return;
            }
            DQProperty next = it2.next();
            List<? extends DQData> list = properties.get(next);
            Intrinsics.checkNotNull(list);
            for (DQData dQData : list) {
                String name = next.getName();
                if (name != null) {
                    switch (name.hashCode()) {
                        case -2142871152:
                            if (name.equals("WHEELRATIO")) {
                                this.wheelRatio = dQData.getDoubleValue() + 0.8d;
                            }
                            break;
                        case -2084785246:
                            if (name.equals("DSB_FuelLevel")) {
                                this.fuelLevel = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -2079370917:
                            if (name.equals("DSB_FuelRange")) {
                                this.residualRangeKm = dQData.getDoubleValue();
                            }
                            break;
                        case -1852980005:
                            if (name.equals("Warning_Lamp")) {
                                this.warningLamp = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -1455866191:
                            if (name.equals("front_speed")) {
                                this.frontSpeed = dQData.getDoubleValue() <= 500.0d ? dQData.getDoubleValue() : 0.0d;
                            }
                            break;
                        case -844114981:
                            if (name.equals("DSB_Odometer")) {
                                this.odometer = dQData.getDoubleValue();
                            }
                            break;
                        case -827895573:
                            if (name.equals("DSB_OilAlarm")) {
                                this.oilAlarm = (int) dQData.getDoubleValue();
                            }
                            break;
                        case -777114556:
                            if (name.equals("TRACLEVEL")) {
                                this.tractionControlLevel = (int) dQData.getDoubleValue();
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
                        case -558676781:
                            if (name.equals("consumometro")) {
                                if (this.idmodelv > IDMODELV_E5_THRESHOLD) {
                                    this.consumptionKmlE5 = dQData.getDoubleValue();
                                } else {
                                    this.consumptionLh = dQData.getDoubleValue();
                                }
                            }
                            break;
                        case -511955200:
                            if (name.equals("external_temperature")) {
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
                        case 346152230:
                            if (name.equals("velveic")) {
                                Double dValueOf = Double.valueOf(dQData.getDoubleValue());
                                if (dValueOf.doubleValue() > 500.0d) {
                                    dValueOf = null;
                                }
                                setSpeedometer(dValueOf != null ? dValueOf.doubleValue() : 0.0d);
                            }
                            break;
                        case 464084622:
                            if (name.equals("MIU_IDMODELV")) {
                                this.idmodelv = dQData.getDoubleValue();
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
                        case 1194664970:
                            if (name.equals("engine_speed")) {
                                this.rpm = dQData.getDoubleValue();
                            }
                            break;
                        case 1344590742:
                            if (name.equals("TOILC_CAN")) {
                                this.engineTemp = dQData.getDoubleValue();
                            }
                            break;
                        case 1924427722:
                            if (name.equals("ABSmap")) {
                                this.absMap = (int) dQData.getDoubleValue();
                            }
                            break;
                        case 1944958647:
                            if (name.equals("MODE_UP")) {
                                this.modeUp = dQData.getDoubleValue();
                            }
                            break;
                        case 2095264726:
                            if (name.equals("GAS_E5")) {
                                this.gasE5 = dQData.getDoubleValue();
                            }
                            break;
                    }
                }
            }
        }
    }

    private final void updateValues() {
        this.odometerKm = this.odometer;
        setSpeedometerKmH(getSpeedometer());
    }

    private final void calculateValues(boolean isSimulating) {
        double d;
        if (isSimulating) {
            d = 0.3d;
            setSpeedometerKmH(Math.abs(((double) 100) * Math.sin(getMTripTimeSec() / ((double) 40))));
            this.rpm = getSpeedometerKmH() * ((double) 60);
            this.gas = Math.max(0.0d, Math.min(((double) 200) * Math.sin(getMTripTimeSec() / ((double) 4)), 100.0d));
            this.externalTemperatureCelsius = 25.0d;
            this.consumptionLh = ((((getSpeedometerKmHFiltered() / ((double) 300)) + 0.3d) + ((getSpeedometerKmHFiltered() * getSpeedometerKmHFiltered()) / ((double) 2000))) / ((double) 3)) * SIMULATE_MULTIPLIER_CONSUMPTION;
            int i = this.count_gas + 1;
            this.count_gas = i;
            double d2 = this.count_rpm + ((double) 10);
            this.count_rpm = d2;
            this.gear = 5.0d;
            if (i >= 101) {
                this.count_gas = 0;
            }
            if (d2 >= 8500.0d) {
                this.count_rpm = 0.0d;
            }
        } else {
            d = 0.3d;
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
        double d3 = DateTimeConstants.SECONDS_PER_HOUR;
        setTripDistanceKm(tripDistanceKm + (speedometerKmHFiltered / d3));
        this.tripDistanceTotalAppKm = getTripDistanceTotalAppStartKm() + getTripDistanceKm();
        setAvgSpeedKmH(getMTripTimeSec() >= 1.0d ? getTripDistanceKm() / (getMTripTimeSec() / d3) : 0.0d);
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
            double dVectorComputation = vectorComputation(this.count_rpm, maxTorqueArray, rpmArray);
            this.max_torque = dVectorComputation;
            this.torque = (((double) this.count_gas) * dVectorComputation) / ((double) 100);
        } else {
            VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
            this.associatedVehicleModel = associatedVehicleModel;
            if (Intrinsics.areEqual(associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null, VehicleModel.ID_V7_EURO4)) {
                this.max_torque = vectorComputation(this.rpm, maxTorqueArrayV7E4, rpmArrayE4);
            } else {
                VehicleModel vehicleModel = this.associatedVehicleModel;
                if (Intrinsics.areEqual(vehicleModel != null ? vehicleModel.getModelId() : null, VehicleModel.ID_V9_EURO4)) {
                    this.max_torque = vectorComputation(this.rpm, maxTorqueArrayV9E4, rpmArrayE4);
                } else {
                    this.max_torque = vectorComputation(this.rpm, maxTorqueArray, rpmArray);
                }
            }
            this.torque = (this.gas * this.max_torque) / ((double) 100);
        }
        this.power = Math.min(59.0d, ((((this.torque * this.rpm) / ((double) 60)) * 6.28d) / ((double) 1000)) * 1.04d);
        if (this.idmodelv > IDMODELV_E5_THRESHOLD) {
            double d4 = this.consumptionKmlE5;
            this.consumptionKml = d4;
            if (d4 > 50.0d) {
                this.consumptionKml = 50.0d;
            }
            if (this.consumptionKml > 1.0d) {
                this.consumptionLh = getSpeedometerKmHFiltered() / this.consumptionKml;
            }
            if (this.consumptionKml >= 49.0d && this.rpm > 2000.0d) {
                this.consumptionLh = 0.0d;
            }
            double d5 = this.rpm;
            if (d5 < 1600.0d && d5 > 600.0d) {
                this.consumptionLh = d;
            }
        } else {
            if (this.rpmFiltered <= 4636737291354636288) {
                this.consumptionLh = 0.0d;
            }
            double speedometerKmHFiltered2 = getSpeedometerKmHFiltered() / Math.max(0.1d, this.consumptionLh);
            this.consumptionKml = speedometerKmHFiltered2;
            if (speedometerKmHFiltered2 > 60.0d) {
                this.consumptionKml = 60.0d;
            }
        }
        double mUpdateDeltaTimeSec = this.consumedLiters + ((this.consumptionLh * getMUpdateDeltaTimeSec()) / d3);
        this.consumedLiters = mUpdateDeltaTimeSec;
        if (mUpdateDeltaTimeSec >= 3.0E-4d) {
            this.avgConsumptionKml = getTripDistanceKm() / this.consumedLiters;
        } else {
            this.avgConsumptionKml = 0.0d;
        }
        double d6 = this.avgConsumptionKml;
        this.tripEvaluation = (Math.max(0.0d, Math.min(120.0d, ((0.07d * d6) * d6) + (d6 * 1.2d))) / ((double) 120)) * ((double) 7);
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
        this.accelerationFiltered = (this.accelerationFiltered * 0.85d) + (this.acceleration * K_ACC);
        this.slipFiltered = (this.slipFiltered * 0.9d) + (this.slip * 0.1d);
        this.powerFiltered = (((d5 * d4) / ((double) 60)) * 6.28d) / ((double) 1000);
    }

    public final void calculateCommand() {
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
