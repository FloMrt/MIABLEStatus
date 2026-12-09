package com.piaggio.bike.data.vehicle;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanResult;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.appdoit.utils.string.XRStringKt;
import com.facebook.internal.ServerProtocol;
import com.facebook.login.widget.ToolTipPopup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.database.entities.Vehicle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByteArray;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import timber.log.Timber;

/* JADX INFO: compiled from: PMP3DashboardConnector.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\b\b*\u0002\u0089\u0001\u0018\u0000 \u008d\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0006\u008d\u0001\u008e\u0001\u008f\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u0006H\u0016J\b\u0010/\u001a\u00020,H\u0016J\u0010\u00100\u001a\u00020,2\u0006\u00101\u001a\u000202H\u0016J\u0006\u00103\u001a\u00020,J(\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u000207H\u0017J\b\u00108\u001a\u00020,H\u0016J\u0010\u00109\u001a\u00020,2\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020,H\u0016J\b\u0010=\u001a\u00020,H\u0016J\u0010\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020\u0012H\u0016J\b\u0010@\u001a\u00020,H\u0016J\b\u0010A\u001a\u00020,H\u0016J\u0010\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020\"H\u0016J\u0010\u0010D\u001a\u00020,2\u0006\u0010C\u001a\u00020\"H\u0016J \u0010E\u001a\u00020,2\u0006\u0010F\u001a\u00020\"2\u0006\u0010G\u001a\u00020\"2\u0006\u0010H\u001a\u00020\"H\u0016J \u0010I\u001a\u00020,2\u0006\u0010C\u001a\u00020\"2\u0006\u0010G\u001a\u00020\"2\u0006\u0010H\u001a\u00020\"H\u0016J\u0010\u0010J\u001a\u00020,2\u0006\u0010K\u001a\u00020\"H\u0016J \u0010L\u001a\u00020\u00122\u0006\u0010M\u001a\u00020\"2\u0006\u0010N\u001a\u00020\"2\u0006\u0010O\u001a\u00020PH\u0016J$\u0010Q\u001a\u00020,2\u0006\u0010K\u001a\u00020\"2\b\u0010O\u001a\u0004\u0018\u00010P2\b\u0010R\u001a\u0004\u0018\u00010PH\u0016J\b\u0010S\u001a\u00020,H\u0016J\u0016\u0010T\u001a\u00020P2\u0006\u0010U\u001a\u00020\"2\u0006\u0010V\u001a\u00020\"J\u0010\u0010W\u001a\u00020,2\u0006\u0010O\u001a\u00020PH\u0016J\u0010\u0010X\u001a\u00020,2\u0006\u0010X\u001a\u00020YH\u0016J\u0012\u0010]\u001a\u00020,2\b\u0010^\u001a\u0004\u0018\u00010\u0010H\u0017J\b\u0010_\u001a\u00020,H\u0016J\u0010\u0010`\u001a\u00020,2\u0006\u0010a\u001a\u00020\u0012H\u0002J\u001a\u0010b\u001a\u00020\u00122\u0006\u0010c\u001a\u00020\u00102\b\u0010d\u001a\u0004\u0018\u00010\u0006H\u0003J\u0010\u0010e\u001a\u00020,2\u0006\u0010f\u001a\u00020\u0006H\u0016J\u0012\u0010m\u001a\u00020,2\b\u0010n\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010o\u001a\u00020,H\u0002J\b\u0010p\u001a\u00020,H\u0002J\b\u0010q\u001a\u00020,H\u0002J\b\u0010r\u001a\u00020,H\u0002J\b\u0010s\u001a\u00020,H\u0002J\b\u0010t\u001a\u00020,H\u0002J\b\u0010u\u001a\u00020\u0012H\u0002J\b\u0010v\u001a\u00020,H\u0002J\b\u0010w\u001a\u00020,H\u0002J\b\u0010x\u001a\u00020,H\u0002J$\u0010~\u001a\u00020,2\u0006\u0010\u007f\u001a\u00020\"2\u0007\u0010\u0080\u0001\u001a\u00020\u00122\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0006H\u0016J\u0011\u0010\u0082\u0001\u001a\u00020,2\u0006\u0010\u0014\u001a\u00020\u0012H\u0002J&\u0010\u0083\u0001\u001a\u00020,2\u0007\u0010\u0084\u0001\u001a\u00020\"2\u0007\u0010\u0085\u0001\u001a\u00020\"2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0006H\u0016J\t\u0010\u0086\u0001\u001a\u00020,H\u0002J\t\u0010\u008b\u0001\u001a\u00020 H\u0002J\b\u0010\u001f\u001a\u00020,H\u0002J\t\u0010\u008c\u0001\u001a\u00020,H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u001e\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020%@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u000e\u0010)\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010Z\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100[j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010`\\X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010h\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020zX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0088\u0001\u001a\u00030\u0089\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u008a\u0001¨\u0006\u0090\u0001"}, d2 = {"Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector;", "Lcom/piaggio/bike/data/vehicle/IDashboardConnector;", "Lcom/hella/pmp3lib/BLE$Interfaces$BLEScanCallback;", "Lcom/hella/pmp3lib/BLE$Interfaces$ConnectionStateCallback;", "Lcom/hella/pmp3lib/BLE$Interfaces$BLEOperationCallback;", "modelId", "", "<init>", "(Ljava/lang/String;)V", "mBle", "Lcom/hella/pmp3lib/BLE;", "mBleOperation", "Lcom/hella/pmp3lib/BLE$VehicleOperations;", "mDbcFilename", "mVehicleSerial", "mSelectedVehicle", "Landroid/bluetooth/le/ScanResult;", "mAutoConnect", "", "previousIgnitionState", "ignitionOn", "getIgnitionOn", "()Ljava/lang/Boolean;", "isConnected", "()Z", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector$DataListener;", "getListener$app_motoguzziRelease", "()Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector$DataListener;", "setListener$app_motoguzziRelease", "(Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector$DataListener;)V", "startDiscoveryCountDownTimer", "Landroid/os/CountDownTimer;", "ACTION_FOLLOW_ME_SIGNAL_DURATION_SECONDS", "", "ACTION_OPEN_SEAT_SIGNAL_DURATION_SECONDS", "value", "Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector$Status;", "status", "getStatus", "()Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector$Status;", "disconnectByUser", "reconnectionAttempts", "startDiscovery", "", "dbcRawResourceId", VehicleService.EXTRA_DBC_FILENAME, "stopDiscovery", "setConnectionLooper", "looper", "Landroid/os/Looper;", "reconnect", "connect", "vehicleSerial", "connectionTickRate", "", "disconnect", "deleteAndDisconnectVehicle", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "pauseReading", "resumeReading", "setConfigurationMode", "isConfigurationMode", "startInquiry", "stopInquiry", "readPmp2TableRow", "associatedTableRow", "unpair", "pair", "inquiryEntry", "currentRole", "currentDriver", "editAssociation", "getDevicesList", "type", "setPMP2CustomCanMessage", "id", "dlc", "payload", "", "sendCommand", "extra", "startLiveTracking", "convertIntToByte", TypedValues.Custom.S_INT, "byteLength", "setPMP2CustomMessage", "action", "Lcom/piaggio/bike/data/vehicle/IDashboardConnector$Action;", "scanResultMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "onScanResult", "scanResult", "onScanStop", "scanDevices", "autoConnect", "checkIfThisDeviceWasConnectedInThePast", "result", "pairedID", "setBluetoothDeviceAddress", "bluetoothDeviceAddress", "runtimeCallbackRegistered", "mState", "isAuthenticating", "isAlreadyConnecting", "authenticationCounter", "authenticationFailureCounter", "notifyState", ServerProtocol.DIALOG_PARAM_STATE, "onConnecting", "onConnected", "onDeviceReady", "onDisconnected", "onConnectionTimeout", "onAuthenticationTimeout", "checkAuthenticationFailedCount", "onAuthenticationFail", "onAlreadyConnected", "onAuthenticating", "connectionHandler", "Landroid/os/Handler;", "isFirstIgnitionEvent", "previousReceivedTime", "isKeyOn", "eventUpdate", "eventID", "success", "data", "onIgnitionStatusChange", "paramUpdate", "paramDataType", "paramID", "tryToRegisterForRuntimeData", "RUNTIME_COUNT_DOWN_TIME", "runtimeDataCountDownTimer", "com/piaggio/bike/data/vehicle/PMP3DashboardConnector$runtimeDataCountDownTimer$1", "Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector$runtimeDataCountDownTimer$1;", "newDiscoveryCountDownTimer", "stopDiscoveryCountdownTimer", "Companion", "Status", "DataListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PMP3DashboardConnector implements IDashboardConnector, BLE.Interfaces.BLEScanCallback, BLE.Interfaces.ConnectionStateCallback, BLE.Interfaces.BLEOperationCallback {
    private static final long CONNECTION_TICK_RATE = 250;
    private static final int MAX_AUTHENTICATION_FAILED = 6;
    private static final int MAX_RECONNECTION_ATTEMPTS = 3;
    private static final long RETRY_CONNECTION_AFTER_MILLIS = 3000;
    private static final long START_DISCOVERY_COUNT_DOWN_TIME = 10000;
    private final int ACTION_FOLLOW_ME_SIGNAL_DURATION_SECONDS;
    private final int ACTION_OPEN_SEAT_SIGNAL_DURATION_SECONDS;
    private final long RUNTIME_COUNT_DOWN_TIME;
    private int authenticationCounter;
    private int authenticationFailureCounter;
    private Handler connectionHandler;
    private boolean disconnectByUser;
    private boolean isAlreadyConnecting;
    private boolean isAuthenticating;
    private boolean isFirstIgnitionEvent;
    private boolean isKeyOn;
    private DataListener listener;
    private boolean mAutoConnect;
    private final BLE mBle;
    private final BLE.VehicleOperations mBleOperation;
    private String mDbcFilename;
    private ScanResult mSelectedVehicle;
    private String mState;
    private String mVehicleSerial;
    private final String modelId;
    private boolean previousIgnitionState;
    private long previousReceivedTime;
    private int reconnectionAttempts;
    private boolean runtimeCallbackRegistered;
    private final PMP3DashboardConnector$runtimeDataCountDownTimer$1 runtimeDataCountDownTimer;
    private final HashMap<String, ScanResult> scanResultMap;
    private CountDownTimer startDiscoveryCountDownTimer;
    private Status status;

    /* JADX INFO: compiled from: PMP3DashboardConnector.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\u0007¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector$DataListener;", "", "onDataReceived", "", "data", "Lkotlin/UByteArray;", "onDataReceived-GBYM_sE", "([B)V", "onCustomDataReceived", "onCustomDataReceived-GBYM_sE", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface DataListener {
        /* JADX INFO: renamed from: onCustomDataReceived-GBYM_sE */
        void mo955onCustomDataReceivedGBYM_sE(byte[] data);

        /* JADX INFO: renamed from: onDataReceived-GBYM_sE */
        void mo956onDataReceivedGBYM_sE(byte[] data);
    }

    /* JADX INFO: compiled from: PMP3DashboardConnector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/data/vehicle/PMP3DashboardConnector$Status;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "SCANNING", "CONNECTING", "AUTHENTICATING", "DEVICE_READY", "CONNECTED", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Status {
        IDLE,
        SCANNING,
        CONNECTING,
        AUTHENTICATING,
        DEVICE_READY,
        CONNECTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: PMP3DashboardConnector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IDashboardConnector.Action.values().length];
            try {
                iArr[IDashboardConnector.Action.FIND_ME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IDashboardConnector.Action.FOLLOW_ME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IDashboardConnector.Action.OPEN_SEAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void editAssociation(int associatedTableRow, int currentRole, int currentDriver) {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void getDevicesList(int type) {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void pair(int inquiryEntry, int currentRole, int currentDriver) {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void pauseReading() {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void readPmp2TableRow(int associatedTableRow) {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void resumeReading() {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void sendCommand(int type, byte[] payload, byte[] extra) {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setConfigurationMode(boolean isConfigurationMode) {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void startInquiry() {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void startLiveTracking() {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void stopInquiry() {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void unpair(int associatedTableRow) {
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.piaggio.bike.data.vehicle.PMP3DashboardConnector$runtimeDataCountDownTimer$1] */
    public PMP3DashboardConnector(String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        this.modelId = modelId;
        this.mDbcFilename = "";
        this.mVehicleSerial = "";
        this.ACTION_FOLLOW_ME_SIGNAL_DURATION_SECONDS = (Intrinsics.areEqual(modelId, "mp3_500_e5") || Intrinsics.areEqual(modelId, "mp3_400_e5")) ? 10 : 30;
        this.ACTION_OPEN_SEAT_SIGNAL_DURATION_SECONDS = 2;
        this.status = Status.IDLE;
        BLE ble = BLE.getInstance(PiaggioApplication.INSTANCE.getInstance());
        ble.registerConnectionCallback(this);
        ble.registerScanCallback(this);
        Intrinsics.checkNotNullExpressionValue(ble, "apply(...)");
        this.mBle = ble;
        BLE.VehicleOperations vehicleOperations = BLE.VehicleOperations.getInstance();
        vehicleOperations.registerCallBack(this);
        Intrinsics.checkNotNullExpressionValue(vehicleOperations, "apply(...)");
        this.mBleOperation = vehicleOperations;
        this.scanResultMap = new HashMap<>();
        this.connectionHandler = new Handler(Looper.getMainLooper());
        this.isFirstIgnitionEvent = true;
        final long j = ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME;
        this.RUNTIME_COUNT_DOWN_TIME = ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME;
        this.runtimeDataCountDownTimer = new CountDownTimer(j, j) { // from class: com.piaggio.bike.data.vehicle.PMP3DashboardConnector$runtimeDataCountDownTimer$1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Timber.INSTANCE.d("retry registerForRuntimeData after " + this.this$0.RUNTIME_COUNT_DOWN_TIME + " millis", new Object[0]);
                this.this$0.runtimeCallbackRegistered = false;
                this.this$0.tryToRegisterForRuntimeData();
            }
        };
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public Boolean getIgnitionOn() {
        return Boolean.valueOf(BLE.ignitionState);
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    /* JADX INFO: renamed from: isConnected */
    public boolean getIsConnected() {
        return BLE.isConnected;
    }

    /* JADX INFO: renamed from: getListener$app_motoguzziRelease, reason: from getter */
    public final DataListener getListener() {
        return this.listener;
    }

    public final void setListener$app_motoguzziRelease(DataListener dataListener) {
        this.listener = dataListener;
    }

    public final Status getStatus() {
        return this.status;
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void startDiscovery(int dbcRawResourceId, String dbcFilename) {
        Intrinsics.checkNotNullParameter(dbcFilename, "dbcFilename");
        Timber.INSTANCE.d("pmp3 --> startDiscovery", new Object[0]);
        this.mDbcFilename = dbcFilename;
        scanDevices(false);
        startDiscoveryCountDownTimer();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void stopDiscovery() {
        Timber.INSTANCE.d("pmp3 --> stopDiscovery", new Object[0]);
        if (this.status == Status.SCANNING) {
            BLE.stopLeScanning();
        }
        stopDiscoveryCountdownTimer();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setConnectionLooper(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.connectionHandler = new Handler(looper);
    }

    public final void reconnect() {
        String str;
        String str2;
        int i;
        if (this.mSelectedVehicle == null || (str = this.mVehicleSerial) == null || str.length() == 0 || (str2 = this.mDbcFilename) == null || str2.length() == 0 || getIsConnected() || (i = this.reconnectionAttempts) >= 3) {
            return;
        }
        this.reconnectionAttempts = i + 1;
        connect(0, this.mDbcFilename, this.mVehicleSerial, CONNECTION_TICK_RATE);
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void connect(int dbcRawResourceId, String dbcFilename, String vehicleSerial, long connectionTickRate) {
        Intrinsics.checkNotNullParameter(dbcFilename, "dbcFilename");
        Intrinsics.checkNotNullParameter(vehicleSerial, "vehicleSerial");
        Timber.INSTANCE.d("pmp3 --> connect...", new Object[0]);
        this.disconnectByUser = false;
        if (this.isAlreadyConnecting) {
            return;
        }
        this.mDbcFilename = dbcFilename;
        this.mVehicleSerial = vehicleSerial;
        this.connectionHandler.removeCallbacksAndMessages(null);
        Timber.INSTANCE.d("Selected vehicle " + this.mSelectedVehicle, new Object[0]);
        ScanResult scanResult = this.mSelectedVehicle;
        if (scanResult != null) {
            this.isAlreadyConnecting = true;
            this.mBle.initiateConnection(scanResult.getDevice());
        } else {
            scanDevices(false);
            stopDiscoveryCountdownTimer();
            startDiscoveryCountDownTimer();
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void disconnect() {
        Timber.INSTANCE.d("pmp3 --> disconnect...", new Object[0]);
        this.disconnectByUser = true;
        if (this.isAlreadyConnecting) {
            return;
        }
        cancel();
        stopDiscoveryCountdownTimer();
        this.connectionHandler.removeCallbacksAndMessages(null);
        stopDiscovery();
        Timber.INSTANCE.d("pmp3 --> force disconnect...", new Object[0]);
        this.mBle.initiateDisconnect();
        this.mSelectedVehicle = null;
        onDisconnected();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void deleteAndDisconnectVehicle(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Timber.INSTANCE.d("PMP3: delete and disconnect vehicle", new Object[0]);
        disconnect();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public boolean setPMP2CustomCanMessage(int id, int dlc, byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        byte[] bArr = {(byte) ((id >> 8) & 255), (byte) (id & 255)};
        byte[] bArr2 = new byte[dlc];
        int i = 0;
        while (i < dlc) {
            bArr2[i] = i < payload.length ? payload[i] : (byte) 0;
            i++;
        }
        this.mBle.sendCanData((byte) 2, (byte) 1, bArr, bArr2);
        return true;
    }

    public final byte[] convertIntToByte(int integer, int byteLength) {
        byte[] bArr = new byte[byteLength];
        for (int i = 0; i < byteLength; i++) {
            bArr[i] = (byte) ((integer >> (((byteLength - i) - 1) * 8)) & 255);
        }
        return bArr;
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setPMP2CustomMessage(byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.mBle.sendCanDatawithnavdata(convertIntToByte(0, 2)[0], (byte) 5, payload, false);
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void action(IDashboardConnector.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Timber.INSTANCE.d("action: " + action, new Object[0]);
        int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            this.mBleOperation.triggerEvent(101, null);
        } else if (i == 2) {
            this.mBleOperation.triggerEvent(102, String.valueOf(this.ACTION_FOLLOW_ME_SIGNAL_DURATION_SECONDS));
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.mBleOperation.triggerEvent(BLE.Interfaces.BLEOperationCallback.EVENT_ID_SEAT_OPEN, String.valueOf(this.ACTION_OPEN_SEAT_SIGNAL_DURATION_SECONDS));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    @Override // com.hella.pmp3lib.BLE.Interfaces.BLEScanCallback
    public void onScanResult(ScanResult scanResult) {
        boolean z;
        if (scanResult != null) {
            BluetoothDevice device = scanResult.getDevice();
            if ((device != null ? device.getName() : null) != null) {
                BluetoothDevice device2 = scanResult.getDevice();
                if ((device2 != null ? device2.getAddress() : null) == null) {
                    return;
                }
                String name = scanResult.getDevice().getName();
                if (name == null || name.length() == 0) {
                    z = false;
                } else {
                    String name2 = scanResult.getDevice().getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (!StringsKt.startsWith$default(name2, "PMP3", false, 2, (Object) null)) {
                        String name3 = scanResult.getDevice().getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        if (!StringsKt.startsWith$default(name3, "NOPAIR", false, 2, (Object) null)) {
                            z = false;
                        }
                    }
                    z = true;
                }
                boolean z2 = this.scanResultMap.get(scanResult.getDevice().getAddress()) == null;
                if (z && z2) {
                    Timber.INSTANCE.d("pmp3 --> onScanResult -> " + scanResult.getDevice().getName() + " - " + scanResult.getDevice().getAddress(), new Object[0]);
                    this.scanResultMap.put(scanResult.getDevice().getAddress(), scanResult);
                    String pmp3PairedDeviceId = PersistentPreferences.INSTANCE.getPmp3PairedDeviceId();
                    Timber.INSTANCE.d("pmp3 --> paired device with serial: " + pmp3PairedDeviceId, new Object[0]);
                    if (checkIfThisDeviceWasConnectedInThePast(scanResult, pmp3PairedDeviceId)) {
                        this.mSelectedVehicle = scanResult;
                        this.mAutoConnect = true;
                        stopDiscovery();
                    }
                }
            }
        }
    }

    @Override // com.hella.pmp3lib.BLE.Interfaces.BLEScanCallback
    public void onScanStop() {
        Timber.INSTANCE.d("pmp3 --> onScanStop with result size = " + this.scanResultMap.size() + " and autoConnect = " + this.mAutoConnect, new Object[0]);
        EventBus eventBus = EventBus.getDefault();
        HashMap<String, ScanResult> map = this.scanResultMap;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, ScanResult>> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().getValue());
        }
        eventBus.post(new ConnectionEvent.Pmp3.OnVehicleFound(arrayList));
        this.status = Status.IDLE;
        if (this.mAutoConnect) {
            this.connectionHandler.postDelayed(new Runnable() { // from class: com.piaggio.bike.data.vehicle.PMP3DashboardConnector$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PMP3DashboardConnector.onScanStop$lambda$1(this.f$0);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScanStop$lambda$1(PMP3DashboardConnector pMP3DashboardConnector) {
        pMP3DashboardConnector.connect(0, pMP3DashboardConnector.mDbcFilename, pMP3DashboardConnector.mVehicleSerial, CONNECTION_TICK_RATE);
    }

    private final void scanDevices(boolean autoConnect) {
        Timber.INSTANCE.d("pmp3 --> scanDevices start...", new Object[0]);
        if (this.status == Status.SCANNING) {
            BLE.stopLeScanning();
        }
        this.status = Status.SCANNING;
        this.mAutoConnect = autoConnect;
        this.mSelectedVehicle = null;
        this.scanResultMap.clear();
        BLE.scanLeDevice();
    }

    private final boolean checkIfThisDeviceWasConnectedInThePast(ScanResult result, String pairedID) {
        return Intrinsics.areEqual(result.getDevice().getAddress(), pairedID);
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setBluetoothDeviceAddress(String bluetoothDeviceAddress) {
        Intrinsics.checkNotNullParameter(bluetoothDeviceAddress, "bluetoothDeviceAddress");
        PersistentPreferences.INSTANCE.setPmp3PairedDeviceId(bluetoothDeviceAddress);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r5.equals(com.hella.pmp3lib.BLE.Interfaces.ConnectionStateCallback.Connected) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0095, code lost:
    
        if (r5.equals(com.hella.pmp3lib.BLE.Interfaces.ConnectionStateCallback.Paired) == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0098, code lost:
    
        onConnected();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.hella.pmp3lib.BLE.Interfaces.ConnectionStateCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void notifyState(String state) {
        Timber.INSTANCE.d("pmp3 --> notifyState -> " + state, new Object[0]);
        this.mState = state;
        if (state != null) {
            switch (state.hashCode()) {
                case -2103503172:
                    if (state.equals(BLE.Interfaces.ConnectionStateCallback.Authenticating)) {
                        onAuthenticating();
                    }
                    break;
                case -1911812839:
                    break;
                case -1903165921:
                    if (state.equals(BLE.Interfaces.ConnectionStateCallback.ConnectionTimeout)) {
                        onConnectionTimeout();
                    }
                    break;
                case -1756173370:
                    if (state.equals(BLE.Interfaces.ConnectionStateCallback.AuthenticationFail)) {
                        onAuthenticationFail();
                    }
                    break;
                case -1391454279:
                    if (state.equals(BLE.Interfaces.ConnectionStateCallback.AuthenticationTimeout)) {
                        onAuthenticationTimeout();
                    }
                    break;
                case -1217068453:
                    if (state.equals(BLE.Interfaces.ConnectionStateCallback.Disconnected)) {
                        if (!this.isAuthenticating) {
                            this.isAlreadyConnecting = false;
                            onDisconnected();
                        }
                    }
                    break;
                case 284575894:
                    if (state.equals(BLE.Interfaces.ConnectionStateCallback.Connecting)) {
                        onConnecting();
                    }
                    break;
                case 1424757481:
                    break;
                case 1679661313:
                    if (state.equals(BLE.Interfaces.ConnectionStateCallback.AlreadyConnected)) {
                        onAlreadyConnected();
                    }
                    break;
                case 2039338841:
                    if (state.equals(BLE.Interfaces.ConnectionStateCallback.DeviceReady)) {
                        onDeviceReady();
                    }
                    break;
            }
            return;
        }
        Timber.INSTANCE.w("Unhandled state " + state, new Object[0]);
    }

    private final void onConnecting() {
        Timber.INSTANCE.d("pmp3 --> onConnecting", new Object[0]);
        this.status = Status.CONNECTING;
        this.isAlreadyConnecting = true;
        EventBus.getDefault().post(new ConnectionEvent.OnConnecting());
    }

    private final void onConnected() {
        BluetoothDevice device;
        String address;
        Timber.INSTANCE.d("pmp3 --> onConnected", new Object[0]);
        this.status = Status.CONNECTED;
        this.isAlreadyConnecting = false;
        this.isAuthenticating = false;
        this.authenticationCounter = 0;
        this.authenticationFailureCounter = 0;
        this.disconnectByUser = false;
        this.reconnectionAttempts = 0;
        ScanResult scanResult = this.mSelectedVehicle;
        if (scanResult == null || (device = scanResult.getDevice()) == null || (address = device.getAddress()) == null) {
            throw new IllegalStateException("Vehicle serial cannot be null!");
        }
        EventBus.getDefault().post(new ConnectionEvent.Pmp3.OnConnected(address));
    }

    private final void onDeviceReady() {
        Timber.INSTANCE.d("pmp3 --> onDeviceReady", new Object[0]);
        this.status = Status.DEVICE_READY;
        this.isAlreadyConnecting = false;
        tryToRegisterForRuntimeData();
    }

    private final void onDisconnected() {
        int i;
        BLE.isConnected = false;
        Timber.INSTANCE.d("pmp3 --> onDisconnected (byUser: " + this.disconnectByUser + ")...", new Object[0]);
        if (!this.isAlreadyConnecting) {
            this.status = Status.IDLE;
            this.authenticationCounter = 0;
            this.mBle.initiateDisconnect();
            this.isKeyOn = false;
            this.runtimeCallbackRegistered = false;
            this.previousReceivedTime = 0L;
            this.isFirstIgnitionEvent = false;
            EventBus.getDefault().post(new ConnectionEvent.Pmp3.OnDisconnected());
            stopDiscovery();
            if (this.disconnectByUser || (i = this.reconnectionAttempts) >= 3) {
                Timber.INSTANCE.d("pmp3 --> ... skipped reconnection (by user or max attempts reached)", new Object[0]);
                this.reconnectionAttempts = 0;
                return;
            } else {
                if (i <= 0 || i >= 3) {
                    return;
                }
                this.connectionHandler.removeCallbacksAndMessages(null);
                this.connectionHandler.postDelayed(new Runnable() { // from class: com.piaggio.bike.data.vehicle.PMP3DashboardConnector$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        PMP3DashboardConnector.onDisconnected$lambda$0(this.f$0);
                    }
                }, RETRY_CONNECTION_AFTER_MILLIS);
                return;
            }
        }
        Timber.INSTANCE.w("pmp3 --> ... skipped because of isAlreadyConnecting " + this.isAlreadyConnecting, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDisconnected$lambda$0(PMP3DashboardConnector pMP3DashboardConnector) {
        Timber.INSTANCE.d("Retry connection after 3000 millis", new Object[0]);
        pMP3DashboardConnector.reconnect();
    }

    private final void onConnectionTimeout() {
        Timber.INSTANCE.d("pmp3 --> onConnectionTimeout", new Object[0]);
        this.authenticationCounter = 0;
        this.isAlreadyConnecting = false;
        onDisconnected();
    }

    private final void onAuthenticationTimeout() {
        Timber.INSTANCE.d("pmp3 --> onAuthenticationTimeout with counter = " + this.authenticationCounter, new Object[0]);
        this.isAuthenticating = false;
        this.authenticationCounter = 0;
        this.isAlreadyConnecting = false;
        onDisconnected();
    }

    private final boolean checkAuthenticationFailedCount() {
        return this.authenticationFailureCounter >= 6;
    }

    private final void onAuthenticationFail() {
        Timber.INSTANCE.d("pmp3 --> onAuthenticationFail", new Object[0]);
        this.isAuthenticating = false;
        this.authenticationCounter = 0;
        this.isAlreadyConnecting = false;
        this.authenticationFailureCounter++;
        if (checkAuthenticationFailedCount()) {
            Timber.INSTANCE.d("pmp3 --> stop retry because of too many authentication failures", new Object[0]);
            this.authenticationFailureCounter = 0;
            EventBus.getDefault().post(new ConnectionEvent.Pmp3.OnExcessiveAuthenticationFailures());
            return;
        }
        onDisconnected();
    }

    private final void onAlreadyConnected() {
        Timber.INSTANCE.d("pmp3 --> onAlreadyConnect", new Object[0]);
        this.isAuthenticating = false;
        this.isAlreadyConnecting = false;
        this.mBle.initiateDisconnect();
        BLE.isConnected = false;
    }

    private final void onAuthenticating() {
        Timber.INSTANCE.d("pmp3 --> onAuthenticating", new Object[0]);
        this.status = Status.AUTHENTICATING;
        this.isAuthenticating = true;
        int i = this.authenticationCounter + 1;
        this.authenticationCounter = i;
        if (i >= 6) {
            this.isAlreadyConnecting = false;
            onDisconnected();
        }
    }

    @Override // com.hella.pmp3lib.BLE.Interfaces.BLEOperationCallback
    public void eventUpdate(int eventID, boolean success, String data) {
        Timber.INSTANCE.d("eventUpdate -> eventID: " + eventID + ", success: " + success, new Object[0]);
        if (eventID == 201) {
            if (this.isFirstIgnitionEvent) {
                this.isFirstIgnitionEvent = false;
            } else {
                onIgnitionStatusChange(success);
            }
        }
    }

    private final void onIgnitionStatusChange(boolean ignitionOn) {
        VehicleModel associatedVehicleModel;
        Timber.INSTANCE.d("--> onIgnitionStatusChange: " + ignitionOn, new Object[0]);
        if (ignitionOn) {
            this.isKeyOn = true;
            tryToRegisterForRuntimeData();
            this.previousIgnitionState = true;
            return;
        }
        this.isKeyOn = false;
        this.previousReceivedTime = 0L;
        cancel();
        EventBus.getDefault().post(new ConnectionEvent.Pmp3.OnIgnitionStatusChanged(false));
        if (this.previousIgnitionState) {
            if (!Intrinsics.areEqual(this.modelId, "mp3_500_e5") && !Intrinsics.areEqual(this.modelId, "mp3_400_e5") && (associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel()) != null && associatedVehicleModel.enableFollowMe() && PersistentPreferences.INSTANCE.getFollowMeEnabled()) {
                this.mBleOperation.triggerEvent(102, String.valueOf(this.ACTION_FOLLOW_ME_SIGNAL_DURATION_SECONDS));
            }
            this.previousIgnitionState = false;
        }
    }

    @Override // com.hella.pmp3lib.BLE.Interfaces.BLEOperationCallback
    public void paramUpdate(int paramDataType, int paramID, String data) {
        if (data == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (paramDataType == 2) {
            byte[] bArrHexStringToByteArray = XRStringKt.hexStringToByteArray(data);
            byte[] bArrCopyOf = Arrays.copyOf(bArrHexStringToByteArray, bArrHexStringToByteArray.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            Timber.INSTANCE.d(CollectionsKt.joinToString$default(UByteArray.m1442boximpl(UByteArray.m1444constructorimpl(bArrCopyOf)), ", ", "[", "]", 0, null, null, 56, null), new Object[0]);
            return;
        }
        if (paramDataType != 1) {
            if (paramDataType == 155) {
                Timber.INSTANCE.i("paramUpdate -> paramDataType: " + paramDataType + ", paramID: " + paramID + ", data: " + data, new Object[0]);
                if (paramID == 0) {
                    byte[] bArrHexStringToByteArray2 = XRStringKt.hexStringToByteArray(data);
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrHexStringToByteArray2, bArrHexStringToByteArray2.length);
                    Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
                    byte[] bArrM1444constructorimpl = UByteArray.m1444constructorimpl(bArrCopyOf2);
                    DataListener dataListener = this.listener;
                    if (dataListener != null) {
                        dataListener.mo955onCustomDataReceivedGBYM_sE(bArrM1444constructorimpl);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (paramID == 0) {
            byte[] bArrHexStringToByteArray3 = XRStringKt.hexStringToByteArray(data);
            byte[] bArrCopyOf3 = Arrays.copyOf(bArrHexStringToByteArray3, bArrHexStringToByteArray3.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf3, "copyOf(...)");
            byte[] bArrM1444constructorimpl2 = UByteArray.m1444constructorimpl(bArrCopyOf3);
            if (this.previousReceivedTime == 0 && this.isKeyOn) {
                Timber.INSTANCE.v("onDataReceived first", new Object[0]);
                this.previousReceivedTime = jCurrentTimeMillis;
                cancel();
                EventBus.getDefault().post(new ConnectionEvent.Pmp3.OnIgnitionStatusChanged(true));
            } else {
                Timber.INSTANCE.v("onDataReceived with delta " + (jCurrentTimeMillis - this.previousReceivedTime), new Object[0]);
            }
            if (this.isKeyOn) {
                this.previousReceivedTime = jCurrentTimeMillis;
                cancel();
            }
            DataListener dataListener2 = this.listener;
            if (dataListener2 != null) {
                dataListener2.mo956onDataReceivedGBYM_sE(bArrM1444constructorimpl2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryToRegisterForRuntimeData() {
        Timber.INSTANCE.d("--> tryToRegisterForRuntimeData...", new Object[0]);
        if (!Intrinsics.areEqual(this.mState, BLE.Interfaces.ConnectionStateCallback.DeviceReady) || !BLE.ignitionState) {
            Timber.INSTANCE.d("... skip (cause state: " + this.mState + " - ignition: " + BLE.ignitionState, new Object[0]);
            return;
        }
        if (!this.runtimeCallbackRegistered) {
            Timber.INSTANCE.d("... first attempt: OK", new Object[0]);
            this.connectionHandler.postDelayed(new Runnable() { // from class: com.piaggio.bike.data.vehicle.PMP3DashboardConnector$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    PMP3DashboardConnector.tryToRegisterForRuntimeData$lambda$0(this.f$0);
                }
            }, 1000L);
        } else {
            Timber.INSTANCE.d("... alreadyRegistered", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tryToRegisterForRuntimeData$lambda$0(PMP3DashboardConnector pMP3DashboardConnector) throws Throwable {
        pMP3DashboardConnector.runtimeCallbackRegistered = true;
        pMP3DashboardConnector.mBleOperation.registerForRuntimeData(pMP3DashboardConnector.mDbcFilename + ".dbc", CONNECTION_TICK_RATE, PiaggioApplication.INSTANCE.getInstance());
        pMP3DashboardConnector.runtimeDataCountDownTimer.cancel();
        pMP3DashboardConnector.runtimeDataCountDownTimer.start();
    }

    private final CountDownTimer newDiscoveryCountDownTimer() {
        return new CountDownTimer() { // from class: com.piaggio.bike.data.vehicle.PMP3DashboardConnector.newDiscoveryCountDownTimer.1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            {
                super(10000L, 10000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Timber.INSTANCE.i("pmp3 --> stopScanning after 10000 millis", new Object[0]);
                PMP3DashboardConnector.this.stopDiscovery();
                EventBus.getDefault().post(new ConnectionEvent.Pmp3.OnDisconnected());
                PMP3DashboardConnector.this.startDiscoveryCountDownTimer = null;
            }
        };
    }

    private final void startDiscoveryCountDownTimer() {
        if (this.startDiscoveryCountDownTimer != null) {
            stopDiscoveryCountdownTimer();
        }
        CountDownTimer countDownTimerNewDiscoveryCountDownTimer = newDiscoveryCountDownTimer();
        this.startDiscoveryCountDownTimer = countDownTimerNewDiscoveryCountDownTimer;
        if (countDownTimerNewDiscoveryCountDownTimer != null) {
            countDownTimerNewDiscoveryCountDownTimer.start();
        }
    }

    private final void stopDiscoveryCountdownTimer() {
        CountDownTimer countDownTimer = this.startDiscoveryCountDownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.startDiscoveryCountDownTimer = null;
    }
}
