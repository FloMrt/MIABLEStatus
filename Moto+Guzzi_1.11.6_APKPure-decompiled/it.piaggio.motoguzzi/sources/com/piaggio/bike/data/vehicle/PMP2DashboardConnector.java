package com.piaggio.bike.data.vehicle;

import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import com.dquid.dquidpmp2.btrouter.BTRouter;
import com.dquid.dquidpmp2.btrouter.command.BTRouterCommand;
import com.dquid.dquidpmp2.btrouter.commandreply.BTRouterCommandReply;
import com.dquid.dquidpmp2.btrouter.commandreply.GetDevicesListReply;
import com.dquid.dquidpmp2.btrouter.commandreply.ReadAssociatedDeviceTableRowReply;
import com.dquid.dquidpmp2.btrouter.commandreply.ReadSwVersionReply;
import com.dquid.dquidpmp2.btrouter.event.BluetoothStatus;
import com.dquid.dquidpmp2.btrouter.event.DeviceAssociationEnd;
import com.dquid.dquidpmp2.btrouter.event.DeviceConnected;
import com.dquid.dquidpmp2.btrouter.event.DeviceDisconnected;
import com.dquid.dquidpmp2.btrouter.event.InquiryEnd;
import com.dquid.dquidpmp2.btrouter.event.InquiryEntry;
import com.dquid.dquidpmp2.core.DQPMP2Manager;
import com.dquid.dquidpmp2.core.PMP2;
import com.dquid.dquidpmp2.interfaces.DQPMP2ManagerListener;
import com.dquid.dquidpmp2.interfaces.PMP2Listener;
import com.dquid.sdk.core.DQData;
import com.dquid.sdk.core.DQProperty;
import com.dquid.sdk.utils.DQLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.piaggio.bike.connection.event.AssociationEvent;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.connection.event.InquiryEvent;
import com.piaggio.bike.connection.event.ReplyEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.database.entities.Vehicle;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import timber.log.Timber;

/* JADX INFO: compiled from: PMP2DashboardConnector.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 |2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002|}B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u000fH\u0016J\b\u0010)\u001a\u00020&H\u0016J\u0010\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020\u000fH\u0016J\u0010\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020.H\u0016J(\u0010/\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u0013H\u0016J\b\u00102\u001a\u00020&H\u0016J\u0010\u00103\u001a\u00020&2\u0006\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u00020&H\u0016J\b\u00107\u001a\u00020&H\u0016J\u0010\u00108\u001a\u00020&2\u0006\u00109\u001a\u00020\u0018H\u0016J\b\u0010:\u001a\u00020&H\u0016J\b\u0010;\u001a\u00020&H\u0016J\u0010\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u00020\u0011H\u0016J\u0010\u0010>\u001a\u00020&2\u0006\u0010=\u001a\u00020\u0011H\u0016J \u0010?\u001a\u00020&2\u0006\u0010@\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u00112\u0006\u0010B\u001a\u00020\u0011H\u0016J \u0010C\u001a\u00020&2\u0006\u0010=\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u00112\u0006\u0010B\u001a\u00020\u0011H\u0016J\u0010\u0010D\u001a\u00020&2\u0006\u0010E\u001a\u00020\u0011H\u0016J \u0010F\u001a\u00020\u00182\u0006\u0010G\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u00112\u0006\u0010I\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020&2\u0006\u0010I\u001a\u00020JH\u0016J\u0010\u0010L\u001a\u00020&2\u0006\u0010L\u001a\u00020MH\u0016J$\u0010N\u001a\u00020&2\u0006\u0010E\u001a\u00020\u00112\b\u0010I\u001a\u0004\u0018\u00010J2\b\u0010O\u001a\u0004\u0018\u00010JH\u0016J\b\u0010P\u001a\u00020&H\u0016J\b\u0010Q\u001a\u00020&H\u0002J\b\u0010R\u001a\u00020&H\u0002J\u001e\u0010S\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020\u00112\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010T\u001a\u00020&H\u0002J\u0010\u0010U\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0014\u0010V\u001a\u00020&2\n\u0010W\u001a\u00060Xj\u0002`YH\u0016J\b\u0010Z\u001a\u00020&H\u0016J\b\u0010[\u001a\u00020&H\u0016J\b\u0010\\\u001a\u00020&H\u0016J\u0010\u0010V\u001a\u00020&2\u0006\u0010]\u001a\u00020\u000fH\u0016J\"\u0010^\u001a\u00020&2\u0018\u0010_\u001a\u0014\u0012\u0004\u0012\u00020a\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0b0`H\u0016J\u0010\u0010d\u001a\u00020&2\u0006\u0010e\u001a\u00020fH\u0016J\u0010\u0010g\u001a\u00020&2\u0006\u0010h\u001a\u00020iH\u0016J\u0010\u0010j\u001a\u00020&2\u0006\u0010@\u001a\u00020kH\u0016J\u0010\u0010l\u001a\u00020&2\u0006\u0010m\u001a\u00020nH\u0016J\u0010\u0010o\u001a\u00020&2\u0006\u0010p\u001a\u00020qH\u0016J\u0010\u0010r\u001a\u00020&2\u0006\u0010s\u001a\u00020tH\u0016J\u0010\u0010u\u001a\u00020&2\u0006\u0010v\u001a\u00020wH\u0016J\u0010\u0010x\u001a\u00020&2\u0006\u0010y\u001a\u00020\u0015H\u0016J\b\u0010z\u001a\u00020&H\u0002J\u0010\u0010{\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0011H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u0018X\u0096\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001e\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006~"}, d2 = {"Lcom/piaggio/bike/data/vehicle/PMP2DashboardConnector;", "Lcom/piaggio/bike/data/vehicle/IDashboardConnector;", "Lcom/dquid/dquidpmp2/interfaces/DQPMP2ManagerListener;", "Lcom/dquid/dquidpmp2/interfaces/PMP2Listener;", "<init>", "()V", "pmp2", "Lcom/dquid/dquidpmp2/core/PMP2;", "mConnectionTimer", "Landroid/os/CountDownTimer;", "retryConnectionTimer", "startDiscoveryCountDownTimer", "mConnectionState", "Lcom/piaggio/bike/data/vehicle/IDashboardConnector$ConnectionState;", "mConnectingSerial", "", "mImportedDbcRawResourceId", "", "previousReceivedTime", "", "lastBluetoothStatus", "Lcom/dquid/dquidpmp2/btrouter/event/BluetoothStatus;", "mRefreshTickRate", "isConnected", "", "()Z", "ignitionOn", "getIgnitionOn", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "isPauseReading", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/data/vehicle/PMP2DashboardConnector$DataListener;", "getListener$app_motoguzziRelease", "()Lcom/piaggio/bike/data/vehicle/PMP2DashboardConnector$DataListener;", "setListener$app_motoguzziRelease", "(Lcom/piaggio/bike/data/vehicle/PMP2DashboardConnector$DataListener;)V", "startDiscovery", "", "dbcRawResourceId", VehicleService.EXTRA_DBC_FILENAME, "stopDiscovery", "setBluetoothDeviceAddress", "bluetoothDeviceAddress", "setConnectionLooper", "looper", "Landroid/os/Looper;", "connect", "vehicleSerial", "connectionTickRate", "disconnect", "deleteAndDisconnectVehicle", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "pauseReading", "resumeReading", "setConfigurationMode", "isConfigurationMode", "startInquiry", "stopInquiry", "readPmp2TableRow", "associatedTableRow", "unpair", "pair", "inquiryEntry", "currentRole", "currentDriver", "editAssociation", "getDevicesList", "type", "setPMP2CustomCanMessage", "id", "dlc", "payload", "", "setPMP2CustomMessage", "action", "Lcom/piaggio/bike/data/vehicle/IDashboardConnector$Action;", "sendCommand", "extra", "startLiveTracking", "internalStartDiscovery", "internalStopDiscovery", "internalConnect", "internalDisconnect", "onNewPMP2Discovered", "onErrorOccurred", "error", "Ljava/lang/Error;", "Lkotlin/Error;", "onConnection", "onDisconnection", "onConnectionFailed", "s", "onDataReceived", "properties", "", "Lcom/dquid/sdk/core/DQProperty;", "", "Lcom/dquid/sdk/core/DQData;", "onCommandReplyMessageReceived", "btRouterCommandReply", "Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "onReplyTimeoutFiredForCommand", "btRouterCommand", "Lcom/dquid/dquidpmp2/btrouter/command/BTRouterCommand;", "onInquiryEntry", "Lcom/dquid/dquidpmp2/btrouter/event/InquiryEntry;", "onInquiryEnd", "inquiryEnd", "Lcom/dquid/dquidpmp2/btrouter/event/InquiryEnd;", "onDeviceConnected", "deviceConnected", "Lcom/dquid/dquidpmp2/btrouter/event/DeviceConnected;", "onDeviceDisconnected", "deviceDisconnected", "Lcom/dquid/dquidpmp2/btrouter/event/DeviceDisconnected;", "onDeviceAssociationEnd", "deviceAssociationEnd", "Lcom/dquid/dquidpmp2/btrouter/event/DeviceAssociationEnd;", "onBluetoothStatus", "bluetoothStatus", "notifyConnectionAlive", "importDbc", "Companion", "DataListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PMP2DashboardConnector implements IDashboardConnector, DQPMP2ManagerListener, PMP2Listener {
    private static final int COMMUNICATION_TIMEOUT = 30000;
    private static final long CONNECTION_TIMEOUT = 3000;
    private static final long RETRY_CONNECTION_AFTER_MILLIS = 3000;
    private static final long START_DISCOVERY_COUNT_DOWN_TIME = 10000;
    private final Boolean ignitionOn;
    private boolean isPauseReading;
    private BluetoothStatus lastBluetoothStatus;
    private DataListener listener;
    private String mConnectingSerial;
    private IDashboardConnector.ConnectionState mConnectionState;
    private final CountDownTimer mConnectionTimer;
    private int mImportedDbcRawResourceId = -1;
    private long mRefreshTickRate = 250;
    private PMP2 pmp2;
    private long previousReceivedTime;
    private CountDownTimer retryConnectionTimer;
    private final CountDownTimer startDiscoveryCountDownTimer;

    /* JADX INFO: compiled from: PMP2DashboardConnector.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/vehicle/PMP2DashboardConnector$DataListener;", "", "onDataReceived", "", "pmp2", "Lcom/dquid/dquidpmp2/core/PMP2;", "properties", "", "Lcom/dquid/sdk/core/DQProperty;", "", "Lcom/dquid/sdk/core/DQData;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface DataListener {
        void onDataReceived(PMP2 pmp2, Map<DQProperty, ? extends List<? extends DQData>> properties);
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void action(IDashboardConnector.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void sendCommand(int type, byte[] payload, byte[] extra) {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setBluetoothDeviceAddress(String bluetoothDeviceAddress) {
        Intrinsics.checkNotNullParameter(bluetoothDeviceAddress, "bluetoothDeviceAddress");
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setConnectionLooper(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void startLiveTracking() {
    }

    public PMP2DashboardConnector() {
        Timber.INSTANCE.d("init", new Object[0]);
        this.mConnectionState = IDashboardConnector.ConnectionState.DISCONNECTED;
        this.previousReceivedTime = 0L;
        DQPMP2Manager.getInstance().addListener(this);
        DQLog.setLogLevel(Integer.MAX_VALUE);
        this.mConnectionTimer = new CountDownTimer() { // from class: com.piaggio.bike.data.vehicle.PMP2DashboardConnector.1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            {
                super(3000L, 3000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Timber.INSTANCE.e("connection countdown timeout 3000", new Object[0]);
                PMP2DashboardConnector.this.disconnect();
                PMP2DashboardConnector.internalConnect$default(PMP2DashboardConnector.this, 0, null, 3, null);
            }
        };
        this.retryConnectionTimer = new CountDownTimer() { // from class: com.piaggio.bike.data.vehicle.PMP2DashboardConnector.2
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            {
                super(5000L, 5000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Timber.INSTANCE.e("connection countdown timeout 3000", new Object[0]);
                PMP2DashboardConnector.this.internalDisconnect();
                PMP2DashboardConnector.internalConnect$default(PMP2DashboardConnector.this, 0, null, 3, null);
            }
        };
        this.startDiscoveryCountDownTimer = new CountDownTimer() { // from class: com.piaggio.bike.data.vehicle.PMP2DashboardConnector.3
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
            }

            {
                super(10000L, 10000L);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                Timber.INSTANCE.i("pmp2 --> stopScanning after 10000 millis", new Object[0]);
                PMP2DashboardConnector.this.stopDiscovery();
                EventBus.getDefault().post(new ConnectionEvent.Pmp2.OnDisconnected(PMP2DashboardConnector.this.pmp2));
            }
        };
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    /* JADX INFO: renamed from: isConnected */
    public boolean getIsConnected() {
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            return pmp2.isConnected();
        }
        return false;
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public Boolean getIgnitionOn() {
        return this.ignitionOn;
    }

    /* JADX INFO: renamed from: getListener$app_motoguzziRelease, reason: from getter */
    public final DataListener getListener() {
        return this.listener;
    }

    public final void setListener$app_motoguzziRelease(DataListener dataListener) {
        this.listener = dataListener;
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void startDiscovery(int dbcRawResourceId, String dbcFilename) {
        Intrinsics.checkNotNullParameter(dbcFilename, "dbcFilename");
        Timber.INSTANCE.d("startDiscovery", new Object[0]);
        importDbc(dbcRawResourceId);
        internalStartDiscovery();
        this.startDiscoveryCountDownTimer.cancel();
        this.startDiscoveryCountDownTimer.start();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void stopDiscovery() {
        Timber.INSTANCE.d("stopDiscovery", new Object[0]);
        internalStopDiscovery();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void connect(int dbcRawResourceId, String dbcFilename, String vehicleSerial, long connectionTickRate) {
        Intrinsics.checkNotNullParameter(dbcFilename, "dbcFilename");
        Intrinsics.checkNotNullParameter(vehicleSerial, "vehicleSerial");
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel != null && associatedVehicleModel.supportsHighRate()) {
            connectionTickRate = 100;
        }
        this.mRefreshTickRate = connectionTickRate;
        internalConnect(dbcRawResourceId, vehicleSerial);
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void disconnect() {
        Timber.INSTANCE.d("disconnect", new Object[0]);
        PMP2 pmp2 = this.pmp2;
        internalDisconnect();
        EventBus.getDefault().post(new ConnectionEvent.Pmp2.OnDisconnected(pmp2));
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void deleteAndDisconnectVehicle(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Timber.INSTANCE.d("PMP2: delete and disconnect vehicle", new Object[0]);
        PMP2 pmp2 = this.pmp2;
        internalDisconnect();
        this.mConnectingSerial = null;
        EventBus.getDefault().post(new ConnectionEvent.Pmp2.OnDisconnected(pmp2));
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void pauseReading() {
        if (getIsConnected()) {
            Timber.INSTANCE.d("pauseReading", new Object[0]);
            this.isPauseReading = true;
            this.mConnectionTimer.cancel();
            this.startDiscoveryCountDownTimer.cancel();
            PMP2 pmp2 = this.pmp2;
            if (pmp2 != null) {
                pmp2.unsubscribeFromAllProperties();
            }
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void resumeReading() {
        if (getIsConnected()) {
            Timber.INSTANCE.d("resumeReading", new Object[0]);
            this.isPauseReading = false;
            PMP2 pmp2 = this.pmp2;
            if (pmp2 != null) {
                pmp2.subscribeToAllProperties((int) this.mRefreshTickRate);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.piaggio.bike.data.vehicle.PMP2DashboardConnector$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PMP2DashboardConnector.resumeReading$lambda$0(this.f$0);
                }
            }, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resumeReading$lambda$0(PMP2DashboardConnector pMP2DashboardConnector) {
        pMP2DashboardConnector.mConnectionTimer.start();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setConfigurationMode(boolean isConfigurationMode) {
        int i = 0;
        if (isConfigurationMode) {
            Timber.INSTANCE.d("setBluetoothMode: CONFIGURATION", new Object[0]);
            i = 1;
        } else {
            Timber.INSTANCE.d("setBluetoothMode: OPERATIONAL", new Object[0]);
        }
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.setBluetoothMode(i);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void startInquiry() {
        Timber.INSTANCE.d("startInquiry", new Object[0]);
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.inquiry();
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void stopInquiry() {
        Timber.INSTANCE.d("stopInquiry", new Object[0]);
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.abortInquiry();
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void readPmp2TableRow(int associatedTableRow) {
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.readAssociatedDevicesTableRow(associatedTableRow);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void unpair(int associatedTableRow) {
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.deleteAssociatedDeviceWithTableRow(associatedTableRow);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void pair(int inquiryEntry, int currentRole, int currentDriver) {
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.associateWithDevice(inquiryEntry, currentRole, currentDriver, 0);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void editAssociation(int associatedTableRow, int currentRole, int currentDriver) {
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.modifyAssociatedDeviceWithTableRow(associatedTableRow, associatedTableRow, currentRole, currentDriver, 0);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void getDevicesList(int type) {
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.getDevicesList(type);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public boolean setPMP2CustomCanMessage(int id, int dlc, byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            return pmp2.setPMP2CustomCanMessage(id, dlc, payload);
        }
        return false;
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setPMP2CustomMessage(byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.setPMP2CustomMessage(payload, payload.length);
        }
    }

    private final void internalStartDiscovery() {
        DQPMP2Manager.getInstance().startSearchingPMP2();
        this.mConnectionState = IDashboardConnector.ConnectionState.DISCOVERING;
    }

    private final void internalStopDiscovery() {
        this.startDiscoveryCountDownTimer.cancel();
        DQPMP2Manager.getInstance().stopSearchingPMP2();
    }

    static /* synthetic */ void internalConnect$default(PMP2DashboardConnector pMP2DashboardConnector, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = pMP2DashboardConnector.mImportedDbcRawResourceId;
        }
        if ((i2 & 2) != 0) {
            str = pMP2DashboardConnector.mConnectingSerial;
        }
        pMP2DashboardConnector.internalConnect(i, str);
    }

    private final void internalConnect(int dbcRawResourceId, String vehicleSerial) {
        Timber.INSTANCE.d("connect: actual status: " + this.mConnectionState, new Object[0]);
        this.mConnectingSerial = vehicleSerial;
        if (vehicleSerial == null) {
            Timber.INSTANCE.d("cannot connect: mConnectingSerial is null", new Object[0]);
            return;
        }
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            if (pmp2.isConnected()) {
                Timber.INSTANCE.w("already connected!", new Object[0]);
                EventBus.getDefault().post(new ConnectionEvent.Pmp2.OnConnected(pmp2));
                return;
            } else {
                if (this.mConnectionState == IDashboardConnector.ConnectionState.DISCOVERED) {
                    Timber.INSTANCE.d("connecting", new Object[0]);
                    this.startDiscoveryCountDownTimer.cancel();
                    this.previousReceivedTime = 0L;
                    pmp2.addListener(this);
                    pmp2.connect();
                    this.mConnectionState = IDashboardConnector.ConnectionState.CONNECTING;
                    EventBus.getDefault().post(new ConnectionEvent.OnConnecting());
                    return;
                }
                Timber.INSTANCE.w("already connecting...", new Object[0]);
                return;
            }
        }
        Timber.INSTANCE.d("cannot connect directly: pmp2 is null. Start discover...", new Object[0]);
        startDiscovery(dbcRawResourceId, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void internalDisconnect() {
        Timber.INSTANCE.d("internalDisconnect", new Object[0]);
        this.mConnectionTimer.cancel();
        this.startDiscoveryCountDownTimer.cancel();
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.unsubscribeFromAllProperties();
        }
        PMP2 pmp3 = this.pmp2;
        if (pmp3 != null) {
            pmp3.disconnect();
        }
        this.isPauseReading = false;
        this.mConnectionState = IDashboardConnector.ConnectionState.DISCONNECTED;
        this.pmp2 = null;
        this.previousReceivedTime = 0L;
    }

    @Override // com.dquid.dquidpmp2.interfaces.DQPMP2ManagerListener
    public void onNewPMP2Discovered(PMP2 pmp2) {
        Intrinsics.checkNotNullParameter(pmp2, "pmp2");
        Timber.INSTANCE.d("onNewPMP2Discovered: " + pmp2.getName() + " | Serial: " + pmp2.getSerial() + " | connectingSerial: " + this.mConnectingSerial, new Object[0]);
        if (Intrinsics.areEqual(pmp2.getSerial(), this.mConnectingSerial) || this.mConnectingSerial == null) {
            this.pmp2 = pmp2;
            this.mConnectionState = IDashboardConnector.ConnectionState.DISCOVERED;
            EventBus.getDefault().post(new ConnectionEvent.Pmp2.OnVehicleFound(pmp2));
            internalStopDiscovery();
            if (this.mImportedDbcRawResourceId == -1 || this.mConnectingSerial == null) {
                return;
            }
            internalConnect$default(this, 0, null, 3, null);
            return;
        }
        internalStopDiscovery();
    }

    @Override // com.dquid.dquidpmp2.interfaces.DQPMP2ManagerListener
    public void onErrorOccurred(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Timber.INSTANCE.d("onErrorOccurred: " + error.getMessage(), new Object[0]);
        EventBus.getDefault().post(new ConnectionEvent.Pmp2.OnDiscoveryError());
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onConnection() {
        Timber.INSTANCE.d("connected", new Object[0]);
        CountDownTimer countDownTimer = this.retryConnectionTimer;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            pmp2.readSwVersion();
            pmp2.setCommunicationTimout(COMMUNICATION_TIMEOUT);
            pmp2.subscribeToAllProperties((int) this.mRefreshTickRate);
            return;
        }
        Timber.INSTANCE.w("onConnection: pmp2 is null", new Object[0]);
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onDisconnection() {
        Timber.INSTANCE.w("onDisconnection", new Object[0]);
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onConnectionFailed() {
        Timber.INSTANCE.e("onConnectionFailed", new Object[0]);
        EventBus.getDefault().post(new ConnectionEvent.Pmp2.OnConnectionError(this.pmp2));
        internalDisconnect();
        internalConnect$default(this, 0, null, 3, null);
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onErrorOccurred(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Timber.INSTANCE.e("onErrorOccurred: " + s, new Object[0]);
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onDataReceived(Map<DQProperty, ? extends List<? extends DQData>> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        notifyConnectionAlive();
        CountDownTimer countDownTimer = this.retryConnectionTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PMP2 pmp2 = this.pmp2;
        if (pmp2 != null) {
            if (this.previousReceivedTime == 0) {
                this.previousReceivedTime = jCurrentTimeMillis;
                this.mConnectionState = IDashboardConnector.ConnectionState.CONNECTED;
                EventBus.getDefault().post(new ConnectionEvent.Pmp2.OnConnected(pmp2));
                this.mConnectionTimer.start();
            } else {
                Timber.INSTANCE.v("onDataReceived with delta " + (jCurrentTimeMillis - this.previousReceivedTime), new Object[0]);
                DataListener dataListener = this.listener;
                if (dataListener != null) {
                    dataListener.onDataReceived(pmp2, properties);
                }
            }
            this.previousReceivedTime = jCurrentTimeMillis;
            return;
        }
        Timber.INSTANCE.e("onDataReceived error: pmp2 is -> " + this.pmp2, new Object[0]);
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onCommandReplyMessageReceived(BTRouterCommandReply btRouterCommandReply) {
        Intrinsics.checkNotNullParameter(btRouterCommandReply, "btRouterCommandReply");
        Timber.INSTANCE.d("onCommandReplyMessageReceived. ID: " + btRouterCommandReply.getCommandId() + " NAME: " + btRouterCommandReply.getName(), new Object[0]);
        switch (btRouterCommandReply.getCommandId()) {
            case BTRouter.INQUIRY /* 65025 */:
                EventBus.getDefault().post(new ReplyEvent.Inquiry(btRouterCommandReply));
                break;
            case BTRouter.ABORT_INQUIRY /* 65026 */:
                EventBus.getDefault().post(new ReplyEvent.AbortInquiry(btRouterCommandReply));
                break;
            case BTRouter.READ_ASSOCIATED_TABLE_ROW /* 65028 */:
                EventBus.getDefault().post(new ReplyEvent.ReadAssociatedTableRow((ReadAssociatedDeviceTableRowReply) btRouterCommandReply));
                break;
            case BTRouter.MODIFY_ASSOCIATED_DEVICE /* 65029 */:
                EventBus.getDefault().post(new ReplyEvent.EditAssociatedDevice(btRouterCommandReply));
                break;
            case BTRouter.DELETE_ASSOCIATED_DEVICE /* 65030 */:
                EventBus.getDefault().post(new ReplyEvent.DeleteAssociatedDevice(btRouterCommandReply));
                break;
            case BTRouter.GET_DEVICES_LIST /* 65034 */:
                EventBus.getDefault().post(new ReplyEvent.DeviceList((GetDevicesListReply) btRouterCommandReply));
                break;
            case BTRouter.SET_BT_NAME /* 65036 */:
                EventBus.getDefault().post(new ReplyEvent.Pmp2NameChanged(btRouterCommandReply));
                break;
            case BTRouter.READ_SW_VERSION /* 65286 */:
                ReadSwVersionReply readSwVersionReply = (ReadSwVersionReply) btRouterCommandReply;
                EventBus.getDefault().post(new ReplyEvent.DeviceFWVersion(readSwVersionReply));
                PersistentPreferences.INSTANCE.setPmp2SoftwareVersion("Application " + readSwVersionReply.getApplicationSwVersion() + " Loader " + readSwVersionReply.getLoaderSwVersion());
                break;
        }
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onReplyTimeoutFiredForCommand(BTRouterCommand btRouterCommand) {
        Intrinsics.checkNotNullParameter(btRouterCommand, "btRouterCommand");
        Timber.INSTANCE.d("onReplyTimeoutFiredForCommand: " + btRouterCommand.getCommandId() + " ", new Object[0]);
        EventBus.getDefault().post(new ConnectionEvent.Pmp2.BtCommandTimeoutEvent(btRouterCommand));
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onInquiryEntry(InquiryEntry inquiryEntry) {
        Intrinsics.checkNotNullParameter(inquiryEntry, "inquiryEntry");
        Timber.INSTANCE.d("onInquiryEntry: " + inquiryEntry.getFriendlyName(), new Object[0]);
        EventBus.getDefault().post(new InquiryEvent.Entry(inquiryEntry));
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onInquiryEnd(InquiryEnd inquiryEnd) {
        Intrinsics.checkNotNullParameter(inquiryEnd, "inquiryEnd");
        Timber.INSTANCE.d("onInquiryEnd: " + inquiryEnd, new Object[0]);
        EventBus.getDefault().post(new InquiryEvent.End(inquiryEnd));
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onDeviceConnected(DeviceConnected deviceConnected) {
        Intrinsics.checkNotNullParameter(deviceConnected, "deviceConnected");
        Timber.INSTANCE.d("onDeviceConnected: " + deviceConnected.getName(), new Object[0]);
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onDeviceDisconnected(DeviceDisconnected deviceDisconnected) {
        Intrinsics.checkNotNullParameter(deviceDisconnected, "deviceDisconnected");
        Timber.INSTANCE.d("onDeviceDisconnected: " + deviceDisconnected.getName(), new Object[0]);
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onDeviceAssociationEnd(DeviceAssociationEnd deviceAssociationEnd) {
        Intrinsics.checkNotNullParameter(deviceAssociationEnd, "deviceAssociationEnd");
        Timber.INSTANCE.d("onDeviceAssociationEnd: " + deviceAssociationEnd.getName(), new Object[0]);
        EventBus.getDefault().post(new AssociationEvent.OnAssociationEnd(deviceAssociationEnd));
    }

    @Override // com.dquid.dquidpmp2.interfaces.PMP2Listener
    public void onBluetoothStatus(BluetoothStatus bluetoothStatus) {
        Intrinsics.checkNotNullParameter(bluetoothStatus, "bluetoothStatus");
        Timber.INSTANCE.d("onBluetoothStatus: ".concat(bluetoothStatus.getMode() == 1 ? "CONFIGURATION" : "OPERATIONAL"), new Object[0]);
        this.lastBluetoothStatus = bluetoothStatus;
        EventBus.getDefault().post(new ConnectionEvent.Pmp2.BluetoothStatusEvent(bluetoothStatus));
    }

    private final void notifyConnectionAlive() {
        if (this.isPauseReading) {
            return;
        }
        this.mConnectionTimer.cancel();
        this.mConnectionTimer.start();
    }

    private final void importDbc(int dbcRawResourceId) {
        if (this.mImportedDbcRawResourceId != -1) {
            return;
        }
        Timber.INSTANCE.d("importDbc", new Object[0]);
        DQPMP2Manager.getInstance().importDbc(dbcRawResourceId);
        this.mImportedDbcRawResourceId = dbcRawResourceId;
    }
}
