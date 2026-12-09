package com.piaggio.bike.data.vehicle;

import android.media.AudioManager;
import android.util.Log;
import com.dquid.dquidpmp2.core.PMP2;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.data.VehicleDataMotoguzzi;
import com.piaggio.bike.data.VehicleDataRs660;
import com.piaggio.bike.data.VehicleDataV100Stelvio;
import com.piaggio.bike.data.VehicleDataV7;
import com.piaggio.bike.data.VehicleDataV85Euro5Plus;
import com.piaggio.bike.data.events.AppNotificationEvent;
import com.piaggio.bike.data.notification.AppAlertManager;
import com.piaggio.bike.data.vehicle.trip.TripLiveSampling;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.database.entities.Vehicle;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: compiled from: VehicleDataManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010&\u001a\u00020'H\u0016J\"\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0014J'\u00100\u001a\u00020'2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0010¢\u0006\u0002\b1J\u0015\u00102\u001a\u00020'2\u0006\u0010*\u001a\u00020+H\u0010¢\u0006\u0002\b3J\u0010\u00104\u001a\u00020'2\u0006\u00105\u001a\u000206H\u0016J\u0010\u00104\u001a\u00020'2\u0006\u00105\u001a\u000207H\u0016J\u0010\u00104\u001a\u00020'2\u0006\u00105\u001a\u000208H\u0016J\u0010\u00104\u001a\u00020'2\u0006\u00105\u001a\u000209H\u0016J\u0010\u00104\u001a\u00020'2\u0006\u00105\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020'H\u0002J\u0010\u0010<\u001a\u00020=2\u0006\u0010*\u001a\u00020+H\u0014J*\u0010>\u001a\u00020'2\b\u0010?\u001a\u0004\u0018\u00010=2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020@2\u0006\u0010A\u001a\u00020)H\u0014J\u0018\u0010B\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020CH\u0002J\u0018\u0010B\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020DH\u0002J\u0018\u0010B\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020EH\u0002J\u0018\u0010B\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020FH\u0002J\u0018\u0010B\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020GH\u0002J:\u0010>\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020C2\b\u0010?\u001a\u0004\u0018\u00010=2\u0006\u0010H\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020\fH\u0002J:\u0010>\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020D2\b\u0010?\u001a\u0004\u0018\u00010=2\u0006\u0010H\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020\fH\u0002J:\u0010>\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020E2\b\u0010?\u001a\u0004\u0018\u00010=2\u0006\u0010H\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020\fH\u0002J:\u0010>\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020F2\b\u0010?\u001a\u0004\u0018\u00010=2\u0006\u0010H\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020\fH\u0002J:\u0010>\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010A\u001a\u00020G2\b\u0010?\u001a\u0004\u0018\u00010=2\u0006\u0010H\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020\fH\u0002J$\u0010K\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\b\u0010?\u001a\u0004\u0018\u00010=2\b\u0010A\u001a\u0004\u0018\u00010)H\u0014J\u0018\u0010L\u001a\u00020'2\u0006\u0010*\u001a\u00020+2\u0006\u0010M\u001a\u00020\fH\u0002J\u0018\u0010N\u001a\u0012\u0012\u0004\u0012\u00020\n0Oj\b\u0012\u0004\u0012\u00020\n`PH\u0014J\u0018\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020\n0Oj\b\u0012\u0004\u0012\u00020\n`PH\u0014J\u0016\u0010R\u001a\u00020S2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0UH\u0014R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u001cX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/piaggio/bike/data/vehicle/VehicleDataManager;", "Lcom/piaggio/bike/data/vehicle/BaseVehicleDataManager;", "Lcom/piaggio/bike/data/VehicleDataMotoguzzi$OnCommandListener;", "Lcom/piaggio/bike/data/VehicleDataV7$OnCommandListener;", "Lcom/piaggio/bike/data/VehicleDataRs660$OnCommandListener;", "Lcom/piaggio/bike/data/VehicleDataV100Stelvio$OnCommandListener;", "Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus$OnCommandListener;", "<init>", "()V", "TAG", "", "lastFuelLevel", "", "getLastFuelLevel", "()Ljava/lang/Integer;", "setLastFuelLevel", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "lowFuelShown", "", "getLowFuelShown", "()Z", "setLowFuelShown", "(Z)V", "refillChecked", "getRefillChecked", "setRefillChecked", "MIN_DISTANCE_FOR_VALID_TRIP", "", "getMIN_DISTANCE_FOR_VALID_TRIP", "()D", "SKIP_READ_NUMBER", "valueFormatter", "Ljava/text/DecimalFormat;", "getValueFormatter", "()Ljava/text/DecimalFormat;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "cancelScope", "", "createVehicleData", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "pmp2", "Lcom/dquid/dquidpmp2/core/PMP2;", "onConnected", "onConnected$app_motoguzziRelease", "onDisconnected", "onDisconnected$app_motoguzziRelease", "onCommandReceived", BLE.MusicManagement.NAME, "Lcom/piaggio/bike/data/VehicleDataMotoguzzi$OnCommandListener$Command;", "Lcom/piaggio/bike/data/VehicleDataRs660$OnCommandListener$Command;", "Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus$OnCommandListener$Command;", "Lcom/piaggio/bike/data/VehicleDataV7$OnCommandListener$Command;", "Lcom/piaggio/bike/data/VehicleDataV100Stelvio$OnCommandListener$Command;", "onCommandLongUp", "startTrip", "Lcom/piaggio/bike/database/entities/Activity;", "updateTrip", "activity", "Lcom/piaggio/bike/data/vehicle/IVehicleModel;", "vehicleData", "updateVehicle", "Lcom/piaggio/bike/data/VehicleDataMotoguzzi;", "Lcom/piaggio/bike/data/VehicleDataV7;", "Lcom/piaggio/bike/data/VehicleDataRs660;", "Lcom/piaggio/bike/data/VehicleDataV100Stelvio;", "Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus;", "distance", "tripEvaluation", "tractionControlCounter", "finishTrip", "updateFuelLevelActivity", "fuelLevel", "collectData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getCollectingDataHeader", "readData", "Lcom/piaggio/bike/data/vehicle/trip/TripLiveSampling;", "data", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleDataManager extends BaseVehicleDataManager implements VehicleDataMotoguzzi.OnCommandListener, VehicleDataV7.OnCommandListener, VehicleDataRs660.OnCommandListener, VehicleDataV100Stelvio.OnCommandListener, VehicleDataV85Euro5Plus.OnCommandListener {
    private boolean lowFuelShown;
    private boolean refillChecked;
    private CoroutineScope scope;
    private final DecimalFormat valueFormatter;
    private final String TAG = Reflection.getOrCreateKotlinClass(VehicleDataManager.class).getSimpleName();
    private Integer lastFuelLevel = 0;
    private final double MIN_DISTANCE_FOR_VALID_TRIP = 0.02d;
    private final int SKIP_READ_NUMBER = 40;

    public VehicleDataManager() {
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        Unit unit = Unit.INSTANCE;
        this.valueFormatter = new DecimalFormat("#.###", decimalFormatSymbols);
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    }

    public final Integer getLastFuelLevel() {
        return this.lastFuelLevel;
    }

    public final void setLastFuelLevel(Integer num) {
        this.lastFuelLevel = num;
    }

    public final boolean getLowFuelShown() {
        return this.lowFuelShown;
    }

    public final void setLowFuelShown(boolean z) {
        this.lowFuelShown = z;
    }

    public final boolean getRefillChecked() {
        return this.refillChecked;
    }

    public final void setRefillChecked(boolean z) {
        this.refillChecked = z;
    }

    public final double getMIN_DISTANCE_FOR_VALID_TRIP() {
        return this.MIN_DISTANCE_FOR_VALID_TRIP;
    }

    public final DecimalFormat getValueFormatter() {
        return this.valueFormatter;
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    public void cancelScope() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x008b, code lost:
    
        if (r7.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO5) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0095, code lost:
    
        if (r7.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO4) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b3, code lost:
    
        if (r7.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bd, code lost:
    
        if (r7.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_EURO4) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ee, code lost:
    
        if (r7.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_SPECIAL) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f8, code lost:
    
        if (r7.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE_E5) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00fa, code lost:
    
        r7 = new com.piaggio.bike.data.VehicleDataV7(r5);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected BaseVehicleData createVehicleData(Vehicle vehicle, VehicleModel vehicleModel, PMP2 pmp2) {
        VehicleDataV85Euro5Plus vehicleDataV85Euro5Plus;
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        double updatedValue = 0.0d;
        for (Activity activity : AppDatabase.INSTANCE.getINSTANCE().activity().getAllByVehicleNotLive(vehicle.getSerial())) {
            if (activity.getType() == Activity.Type.TRIP) {
                updatedValue += activity.getUpdatedValue();
            }
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to(BaseVehicleData.DATAKEY_IS_METRIC, Boolean.valueOf(!vehicle.getIsImperialDistance())), TuplesKt.to(BaseVehicleData.DATAKEY_IS_CELSIUS, Boolean.valueOf(!vehicle.getIsImperialTemperature())), TuplesKt.to(BaseVehicleData.DATAKEY_TOTAL_APP_DISTANCE_KM, Double.valueOf(updatedValue)));
        String modelId = vehicleModel.getModelId();
        switch (modelId.hashCode()) {
            case -2009301808:
                if (modelId.equals(VehicleModel.ID_MG_V85_2023)) {
                    vehicleDataV85Euro5Plus = new VehicleDataV85Euro5Plus(this);
                    vehicleDataV85Euro5Plus.setData$app_motoguzziRelease(mapHashMapOf);
                    this.lastFuelLevel = vehicle.getFuelLevel();
                    return vehicleDataV85Euro5Plus;
                }
                throw new IllegalStateException("Unhandled vehicle id");
            case -2001189240:
                break;
            case -1989745413:
                break;
            case -1076321842:
                if (modelId.equals(VehicleModel.ID_MG_V85)) {
                    vehicleDataV85Euro5Plus = new VehicleDataMotoguzzi(this);
                    vehicleDataV85Euro5Plus.setData$app_motoguzziRelease(mapHashMapOf);
                    this.lastFuelLevel = vehicle.getFuelLevel();
                    return vehicleDataV85Euro5Plus;
                }
                throw new IllegalStateException("Unhandled vehicle id");
            case -1041036848:
                if (modelId.equals(VehicleModel.ID_MG_V100_STELVIO)) {
                    vehicleDataV85Euro5Plus = new VehicleDataV100Stelvio(this);
                    vehicleDataV85Euro5Plus.setData$app_motoguzziRelease(mapHashMapOf);
                    this.lastFuelLevel = vehicle.getFuelLevel();
                    return vehicleDataV85Euro5Plus;
                }
                throw new IllegalStateException("Unhandled vehicle id");
            case -417072215:
                break;
            case -404175577:
                break;
            case 3563963:
                if (modelId.equals(VehicleModel.ID_MG_V100)) {
                    vehicleDataV85Euro5Plus = new VehicleDataRs660(this);
                    vehicleDataV85Euro5Plus.setData$app_motoguzziRelease(mapHashMapOf);
                    this.lastFuelLevel = vehicle.getFuelLevel();
                    return vehicleDataV85Euro5Plus;
                }
                throw new IllegalStateException("Unhandled vehicle id");
            case 1357935147:
                break;
            case 1357935148:
                break;
            default:
                throw new IllegalStateException("Unhandled vehicle id");
        }
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    public void onConnected$app_motoguzziRelease(PMP2 pmp2, Vehicle vehicle, VehicleModel vehicleModel) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        super.onConnected$app_motoguzziRelease(pmp2, vehicle, vehicleModel);
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    public void onDisconnected$app_motoguzziRelease(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        super.onDisconnected$app_motoguzziRelease(vehicle);
    }

    @Override // com.piaggio.bike.data.VehicleDataMotoguzzi.OnCommandListener
    public void onCommandReceived(VehicleDataMotoguzzi.OnCommandListener.Command command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (command == VehicleDataMotoguzzi.OnCommandListener.Command.LONG_UP) {
            onCommandLongUp();
        }
    }

    @Override // com.piaggio.bike.data.VehicleDataRs660.OnCommandListener
    public void onCommandReceived(VehicleDataRs660.OnCommandListener.Command command) {
        Intrinsics.checkNotNullParameter(command, "command");
        Log.d(this.TAG, "Command Received: " + command);
    }

    @Override // com.piaggio.bike.data.VehicleDataV85Euro5Plus.OnCommandListener
    public void onCommandReceived(VehicleDataV85Euro5Plus.OnCommandListener.Command command) {
        Intrinsics.checkNotNullParameter(command, "command");
        Log.d(this.TAG, "Command Received: " + command);
    }

    @Override // com.piaggio.bike.data.VehicleDataV7.OnCommandListener
    public void onCommandReceived(VehicleDataV7.OnCommandListener.Command command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (command == VehicleDataV7.OnCommandListener.Command.LONG_UP) {
            onCommandLongUp();
        }
    }

    @Override // com.piaggio.bike.data.VehicleDataV100Stelvio.OnCommandListener
    public void onCommandReceived(VehicleDataV100Stelvio.OnCommandListener.Command command) {
        Intrinsics.checkNotNullParameter(command, "command");
        Log.d(this.TAG, "Command Received: " + command);
    }

    private final void onCommandLongUp() {
        BaseVehicleData vehicleData;
        Object systemService = PiaggioApplication.INSTANCE.getInstance().getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        if (audioManager.isMusicActive() || audioManager.getMode() == 2 || (vehicleData = getVehicleData()) == null) {
            return;
        }
        vehicleData.startStopNavigation();
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    protected Activity startTrip(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Log.d(this.TAG, "startTrip");
        return new Activity(System.currentTimeMillis() + "_" + Activity.Type.TRIP.getCode(), vehicle.getSerial(), vehicle.getUserId(), Activity.Type.TRIP);
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    protected void updateTrip(Activity activity, Vehicle vehicle, IVehicleModel vehicleModel, BaseVehicleData vehicleData) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        if (!CoroutineScopeKt.isActive(this.scope)) {
            this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(vehicleData, this, vehicle, activity, vehicleModel, null), 3, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.VehicleDataManager$updateTrip$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleDataManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.VehicleDataManager$updateTrip$1", f = "VehicleDataManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Vehicle $vehicle;
        final /* synthetic */ BaseVehicleData $vehicleData;
        final /* synthetic */ IVehicleModel $vehicleModel;
        int label;
        final /* synthetic */ VehicleDataManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseVehicleData baseVehicleData, VehicleDataManager vehicleDataManager, Vehicle vehicle, Activity activity, IVehicleModel iVehicleModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$vehicleData = baseVehicleData;
            this.this$0 = vehicleDataManager;
            this.$vehicle = vehicle;
            this.$activity = activity;
            this.$vehicleModel = iVehicleModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$vehicleData, this.this$0, this.$vehicle, this.$activity, this.$vehicleModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseVehicleData baseVehicleData = this.$vehicleData;
            if (baseVehicleData instanceof VehicleDataMotoguzzi) {
                this.this$0.updateVehicle(this.$vehicle, (VehicleDataMotoguzzi) baseVehicleData);
                VehicleDataManager vehicleDataManager = this.this$0;
                Vehicle vehicle = this.$vehicle;
                BaseVehicleData baseVehicleData2 = this.$vehicleData;
                vehicleDataManager.updateTrip(vehicle, (VehicleDataMotoguzzi) baseVehicleData2, this.$activity, baseVehicleData2.getTripDistanceKm(), ((VehicleDataMotoguzzi) this.$vehicleData).getTripEvaluation(), ((VehicleDataMotoguzzi) this.$vehicleData).getTractionControlCounter());
                this.this$0.updateAlerts(this.$vehicle, false, false);
                this.this$0.updateAlerts(this.$vehicle, ((VehicleDataMotoguzzi) this.$vehicleData).getIsEngineAlarm(), ((VehicleDataMotoguzzi) this.$vehicleData).isBatteryLevelKo());
                this.this$0.checkServiceAlert(this.$vehicle, this.$vehicleModel);
            } else if (baseVehicleData instanceof VehicleDataV7) {
                this.this$0.updateVehicle(this.$vehicle, (VehicleDataV7) baseVehicleData);
                VehicleDataManager vehicleDataManager2 = this.this$0;
                Vehicle vehicle2 = this.$vehicle;
                BaseVehicleData baseVehicleData3 = this.$vehicleData;
                vehicleDataManager2.updateTrip(vehicle2, (VehicleDataV7) baseVehicleData3, this.$activity, baseVehicleData3.getTripDistanceKm(), ((VehicleDataV7) this.$vehicleData).getTripEvaluation(), ((VehicleDataV7) this.$vehicleData).getTractionControlCounter());
                this.this$0.updateAlerts(this.$vehicle, false, false);
                this.this$0.updateAlerts(this.$vehicle, ((VehicleDataV7) this.$vehicleData).getIsEngineAlarm(), ((VehicleDataV7) this.$vehicleData).isBatteryLevelKo());
                this.this$0.updateFuelLevelActivity(this.$vehicle, ((VehicleDataV7) this.$vehicleData).getFuelLevel());
                this.this$0.checkServiceAlert(this.$vehicle, this.$vehicleModel);
            } else if (baseVehicleData instanceof VehicleDataRs660) {
                this.this$0.updateVehicle(this.$vehicle, (VehicleDataRs660) baseVehicleData);
                VehicleDataManager vehicleDataManager3 = this.this$0;
                Vehicle vehicle3 = this.$vehicle;
                BaseVehicleData baseVehicleData4 = this.$vehicleData;
                vehicleDataManager3.updateTrip(vehicle3, (VehicleDataRs660) baseVehicleData4, this.$activity, baseVehicleData4.getTripDistanceKm(), ((VehicleDataRs660) this.$vehicleData).getTripEvaluation(), ((VehicleDataRs660) this.$vehicleData).getTractionControlCounter());
                this.this$0.updateAlerts(this.$vehicle, false, false);
                this.this$0.checkServiceAlert(this.$vehicle, this.$vehicleModel);
            } else if (baseVehicleData instanceof VehicleDataV100Stelvio) {
                this.this$0.updateVehicle(this.$vehicle, (VehicleDataV100Stelvio) baseVehicleData);
                VehicleDataManager vehicleDataManager4 = this.this$0;
                Vehicle vehicle4 = this.$vehicle;
                BaseVehicleData baseVehicleData5 = this.$vehicleData;
                vehicleDataManager4.updateTrip(vehicle4, (VehicleDataV100Stelvio) baseVehicleData5, this.$activity, baseVehicleData5.getTripDistanceKm(), ((VehicleDataV100Stelvio) this.$vehicleData).getTripEvaluation(), ((VehicleDataV100Stelvio) this.$vehicleData).getTractionControlCounter());
                this.this$0.updateAlerts(this.$vehicle, false, false);
                this.this$0.checkServiceAlert(this.$vehicle, this.$vehicleModel);
            } else if (baseVehicleData instanceof VehicleDataV85Euro5Plus) {
                this.this$0.updateVehicle(this.$vehicle, (VehicleDataV85Euro5Plus) baseVehicleData);
                VehicleDataManager vehicleDataManager5 = this.this$0;
                Vehicle vehicle5 = this.$vehicle;
                BaseVehicleData baseVehicleData6 = this.$vehicleData;
                vehicleDataManager5.updateTrip(vehicle5, (VehicleDataV85Euro5Plus) baseVehicleData6, this.$activity, baseVehicleData6.getTripDistanceKm(), ((VehicleDataV85Euro5Plus) this.$vehicleData).getTripEvaluation(), ((VehicleDataV85Euro5Plus) this.$vehicleData).getTractionControlCounter());
                this.this$0.updateAlerts(this.$vehicle, false, false);
                this.this$0.checkServiceAlert(this.$vehicle, this.$vehicleModel);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateVehicle(Vehicle vehicle, VehicleDataMotoguzzi vehicleData) {
        Log.d(this.TAG, "updateVehicle");
        vehicle.setImperialDistance(getDistanceUnit() == DistanceUnit.IMPERIAL);
        vehicle.setImperialTemperature(getTemperatureUnit() == TemperatureUnit.FAHRENHEIT);
        vehicle.setTotalMileage(Double.valueOf(vehicleData.getOdometerKm()));
        vehicle.setFuelLevel(Integer.valueOf(vehicleData.getFuelLevel()));
        vehicle.setBatteryLevel(Double.valueOf(vehicleData.getBatteryLevel()));
        vehicle.setHasNavigator(Boolean.valueOf(vehicleData.getHasNavigator()));
        AppDatabase.INSTANCE.getINSTANCE().vehicle().update(vehicle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateVehicle(Vehicle vehicle, VehicleDataV7 vehicleData) {
        Log.d(this.TAG, "updateVehicle");
        vehicle.setImperialDistance(getDistanceUnit() == DistanceUnit.IMPERIAL);
        vehicle.setImperialTemperature(getTemperatureUnit() == TemperatureUnit.FAHRENHEIT);
        vehicle.setTotalMileage(Double.valueOf(vehicleData.getOdometerKm()));
        vehicle.setFuelLevel(Integer.valueOf(vehicleData.getFuelLevel()));
        vehicle.setBatteryLevel(Double.valueOf(vehicleData.getBatteryLevel()));
        vehicle.setHasNavigator(Boolean.valueOf(vehicleData.getHasNavigator()));
        AppDatabase.INSTANCE.getINSTANCE().vehicle().update(vehicle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateVehicle(Vehicle vehicle, VehicleDataRs660 vehicleData) {
        Log.d(this.TAG, "updateVehicle");
        vehicle.setImperialDistance(getDistanceUnit() == DistanceUnit.IMPERIAL);
        vehicle.setImperialTemperature(getTemperatureUnit() == TemperatureUnit.FAHRENHEIT);
        vehicle.setTotalMileage(Double.valueOf(vehicleData.getOdometerKm()));
        vehicle.setFuelLevel(Integer.valueOf(vehicleData.getFuelLevel()));
        vehicle.setBatteryLevel(Double.valueOf(vehicleData.getBatteryLevel()));
        vehicle.setHasNavigator(Boolean.valueOf(vehicleData.getHasNavigator()));
        AppDatabase.INSTANCE.getINSTANCE().vehicle().update(vehicle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateVehicle(Vehicle vehicle, VehicleDataV100Stelvio vehicleData) {
        Log.d(this.TAG, "updateVehicle");
        vehicle.setImperialDistance(getDistanceUnit() == DistanceUnit.IMPERIAL);
        vehicle.setImperialTemperature(getTemperatureUnit() == TemperatureUnit.FAHRENHEIT);
        vehicle.setTotalMileage(Double.valueOf(vehicleData.getOdometerKm()));
        vehicle.setFuelLevel(Integer.valueOf(vehicleData.getFuelLevel()));
        vehicle.setBatteryLevel(Double.valueOf(vehicleData.getBatteryLevel()));
        vehicle.setHasNavigator(Boolean.valueOf(vehicleData.getHasNavigator()));
        AppDatabase.INSTANCE.getINSTANCE().vehicle().update(vehicle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateVehicle(Vehicle vehicle, VehicleDataV85Euro5Plus vehicleData) {
        Log.d(this.TAG, "updateVehicle");
        vehicle.setImperialDistance(getDistanceUnit() == DistanceUnit.IMPERIAL);
        vehicle.setImperialTemperature(getTemperatureUnit() == TemperatureUnit.FAHRENHEIT);
        vehicle.setTotalMileage(Double.valueOf(vehicleData.getOdometerKm()));
        vehicle.setFuelLevel(Integer.valueOf(vehicleData.getFuelLevel()));
        vehicle.setBatteryLevel(Double.valueOf(vehicleData.getBatteryLevel()));
        vehicle.setHasNavigator(Boolean.valueOf(vehicleData.getHasNavigator()));
        AppDatabase.INSTANCE.getINSTANCE().vehicle().update(vehicle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTrip(Vehicle vehicle, VehicleDataMotoguzzi vehicleData, Activity activity, double distance, double tripEvaluation, int tractionControlCounter) {
        if (activity == null || distance == activity.getUpdatedValue()) {
            return;
        }
        Log.d(this.TAG, "updateTrip");
        activity.setUpdatedValue(distance);
        activity.setAvgTripFuelConsumption(vehicleData.getAvgConsumptionKml());
        activity.setUpdateTimestamp(System.currentTimeMillis());
        activity.setEcoLevelTrip(tripEvaluation);
        activity.setTractionControlCounter(Integer.valueOf(tractionControlCounter));
        if (distance >= this.MIN_DISTANCE_FOR_VALID_TRIP) {
            AppDatabase.INSTANCE.getINSTANCE().activity().insertOrUpdate(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTrip(Vehicle vehicle, VehicleDataV7 vehicleData, Activity activity, double distance, double tripEvaluation, int tractionControlCounter) {
        if (activity == null || distance == activity.getUpdatedValue()) {
            return;
        }
        Log.d(this.TAG, "updateTrip");
        activity.setUpdatedValue(distance);
        activity.setAvgTripFuelConsumption(vehicleData.getAvgConsumptionKml());
        activity.setUpdateTimestamp(System.currentTimeMillis());
        activity.setEcoLevelTrip(tripEvaluation);
        activity.setTractionControlCounter(Integer.valueOf(tractionControlCounter));
        if (distance >= this.MIN_DISTANCE_FOR_VALID_TRIP) {
            AppDatabase.INSTANCE.getINSTANCE().activity().insertOrUpdate(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTrip(Vehicle vehicle, VehicleDataRs660 vehicleData, Activity activity, double distance, double tripEvaluation, int tractionControlCounter) {
        if (activity == null || distance == activity.getUpdatedValue()) {
            return;
        }
        Log.d(this.TAG, "updateTrip");
        activity.setUpdatedValue(distance);
        activity.setAvgTripFuelConsumption(vehicleData.getAvgConsumptionKml());
        activity.setUpdateTimestamp(System.currentTimeMillis());
        activity.setEcoLevelTrip(tripEvaluation);
        activity.setTractionControlCounter(Integer.valueOf(tractionControlCounter));
        if (distance >= this.MIN_DISTANCE_FOR_VALID_TRIP) {
            AppDatabase.INSTANCE.getINSTANCE().activity().insertOrUpdate(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTrip(Vehicle vehicle, VehicleDataV100Stelvio vehicleData, Activity activity, double distance, double tripEvaluation, int tractionControlCounter) {
        if (activity == null || distance == activity.getUpdatedValue()) {
            return;
        }
        Log.d(this.TAG, "updateTrip");
        activity.setUpdatedValue(distance);
        activity.setAvgTripFuelConsumption(vehicleData.getAvgConsumptionKml());
        activity.setUpdateTimestamp(System.currentTimeMillis());
        activity.setEcoLevelTrip(tripEvaluation);
        activity.setTractionControlCounter(Integer.valueOf(tractionControlCounter));
        if (distance >= this.MIN_DISTANCE_FOR_VALID_TRIP) {
            AppDatabase.INSTANCE.getINSTANCE().activity().insertOrUpdate(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTrip(Vehicle vehicle, VehicleDataV85Euro5Plus vehicleData, Activity activity, double distance, double tripEvaluation, int tractionControlCounter) {
        if (activity == null || distance == activity.getUpdatedValue()) {
            return;
        }
        Log.d(this.TAG, "updateTrip");
        activity.setUpdatedValue(distance);
        activity.setAvgTripFuelConsumption(vehicleData.getAvgConsumptionKml());
        activity.setUpdateTimestamp(System.currentTimeMillis());
        activity.setEcoLevelTrip(tripEvaluation);
        activity.setTractionControlCounter(Integer.valueOf(tractionControlCounter));
        if (distance >= this.MIN_DISTANCE_FOR_VALID_TRIP) {
            AppDatabase.INSTANCE.getINSTANCE().activity().insertOrUpdate(activity);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    protected void finishTrip(Vehicle vehicle, Activity activity, BaseVehicleData vehicleData) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        if (activity == null || activity.getEndTimestamp() != null) {
            return;
        }
        Log.d(this.TAG, "finishTrip");
        long jCurrentTimeMillis = System.currentTimeMillis();
        activity.setEndTimestamp(Long.valueOf(jCurrentTimeMillis));
        activity.setUpdateTimestamp(jCurrentTimeMillis);
        if (activity.getUpdatedValue() >= this.MIN_DISTANCE_FOR_VALID_TRIP) {
            AppDatabase.INSTANCE.getINSTANCE().activity().update(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateFuelLevelActivity(Vehicle vehicle, int fuelLevel) {
        if (getMDataReceivedCounter() < this.SKIP_READ_NUMBER) {
            return;
        }
        Integer num = this.lastFuelLevel;
        if (num != null) {
            int iIntValue = num.intValue();
            if (!this.lowFuelShown && fuelLevel == 0) {
                Activity activity = new Activity(System.currentTimeMillis() + "_" + Activity.Type.LOW_FUEL.getCode(), vehicle.getSerial(), vehicle.getUserId(), Activity.Type.LOW_FUEL);
                activity.setFuelLevel(fuelLevel);
                getMActivityDao().insert(activity);
                this.lowFuelShown = true;
                EventBus.getDefault().post(new AppNotificationEvent.Event(AppAlertManager.NotificationType.LOW_FUEL));
            } else if (!this.refillChecked && fuelLevel > iIntValue + 1) {
                Activity activity2 = new Activity(System.currentTimeMillis() + "_" + Activity.Type.REFILLED.getCode(), vehicle.getSerial(), vehicle.getUserId(), Activity.Type.REFILLED);
                activity2.setFuelLevel(fuelLevel);
                getMActivityDao().insert(activity2);
                this.lowFuelShown = false;
                this.refillChecked = true;
            }
        }
        this.lastFuelLevel = Integer.valueOf(fuelLevel);
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    protected ArrayList<String> collectData() {
        Log.d(this.TAG, "collectData");
        BaseVehicleData vehicleData = getVehicleData();
        if (vehicleData != null) {
            if (vehicleData instanceof VehicleDataMotoguzzi) {
                String strValueOf = String.valueOf(System.currentTimeMillis());
                String str = this.valueFormatter.format(vehicleData.getTripDistanceKm());
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String str2 = this.valueFormatter.format(vehicleData.getSpeedometerKmHFiltered());
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                VehicleDataMotoguzzi vehicleDataMotoguzzi = (VehicleDataMotoguzzi) vehicleData;
                String str3 = this.valueFormatter.format(vehicleDataMotoguzzi.getRpmFiltered());
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                String str4 = this.valueFormatter.format(vehicleDataMotoguzzi.getConsumptionKmlFiltered());
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                String str5 = this.valueFormatter.format(vehicleDataMotoguzzi.getAvgConsumptionKml());
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                String str6 = this.valueFormatter.format(vehicleDataMotoguzzi.getGasFiltered());
                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                String str7 = this.valueFormatter.format(vehicleDataMotoguzzi.getAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                String strValueOf2 = String.valueOf(vehicleDataMotoguzzi.getTractionControlLevel());
                String str8 = this.valueFormatter.format(vehicleDataMotoguzzi.getPowerFiltered());
                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                String str9 = this.valueFormatter.format(vehicleDataMotoguzzi.getBatteryLevel());
                Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                String str10 = this.valueFormatter.format(vehicleDataMotoguzzi.getGear());
                Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                String str11 = this.valueFormatter.format(Integer.valueOf(vehicleDataMotoguzzi.getWarningLamp()));
                Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                String str12 = this.valueFormatter.format(Integer.valueOf(vehicleDataMotoguzzi.getEngineAlarm()));
                Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                String str13 = this.valueFormatter.format(Integer.valueOf(vehicleDataMotoguzzi.getAbsMap()));
                Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                String str14 = this.valueFormatter.format(Integer.valueOf(vehicleDataMotoguzzi.getTractionControlLevel()));
                Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                String str15 = this.valueFormatter.format(Integer.valueOf(vehicleDataMotoguzzi.getUrgentService()));
                Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                String str16 = this.valueFormatter.format(Integer.valueOf(vehicleDataMotoguzzi.getOilAlarm()));
                Intrinsics.checkNotNullExpressionValue(str16, "format(...)");
                String str17 = this.valueFormatter.format(Integer.valueOf(vehicleDataMotoguzzi.getFuelLevel()));
                Intrinsics.checkNotNullExpressionValue(str17, "format(...)");
                String str18 = this.valueFormatter.format(vehicleDataMotoguzzi.getEngineTemp());
                Intrinsics.checkNotNullExpressionValue(str18, "format(...)");
                String str19 = this.valueFormatter.format(vehicleDataMotoguzzi.getOdometer());
                Intrinsics.checkNotNullExpressionValue(str19, "format(...)");
                String str20 = this.valueFormatter.format(vehicleDataMotoguzzi.getSlipFiltered());
                Intrinsics.checkNotNullExpressionValue(str20, "format(...)");
                return CollectionsKt.arrayListOf(strValueOf, str, str2, str3, str4, str5, str6, str7, strValueOf2, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20);
            }
            if (vehicleData instanceof VehicleDataV7) {
                String strValueOf3 = String.valueOf(System.currentTimeMillis());
                String str21 = this.valueFormatter.format(vehicleData.getTripDistanceKm());
                Intrinsics.checkNotNullExpressionValue(str21, "format(...)");
                String str22 = this.valueFormatter.format(vehicleData.getSpeedometerKmHFiltered());
                Intrinsics.checkNotNullExpressionValue(str22, "format(...)");
                VehicleDataV7 vehicleDataV7 = (VehicleDataV7) vehicleData;
                String str23 = this.valueFormatter.format(vehicleDataV7.getRpmFiltered());
                Intrinsics.checkNotNullExpressionValue(str23, "format(...)");
                String str24 = this.valueFormatter.format(vehicleDataV7.getConsumptionKmlFiltered());
                Intrinsics.checkNotNullExpressionValue(str24, "format(...)");
                String str25 = this.valueFormatter.format(vehicleDataV7.getAvgConsumptionKml());
                Intrinsics.checkNotNullExpressionValue(str25, "format(...)");
                String str26 = this.valueFormatter.format(vehicleDataV7.getGasFiltered());
                Intrinsics.checkNotNullExpressionValue(str26, "format(...)");
                String str27 = this.valueFormatter.format(vehicleDataV7.getAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str27, "format(...)");
                String strValueOf4 = String.valueOf(vehicleDataV7.getTractionControlStatus());
                String str28 = this.valueFormatter.format(vehicleDataV7.getPowerFiltered());
                Intrinsics.checkNotNullExpressionValue(str28, "format(...)");
                String str29 = this.valueFormatter.format(vehicleDataV7.getBatteryLevel());
                Intrinsics.checkNotNullExpressionValue(str29, "format(...)");
                String str30 = this.valueFormatter.format(vehicleDataV7.getGear());
                Intrinsics.checkNotNullExpressionValue(str30, "format(...)");
                String str31 = this.valueFormatter.format(Integer.valueOf(vehicleDataV7.getWarningLamp()));
                Intrinsics.checkNotNullExpressionValue(str31, "format(...)");
                String str32 = this.valueFormatter.format(Integer.valueOf(vehicleDataV7.getEngineAlarm()));
                Intrinsics.checkNotNullExpressionValue(str32, "format(...)");
                String str33 = this.valueFormatter.format(Integer.valueOf(vehicleDataV7.getAbsMap()));
                Intrinsics.checkNotNullExpressionValue(str33, "format(...)");
                String str34 = this.valueFormatter.format(Integer.valueOf(vehicleDataV7.getTractionControlLevel()));
                Intrinsics.checkNotNullExpressionValue(str34, "format(...)");
                String str35 = this.valueFormatter.format(Integer.valueOf(vehicleDataV7.getUrgentService()));
                Intrinsics.checkNotNullExpressionValue(str35, "format(...)");
                String str36 = this.valueFormatter.format(Integer.valueOf(vehicleDataV7.getOilAlarm()));
                Intrinsics.checkNotNullExpressionValue(str36, "format(...)");
                String str37 = this.valueFormatter.format(Integer.valueOf(vehicleDataV7.getFuelLevel()));
                Intrinsics.checkNotNullExpressionValue(str37, "format(...)");
                String str38 = this.valueFormatter.format(vehicleDataV7.getOdometer());
                Intrinsics.checkNotNullExpressionValue(str38, "format(...)");
                return CollectionsKt.arrayListOf(strValueOf3, str21, str22, str23, str24, str25, str26, str27, strValueOf4, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38);
            }
            if (vehicleData instanceof VehicleDataRs660) {
                String strValueOf5 = String.valueOf(System.currentTimeMillis());
                String str39 = this.valueFormatter.format(vehicleData.getTripDistanceKm());
                Intrinsics.checkNotNullExpressionValue(str39, "format(...)");
                String str40 = this.valueFormatter.format(vehicleData.getSpeedometerKmHFiltered());
                Intrinsics.checkNotNullExpressionValue(str40, "format(...)");
                VehicleDataRs660 vehicleDataRs660 = (VehicleDataRs660) vehicleData;
                String str41 = this.valueFormatter.format(vehicleDataRs660.getRpmFiltered());
                Intrinsics.checkNotNullExpressionValue(str41, "format(...)");
                String str42 = this.valueFormatter.format(vehicleDataRs660.getConsumptionKmlFiltered());
                Intrinsics.checkNotNullExpressionValue(str42, "format(...)");
                String str43 = this.valueFormatter.format(vehicleDataRs660.getAvgConsumptionKml());
                Intrinsics.checkNotNullExpressionValue(str43, "format(...)");
                String str44 = this.valueFormatter.format(vehicleDataRs660.getGasFiltered());
                Intrinsics.checkNotNullExpressionValue(str44, "format(...)");
                String str45 = this.valueFormatter.format(vehicleDataRs660.getAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str45, "format(...)");
                String strValueOf6 = String.valueOf(vehicleDataRs660.getTractionControlStatus());
                String str46 = this.valueFormatter.format(vehicleDataRs660.getPowerFiltered());
                Intrinsics.checkNotNullExpressionValue(str46, "format(...)");
                String str47 = this.valueFormatter.format(vehicleDataRs660.getBatteryLevel());
                Intrinsics.checkNotNullExpressionValue(str47, "format(...)");
                String str48 = this.valueFormatter.format(vehicleDataRs660.getGear());
                Intrinsics.checkNotNullExpressionValue(str48, "format(...)");
                String str49 = this.valueFormatter.format(Integer.valueOf(vehicleDataRs660.getWarningLamp()));
                Intrinsics.checkNotNullExpressionValue(str49, "format(...)");
                String str50 = this.valueFormatter.format(Integer.valueOf(vehicleDataRs660.getEngineAlarm()));
                Intrinsics.checkNotNullExpressionValue(str50, "format(...)");
                String str51 = this.valueFormatter.format(Integer.valueOf(vehicleDataRs660.getAbsMap()));
                Intrinsics.checkNotNullExpressionValue(str51, "format(...)");
                String strValueOf7 = String.valueOf(vehicleDataRs660.getTractionControlLevel());
                String str52 = this.valueFormatter.format(Integer.valueOf(vehicleDataRs660.getUrgentService()));
                Intrinsics.checkNotNullExpressionValue(str52, "format(...)");
                String str53 = this.valueFormatter.format(Integer.valueOf(vehicleDataRs660.getOilAlarm()));
                Intrinsics.checkNotNullExpressionValue(str53, "format(...)");
                String str54 = this.valueFormatter.format(Integer.valueOf(vehicleDataRs660.getFuelLevel()));
                Intrinsics.checkNotNullExpressionValue(str54, "format(...)");
                String str55 = this.valueFormatter.format(vehicleDataRs660.getEngineTemp());
                Intrinsics.checkNotNullExpressionValue(str55, "format(...)");
                String str56 = this.valueFormatter.format(vehicleDataRs660.getOilTemp());
                Intrinsics.checkNotNullExpressionValue(str56, "format(...)");
                String str57 = this.valueFormatter.format(vehicleDataRs660.getExternalTemperatureCelsius());
                Intrinsics.checkNotNullExpressionValue(str57, "format(...)");
                String str58 = this.valueFormatter.format(vehicleDataRs660.getOdometerKm());
                Intrinsics.checkNotNullExpressionValue(str58, "format(...)");
                String str59 = this.valueFormatter.format(vehicleDataRs660.getSlipFiltered());
                Intrinsics.checkNotNullExpressionValue(str59, "format(...)");
                String str60 = this.valueFormatter.format(vehicleDataRs660.getBrakePressureFront());
                Intrinsics.checkNotNullExpressionValue(str60, "format(...)");
                String str61 = this.valueFormatter.format(vehicleDataRs660.getTipOverSensor());
                Intrinsics.checkNotNullExpressionValue(str61, "format(...)");
                String str62 = this.valueFormatter.format(vehicleDataRs660.getRollAngleFiltered());
                Intrinsics.checkNotNullExpressionValue(str62, "format(...)");
                String str63 = this.valueFormatter.format(vehicleDataRs660.getLateralAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str63, "format(...)");
                String str64 = this.valueFormatter.format(vehicleDataRs660.getLongitudinalAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str64, "format(...)");
                return CollectionsKt.arrayListOf(strValueOf5, str39, str40, str41, str42, str43, str44, str45, strValueOf6, str46, str47, str48, str49, str50, str51, strValueOf7, str52, str53, str54, str55, str56, str57, str58, str59, str60, str61, str62, str63, str64);
            }
            if (vehicleData instanceof VehicleDataV100Stelvio) {
                String strValueOf8 = String.valueOf(System.currentTimeMillis());
                String str65 = this.valueFormatter.format(vehicleData.getTripDistanceKm());
                Intrinsics.checkNotNullExpressionValue(str65, "format(...)");
                String str66 = this.valueFormatter.format(vehicleData.getSpeedometerKmHFiltered());
                Intrinsics.checkNotNullExpressionValue(str66, "format(...)");
                VehicleDataV100Stelvio vehicleDataV100Stelvio = (VehicleDataV100Stelvio) vehicleData;
                String str67 = this.valueFormatter.format(vehicleDataV100Stelvio.getRpmFiltered());
                Intrinsics.checkNotNullExpressionValue(str67, "format(...)");
                String str68 = this.valueFormatter.format(vehicleDataV100Stelvio.getConsumptionKmlFiltered());
                Intrinsics.checkNotNullExpressionValue(str68, "format(...)");
                String str69 = this.valueFormatter.format(vehicleDataV100Stelvio.getAvgConsumptionKml());
                Intrinsics.checkNotNullExpressionValue(str69, "format(...)");
                String str70 = this.valueFormatter.format(vehicleDataV100Stelvio.getGasFiltered());
                Intrinsics.checkNotNullExpressionValue(str70, "format(...)");
                String str71 = this.valueFormatter.format(vehicleDataV100Stelvio.getAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str71, "format(...)");
                String strValueOf9 = String.valueOf(vehicleDataV100Stelvio.getTractionControlStatus());
                String str72 = this.valueFormatter.format(vehicleDataV100Stelvio.getPowerFiltered());
                Intrinsics.checkNotNullExpressionValue(str72, "format(...)");
                String str73 = this.valueFormatter.format(vehicleDataV100Stelvio.getBatteryLevel());
                Intrinsics.checkNotNullExpressionValue(str73, "format(...)");
                String str74 = this.valueFormatter.format(vehicleDataV100Stelvio.getGear());
                Intrinsics.checkNotNullExpressionValue(str74, "format(...)");
                String str75 = this.valueFormatter.format(Integer.valueOf(vehicleDataV100Stelvio.getWarningLamp()));
                Intrinsics.checkNotNullExpressionValue(str75, "format(...)");
                String str76 = this.valueFormatter.format(Integer.valueOf(vehicleDataV100Stelvio.getEngineAlarm()));
                Intrinsics.checkNotNullExpressionValue(str76, "format(...)");
                String str77 = this.valueFormatter.format(Integer.valueOf(vehicleDataV100Stelvio.getAbsMap()));
                Intrinsics.checkNotNullExpressionValue(str77, "format(...)");
                String strValueOf10 = String.valueOf(vehicleDataV100Stelvio.getTractionControlLevel());
                String str78 = this.valueFormatter.format(Integer.valueOf(vehicleDataV100Stelvio.getUrgentService()));
                Intrinsics.checkNotNullExpressionValue(str78, "format(...)");
                String str79 = this.valueFormatter.format(Integer.valueOf(vehicleDataV100Stelvio.getOilAlarm()));
                Intrinsics.checkNotNullExpressionValue(str79, "format(...)");
                String str80 = this.valueFormatter.format(Integer.valueOf(vehicleDataV100Stelvio.getFuelLevel()));
                Intrinsics.checkNotNullExpressionValue(str80, "format(...)");
                String str81 = this.valueFormatter.format(vehicleDataV100Stelvio.getEngineTemp());
                Intrinsics.checkNotNullExpressionValue(str81, "format(...)");
                String str82 = this.valueFormatter.format(vehicleDataV100Stelvio.getOilTemp());
                Intrinsics.checkNotNullExpressionValue(str82, "format(...)");
                String str83 = this.valueFormatter.format(vehicleDataV100Stelvio.getExternalTemperatureCelsius());
                Intrinsics.checkNotNullExpressionValue(str83, "format(...)");
                String str84 = this.valueFormatter.format(vehicleDataV100Stelvio.getOdometerKm());
                Intrinsics.checkNotNullExpressionValue(str84, "format(...)");
                String str85 = this.valueFormatter.format(vehicleDataV100Stelvio.getSlipFiltered());
                Intrinsics.checkNotNullExpressionValue(str85, "format(...)");
                String str86 = this.valueFormatter.format(vehicleDataV100Stelvio.getBrakePressureFront());
                Intrinsics.checkNotNullExpressionValue(str86, "format(...)");
                String str87 = this.valueFormatter.format(vehicleDataV100Stelvio.getTipOverSensor());
                Intrinsics.checkNotNullExpressionValue(str87, "format(...)");
                String str88 = this.valueFormatter.format(vehicleDataV100Stelvio.getRollAngleFiltered());
                Intrinsics.checkNotNullExpressionValue(str88, "format(...)");
                String str89 = this.valueFormatter.format(vehicleDataV100Stelvio.getLateralAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str89, "format(...)");
                String str90 = this.valueFormatter.format(vehicleDataV100Stelvio.getLongitudinalAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str90, "format(...)");
                return CollectionsKt.arrayListOf(strValueOf8, str65, str66, str67, str68, str69, str70, str71, strValueOf9, str72, str73, str74, str75, str76, str77, strValueOf10, str78, str79, str80, str81, str82, str83, str84, str85, str86, str87, str88, str89, str90);
            }
            if (vehicleData instanceof VehicleDataV85Euro5Plus) {
                String strValueOf11 = String.valueOf(System.currentTimeMillis());
                String str91 = this.valueFormatter.format(vehicleData.getTripDistanceKm());
                Intrinsics.checkNotNullExpressionValue(str91, "format(...)");
                String str92 = this.valueFormatter.format(vehicleData.getSpeedometerKmHFiltered());
                Intrinsics.checkNotNullExpressionValue(str92, "format(...)");
                VehicleDataV85Euro5Plus vehicleDataV85Euro5Plus = (VehicleDataV85Euro5Plus) vehicleData;
                String str93 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getRpmFiltered());
                Intrinsics.checkNotNullExpressionValue(str93, "format(...)");
                String str94 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getConsumptionKmlFiltered());
                Intrinsics.checkNotNullExpressionValue(str94, "format(...)");
                String str95 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getAvgConsumptionKml());
                Intrinsics.checkNotNullExpressionValue(str95, "format(...)");
                String str96 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getGasFiltered());
                Intrinsics.checkNotNullExpressionValue(str96, "format(...)");
                String str97 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str97, "format(...)");
                String strValueOf12 = String.valueOf(vehicleDataV85Euro5Plus.getTractionControlStatus());
                String str98 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getPowerFiltered());
                Intrinsics.checkNotNullExpressionValue(str98, "format(...)");
                String str99 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getBatteryLevel());
                Intrinsics.checkNotNullExpressionValue(str99, "format(...)");
                String str100 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getGear());
                Intrinsics.checkNotNullExpressionValue(str100, "format(...)");
                String str101 = this.valueFormatter.format(Integer.valueOf(vehicleDataV85Euro5Plus.getWarningLamp()));
                Intrinsics.checkNotNullExpressionValue(str101, "format(...)");
                String str102 = this.valueFormatter.format(Integer.valueOf(vehicleDataV85Euro5Plus.getEngineAlarm()));
                Intrinsics.checkNotNullExpressionValue(str102, "format(...)");
                String str103 = this.valueFormatter.format(Integer.valueOf(vehicleDataV85Euro5Plus.getAbsMap()));
                Intrinsics.checkNotNullExpressionValue(str103, "format(...)");
                String strValueOf13 = String.valueOf(vehicleDataV85Euro5Plus.getTractionControlLevel());
                String str104 = this.valueFormatter.format(Integer.valueOf(vehicleDataV85Euro5Plus.getUrgentService()));
                Intrinsics.checkNotNullExpressionValue(str104, "format(...)");
                String str105 = this.valueFormatter.format(Integer.valueOf(vehicleDataV85Euro5Plus.getOilAlarm()));
                Intrinsics.checkNotNullExpressionValue(str105, "format(...)");
                String str106 = this.valueFormatter.format(Integer.valueOf(vehicleDataV85Euro5Plus.getFuelLevel()));
                Intrinsics.checkNotNullExpressionValue(str106, "format(...)");
                String str107 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getEngineTemp());
                Intrinsics.checkNotNullExpressionValue(str107, "format(...)");
                String str108 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getOilTemp());
                Intrinsics.checkNotNullExpressionValue(str108, "format(...)");
                String str109 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getExternalTemperatureCelsius());
                Intrinsics.checkNotNullExpressionValue(str109, "format(...)");
                String str110 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getOdometerKm());
                Intrinsics.checkNotNullExpressionValue(str110, "format(...)");
                String str111 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getSlipFiltered());
                Intrinsics.checkNotNullExpressionValue(str111, "format(...)");
                String str112 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getBrakePressureFront());
                Intrinsics.checkNotNullExpressionValue(str112, "format(...)");
                String str113 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getTipOverSensor());
                Intrinsics.checkNotNullExpressionValue(str113, "format(...)");
                String str114 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getRollAngle());
                Intrinsics.checkNotNullExpressionValue(str114, "format(...)");
                String str115 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getLateralAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str115, "format(...)");
                String str116 = this.valueFormatter.format(vehicleDataV85Euro5Plus.getLongitudinalAccelerationFiltered());
                Intrinsics.checkNotNullExpressionValue(str116, "format(...)");
                return CollectionsKt.arrayListOf(strValueOf11, str91, str92, str93, str94, str95, str96, str97, strValueOf12, str98, str99, str100, str101, str102, str103, strValueOf13, str104, str105, str106, str107, str108, str109, str110, str111, str112, str113, str114, str115, str116);
            }
            throw new IllegalStateException("Unhandled vehicleData");
        }
        return new ArrayList<>();
    }

    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    protected ArrayList<String> getCollectingDataHeader() {
        Log.d(this.TAG, "getCollectingDataHeader");
        BaseVehicleData vehicleData = getVehicleData();
        if (vehicleData instanceof VehicleDataMotoguzzi) {
            return CollectionsKt.arrayListOf("ts", "distance", "speed", "rpm", "consumption", "avgConsumption", "gas", "acceleration", "traction", "power", "batteryVoltage", "gear", "EcuWarningLamp", "MilLamp", "ABSLevel", "TracLevel", "EcuUrgentServiceFlag", "OilAlarm", "FuelLevel", "engineTemp", "odometer", "wheelSlip");
        }
        if (vehicleData instanceof VehicleDataV7) {
            return CollectionsKt.arrayListOf("ts", "distance", "speed", "rpm", "consumption", "avgConsumption", "gas", "acceleration", "traction", "power", "batteryVoltage", "gear", "EcuWarningLamp", "MilLamp", "ABSLevel", "TracLevel", "EcuUrgentServiceFlag", "OilAlarm", "FuelLevel", "odometer");
        }
        if (vehicleData instanceof VehicleDataRs660) {
            return CollectionsKt.arrayListOf("ts", "distance", "speed", "rpm", "consumption", "avgConsumption", "gas", "acceleration", "tractionLevel", "power", "batteryVoltage", "gear", "EcuWarningLamp", "MilLamp", "ABSLevel", "tractionStatus", "ecuUrgentServiceFlag", "oilAlarm", "fuelLevel", "engineTemp", "oilTemp", "externalTemp", "odometer", "wheelSlip", "brakePressureFront", "tipoverSensor", "roll", "lateralAcceleration", "longitudinalAcceleration");
        }
        if (vehicleData instanceof VehicleDataV100Stelvio) {
            return CollectionsKt.arrayListOf("ts", "distance", "speed", "rpm", "consumption", "avgConsumption", "gas", "acceleration", "tractionLevel", "power", "batteryVoltage", "gear", "EcuWarningLamp", "MilLamp", "ABSLevel", "tractionStatus", "ecuUrgentServiceFlag", "oilAlarm", "fuelLevel", "engineTemp", "oilTemp", "externalTemp", "odometer", "wheelSlip", "brakePressureFront", "tipoverSensor", "roll", "lateralAcceleration", "longitudinalAcceleration");
        }
        if (vehicleData instanceof VehicleDataV85Euro5Plus) {
            return CollectionsKt.arrayListOf("ts", "distance", "speed", "rpm", "consumption", "avgConsumption", "gas", "acceleration", "tractionLevel", "power", "batteryVoltage", "gear", "EcuWarningLamp", "MilLamp", "ABSLevel", "tractionStatus", "ecuUrgentServiceFlag", "oilAlarm", "fuelLevel", "engineTemp", "oilTemp", "externalTemp", "odometer", "wheelSlip", "brakePressureFront", "tipoverSensor", "roll", "lateralAcceleration", "longitudinalAcceleration");
        }
        throw new IllegalStateException("Unhandled vehicleData");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO5) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO4) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_EURO4) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100_STELVIO) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x01b9, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_SPECIAL) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x01c4, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE_E5) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01c8, code lost:
    
        r1 = new com.piaggio.bike.data.vehicle.trip.TripLiveSampling();
        r1.setTimestamp(java.lang.Long.parseLong(r17.get(0)));
        r1.setDistance(java.lang.Double.parseDouble(r17.get(1)));
        r1.setSpeed(java.lang.Double.parseDouble(r17.get(2)));
        r1.setRpm(java.lang.Double.parseDouble(r17.get(3)));
        r1.setConsumption(java.lang.Double.parseDouble(r17.get(4)));
        r1.setAvgConsumption(java.lang.Double.parseDouble(r17.get(5)));
        r1.setGas(java.lang.Double.parseDouble(r17.get(6)));
        r1.setAcceleration(java.lang.Double.parseDouble(r17.get(7)));
        r1.setTraction(java.lang.Double.parseDouble(r17.get(8)));
        r1.setPower(java.lang.Double.parseDouble(r17.get(9)));
        r1.setBatteryVoltage(java.lang.Double.parseDouble(r17.get(10)));
        r1.setGear(java.lang.Double.parseDouble(r17.get(11)));
        r1.setEcuWarningLamp(java.lang.Double.parseDouble(r17.get(12)));
        r1.setMilLamp(java.lang.Double.parseDouble(r17.get(13)));
        r1.setAbsLevel(java.lang.Double.parseDouble(r17.get(14)));
        r1.setTractionLevel(java.lang.Double.parseDouble(r17.get(15)));
        r1.setServiceWarning(java.lang.Double.parseDouble(r17.get(16)));
        r1.setOilAlarm(java.lang.Double.parseDouble(r17.get(17)));
        r1.setFuelLevel(java.lang.Double.parseDouble(r17.get(18)));
        r1.setOdometer(java.lang.Double.parseDouble(r17.get(19)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x02e3, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x02ea, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V85_2023) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x02ee, code lost:
    
        r1 = new com.piaggio.bike.data.vehicle.trip.TripLiveSampling();
        r1.setTimestamp(java.lang.Long.parseLong(r17.get(0)));
        r1.setDistance(java.lang.Double.parseDouble(r17.get(1)));
        r1.setSpeed(java.lang.Double.parseDouble(r17.get(2)));
        r1.setRpm(java.lang.Double.parseDouble(r17.get(3)));
        r1.setConsumption(java.lang.Double.parseDouble(r17.get(4)));
        r1.setAvgConsumption(java.lang.Double.parseDouble(r17.get(5)));
        r1.setGas(java.lang.Double.parseDouble(r17.get(6)));
        r1.setAcceleration(java.lang.Double.parseDouble(r17.get(7)));
        r1.setTractionLevel(java.lang.Double.parseDouble(r17.get(8)));
        r1.setPower(java.lang.Double.parseDouble(r17.get(9)));
        r1.setBatteryVoltage(java.lang.Double.parseDouble(r17.get(10)));
        r1.setGear(java.lang.Double.parseDouble(r17.get(11)));
        r1.setEcuWarningLamp(java.lang.Double.parseDouble(r17.get(12)));
        r1.setMilLamp(java.lang.Double.parseDouble(r17.get(13)));
        r1.setAbsLevel(java.lang.Double.parseDouble(r17.get(14)));
        r1.setTraction(java.lang.Double.parseDouble(r17.get(15)));
        r1.setServiceWarning(java.lang.Double.parseDouble(r17.get(16)));
        r1.setOilAlarm(java.lang.Double.parseDouble(r17.get(17)));
        r1.setFuelLevel(java.lang.Double.parseDouble(r17.get(18)));
        r1.setEngineTemp(java.lang.Double.parseDouble(r17.get(19)));
        r1.setOilTemp(java.lang.Double.parseDouble(r17.get(20)));
        r1.setExternalTemp(java.lang.Double.parseDouble(r17.get(21)));
        r1.setOdometer(java.lang.Double.parseDouble(r17.get(22)));
        r1.setWheelSlip(java.lang.Double.parseDouble(r17.get(23)));
        r1.setBrakePressureFront(java.lang.Double.parseDouble(r17.get(24)));
        r1.setTipOverSensor(java.lang.Double.parseDouble(r17.get(25)));
        r1.setRoll(com.piaggio.bike.utils.extension.NumberExtensionKt.convertCloseZeroNumber(java.lang.Double.parseDouble(r17.get(26))));
        r1.setLateralAcceleration(java.lang.Double.parseDouble(r17.get(27)));
        r1.setLongitudinalAcceleration(java.lang.Double.parseDouble(r17.get(28)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0494, code lost:
    
        return r1;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.piaggio.bike.data.vehicle.BaseVehicleDataManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected TripLiveSampling readData(List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        VehicleModel vehicleModel = getVehicleModel();
        String modelId = vehicleModel != null ? vehicleModel.getModelId() : null;
        if (modelId != null) {
            switch (modelId.hashCode()) {
                case -2009301808:
                    break;
                case -2001189240:
                    break;
                case -1989745413:
                    break;
                case -1076321842:
                    if (modelId.equals(VehicleModel.ID_MG_V85)) {
                        TripLiveSampling tripLiveSampling = new TripLiveSampling();
                        tripLiveSampling.setTimestamp(Long.parseLong(data.get(0)));
                        tripLiveSampling.setDistance(Double.parseDouble(data.get(1)));
                        tripLiveSampling.setSpeed(Double.parseDouble(data.get(2)));
                        tripLiveSampling.setRpm(Double.parseDouble(data.get(3)));
                        tripLiveSampling.setConsumption(Double.parseDouble(data.get(4)));
                        tripLiveSampling.setAvgConsumption(Double.parseDouble(data.get(5)));
                        tripLiveSampling.setGas(Double.parseDouble(data.get(6)));
                        tripLiveSampling.setAcceleration(Double.parseDouble(data.get(7)));
                        tripLiveSampling.setTractionLevel(Double.parseDouble(data.get(8)));
                        tripLiveSampling.setPower(Double.parseDouble(data.get(9)));
                        tripLiveSampling.setBatteryVoltage(Double.parseDouble(data.get(10)));
                        tripLiveSampling.setGear(Double.parseDouble(data.get(11)));
                        tripLiveSampling.setEcuWarningLamp(Double.parseDouble(data.get(12)));
                        tripLiveSampling.setMilLamp(Double.parseDouble(data.get(13)));
                        tripLiveSampling.setAbsLevel(Double.parseDouble(data.get(14)));
                        tripLiveSampling.setTraction(Double.parseDouble(data.get(15)));
                        tripLiveSampling.setServiceWarning(Double.parseDouble(data.get(16)));
                        tripLiveSampling.setOilAlarm(Double.parseDouble(data.get(17)));
                        tripLiveSampling.setFuelLevel(Double.parseDouble(data.get(18)));
                        tripLiveSampling.setEngineTemp(Double.parseDouble(data.get(19)));
                        tripLiveSampling.setOdometer(Double.parseDouble(data.get(20)));
                        tripLiveSampling.setWheelSlip(Double.parseDouble(data.get(21)));
                        return tripLiveSampling;
                    }
                    break;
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
            }
        }
        VehicleModel vehicleModel2 = getVehicleModel();
        throw new IllegalStateException("Unhandled vehicleData " + (vehicleModel2 != null ? vehicleModel2.getModelId() : null));
    }
}
