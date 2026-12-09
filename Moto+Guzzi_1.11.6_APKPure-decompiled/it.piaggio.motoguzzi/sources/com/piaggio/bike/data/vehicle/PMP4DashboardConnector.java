package com.piaggio.bike.data.vehicle;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.hella.pmp3lib.BLE;
import com.piaggio.bike.connection.R;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.connection.pmp4.PMP4Command;
import com.piaggio.bike.connection.pmp4.PMP4Data;
import com.piaggio.bike.connection.pmp4.PMP4Error;
import com.piaggio.bike.connection.pmp4.PMP4Listener;
import com.piaggio.bike.connection.pmp4.PMP4Manager;
import com.piaggio.bike.connection.pmp4.PMP4Utils;
import com.piaggio.bike.connection.pmp4.PMP4VehicleInfo;
import com.piaggio.bike.core.extension.CoroutinesExt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.database.entities.Vehicle;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.ByteString;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.greenrobot.eventbus.EventBus;
import timber.log.Timber;

/* JADX INFO: compiled from: PMP4DashboardConnector.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0002jkB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\"H\u0016J(\u0010'\u001a\u00020\"2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\"H\u0016J\u0006\u0010,\u001a\u00020\"J\u0010\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\"2\u0006\u00101\u001a\u000202H\u0016J\u001a\u00103\u001a\u00020\"2\b\u00104\u001a\u0004\u0018\u00010%2\u0006\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u00020\"2\u0006\u00104\u001a\u00020%H\u0017J\u000e\u00108\u001a\u00020\"H\u0082@¢\u0006\u0002\u00109J\u0010\u0010:\u001a\u0004\u0018\u00010;H\u0082@¢\u0006\u0002\u00109J\u000e\u0010<\u001a\u00020\"H\u0082@¢\u0006\u0002\u00109J\u000e\u0010=\u001a\u00020\"H\u0082@¢\u0006\u0002\u00109J\u000e\u0010>\u001a\u00020\"H\u0082@¢\u0006\u0002\u00109J\u000e\u0010?\u001a\u00020\"H\u0082@¢\u0006\u0002\u00109J\u0010\u0010@\u001a\u00020\"2\u0006\u00105\u001a\u000206H\u0016J\b\u0010A\u001a\u00020\"H\u0016J\b\u0010B\u001a\u00020\"H\u0016J\u0010\u0010C\u001a\u00020\"2\u0006\u0010D\u001a\u00020EH\u0016J$\u0010F\u001a\u00020\"2\u0006\u0010G\u001a\u00020\b2\b\u0010D\u001a\u0004\u0018\u00010E2\b\u0010H\u001a\u0004\u0018\u00010EH\u0016J\u0018\u0010I\u001a\u00020E2\u0006\u0010J\u001a\u00020K2\u0006\u00105\u001a\u000206H\u0002J\"\u0010L\u001a\u00020\"2\u0006\u0010J\u001a\u00020K2\u0006\u00105\u001a\u0002062\b\u0010M\u001a\u0004\u0018\u00010%H\u0002J\u0010\u0010N\u001a\u00020\"2\u0006\u0010O\u001a\u00020%H\u0016J\u0010\u0010P\u001a\u00020\"2\u0006\u0010Q\u001a\u00020\nH\u0016J\b\u0010R\u001a\u00020\"H\u0016J\b\u0010S\u001a\u00020\"H\u0016J\u0010\u0010T\u001a\u00020\"2\u0006\u0010U\u001a\u00020\bH\u0016J\u0010\u0010V\u001a\u00020\"2\u0006\u0010U\u001a\u00020\bH\u0016J \u0010W\u001a\u00020\"2\u0006\u0010X\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\bH\u0016J \u0010[\u001a\u00020\"2\u0006\u0010U\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\bH\u0016J\u0010\u0010\\\u001a\u00020\"2\u0006\u0010G\u001a\u00020\bH\u0016J \u0010]\u001a\u00020\n2\u0006\u0010^\u001a\u00020\b2\u0006\u0010_\u001a\u00020\b2\u0006\u0010D\u001a\u00020EH\u0016J\u0010\u0010`\u001a\u00020\"2\u0006\u0010a\u001a\u00020bH\u0016J\b\u0010c\u001a\u00020\"H\u0016J\b\u0010d\u001a\u00020\"H\u0016J\u0010\u0010e\u001a\u00020\"2\u0006\u0010e\u001a\u00020fH\u0016J\u0014\u0010g\u001a\u0004\u0018\u00010;2\b\u0010h\u001a\u0004\u0018\u00010%H\u0002J\u0006\u0010i\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006l"}, d2 = {"Lcom/piaggio/bike/data/vehicle/PMP4DashboardConnector;", "Lcom/piaggio/bike/data/vehicle/IDashboardConnector;", "Lcom/piaggio/bike/connection/pmp4/PMP4Listener;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "vehicleInfoReconnectAttempts", "", "isReconnectingForInvalidVehicleInfo", "", "initJob", "Lkotlinx/coroutines/Job;", "pmp4Manager", "Lcom/piaggio/bike/connection/pmp4/PMP4Manager;", "getPmp4Manager", "()Lcom/piaggio/bike/connection/pmp4/PMP4Manager;", "setPmp4Manager", "(Lcom/piaggio/bike/connection/pmp4/PMP4Manager;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/data/vehicle/PMP4DashboardConnector$DataListener;", "getListener$app_motoguzziRelease", "()Lcom/piaggio/bike/data/vehicle/PMP4DashboardConnector$DataListener;", "setListener$app_motoguzziRelease", "(Lcom/piaggio/bike/data/vehicle/PMP4DashboardConnector$DataListener;)V", "ignitionOn", "getIgnitionOn", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "isConnected", "()Z", "setConnected", "(Z)V", "startDiscovery", "", "dbcRawResourceId", VehicleService.EXTRA_DBC_FILENAME, "", "stopDiscovery", "connect", "vehicleSerial", "connectionTickRate", "", "disconnect", "onBluetoothOff", "deleteAndDisconnectVehicle", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "onLiveDataReceived", "data", "Lcom/piaggio/bike/connection/pmp4/PMP4Data;", "onDeviceFound", "address", "error", "Lcom/piaggio/bike/connection/pmp4/PMP4Error;", "onDeviceConnected", "sendOnConnectPmp4Commands", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitValidVehicleInfo", "Lcom/piaggio/bike/connection/pmp4/PMP4VehicleInfo;", "sendRs660Dbc", "sendXWorksDBC", "sendPmp4DefaultDBC", "sendLogCfg", "onConnectionFailed", "onDeviceDisconnected", "startLiveTracking", "setPMP2CustomMessage", "payload", "", "sendCommand", "type", "extra", "generateIapHeader", BLE.MusicManagement.NAME, "Lcom/piaggio/bike/connection/pmp4/PMP4Command;", "handleIAPResponse", "res", "setBluetoothDeviceAddress", "bluetoothDeviceAddress", "setConfigurationMode", "isConfigurationMode", "startInquiry", "stopInquiry", "readPmp2TableRow", "associatedTableRow", "unpair", "pair", "inquiryEntry", "currentRole", "currentDriver", "editAssociation", "getDevicesList", "setPMP2CustomCanMessage", "id", "dlc", "setConnectionLooper", "looper", "Landroid/os/Looper;", "pauseReading", "resumeReading", "action", "Lcom/piaggio/bike/data/vehicle/IDashboardConnector$Action;", "parseVehicleCommandResponse", "info", "getLiveTrackingState", "Companion", "DataListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PMP4DashboardConnector implements IDashboardConnector, PMP4Listener {
    private static final int MAX_VEHICLE_INFO_RECONNECT_ATTEMPTS = 3;
    private static final int MAX_VEHICLE_INFO_RETRIES = 3;
    private final Context context;
    private final Boolean ignitionOn;
    private Job initJob;
    private boolean isConnected;
    private volatile boolean isReconnectingForInvalidVehicleInfo;
    private DataListener listener;
    private PMP4Manager pmp4Manager;
    private volatile int vehicleInfoReconnectAttempts;
    private static final Set<Integer> VALID_ID_MODEL_V = SetsKt.setOf((Object[]) new Integer[]{55, 56, 58, 62, 63});

    /* JADX INFO: compiled from: PMP4DashboardConnector.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/vehicle/PMP4DashboardConnector$DataListener;", "", "onDataReceived", "", "data", "Lcom/piaggio/bike/connection/pmp4/PMP4Data;", "onVehicleInfoReceived", "info", "Lcom/piaggio/bike/connection/pmp4/PMP4VehicleInfo;", "onCustomDataReceived", "Lkotlin/UByteArray;", "onCustomDataReceived-GBYM_sE", "([B)V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface DataListener {
        /* JADX INFO: renamed from: onCustomDataReceived-GBYM_sE */
        void mo955onCustomDataReceivedGBYM_sE(byte[] data);

        void onDataReceived(PMP4Data data);

        void onVehicleInfoReceived(PMP4VehicleInfo info);
    }

    /* JADX INFO: compiled from: PMP4DashboardConnector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PMP4Command.values().length];
            try {
                iArr[PMP4Command.VIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PMP4Command.DBS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PMP4Command.KEY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PMP4Command.SEED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$awaitValidVehicleInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: PMP4DashboardConnector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.PMP4DashboardConnector", f = "PMP4DashboardConnector.kt", i = {0, 0, 0}, l = {295}, m = "awaitValidVehicleInfo", n = {"vehicleInfo", "it", "$i$a$-repeat-PMP4DashboardConnector$awaitValidVehicleInfo$2"}, nl = {296}, s = {"L$0", "I$2", "I$3"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PMP4DashboardConnector.this.awaitValidVehicleInfo(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$sendLogCfg$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PMP4DashboardConnector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.PMP4DashboardConnector", f = "PMP4DashboardConnector.kt", i = {}, l = {421}, m = "sendLogCfg", n = {}, nl = {TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE}, s = {}, v = 2)
    static final class C04531 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04531(Continuation<? super C04531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PMP4DashboardConnector.this.sendLogCfg(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$sendOnConnectPmp4Commands$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PMP4DashboardConnector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.PMP4DashboardConnector", f = "PMP4DashboardConnector.kt", i = {1, 2, 3, 4, 5, 6}, l = {ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 254, 260, 262, 266, 270, 275}, m = "sendOnConnectPmp4Commands", n = {"vehicleInfo", "vehicleInfo", "vehicleInfo", "vehicleInfo", "vehicleInfo", "vehicleInfo"}, nl = {252, 259, 262, 266, 270, 271, 276}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"}, v = 2)
    static final class C04541 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04541(Continuation<? super C04541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PMP4DashboardConnector.this.sendOnConnectPmp4Commands(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$sendPmp4DefaultDBC$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PMP4DashboardConnector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.PMP4DashboardConnector", f = "PMP4DashboardConnector.kt", i = {}, l = {394}, m = "sendPmp4DefaultDBC", n = {}, nl = {396}, s = {}, v = 2)
    static final class C04551 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04551(Continuation<? super C04551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PMP4DashboardConnector.this.sendPmp4DefaultDBC(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$sendRs660Dbc$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PMP4DashboardConnector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.PMP4DashboardConnector", f = "PMP4DashboardConnector.kt", i = {}, l = {FacebookRequestErrorClassification.EC_TOO_MANY_USER_ACTION_CALLS}, m = "sendRs660Dbc", n = {}, nl = {344}, s = {}, v = 2)
    static final class C04561 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04561(Continuation<? super C04561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PMP4DashboardConnector.this.sendRs660Dbc(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$sendXWorksDBC$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PMP4DashboardConnector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.PMP4DashboardConnector", f = "PMP4DashboardConnector.kt", i = {}, l = {368}, m = "sendXWorksDBC", n = {}, nl = {370}, s = {}, v = 2)
    static final class C04571 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C04571(Continuation<? super C04571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PMP4DashboardConnector.this.sendXWorksDBC(this);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void action(IDashboardConnector.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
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
    public void setBluetoothDeviceAddress(String bluetoothDeviceAddress) {
        Intrinsics.checkNotNullParameter(bluetoothDeviceAddress, "bluetoothDeviceAddress");
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setConfigurationMode(boolean isConfigurationMode) {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setConnectionLooper(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public boolean setPMP2CustomCanMessage(int id, int dlc, byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return false;
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void startInquiry() {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void stopDiscovery() {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void stopInquiry() {
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void unpair(int associatedTableRow) {
    }

    public PMP4DashboardConnector(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        PMP4Manager pMP4Manager = new PMP4Manager(context, false);
        this.pmp4Manager = pMP4Manager;
        pMP4Manager.setListener(this);
    }

    public final PMP4Manager getPmp4Manager() {
        return this.pmp4Manager;
    }

    public final void setPmp4Manager(PMP4Manager pMP4Manager) {
        Intrinsics.checkNotNullParameter(pMP4Manager, "<set-?>");
        this.pmp4Manager = pMP4Manager;
    }

    /* JADX INFO: renamed from: getListener$app_motoguzziRelease, reason: from getter */
    public final DataListener getListener() {
        return this.listener;
    }

    public final void setListener$app_motoguzziRelease(DataListener dataListener) {
        this.listener = dataListener;
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public Boolean getIgnitionOn() {
        return this.ignitionOn;
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    /* JADX INFO: renamed from: isConnected, reason: from getter */
    public boolean getIsConnected() {
        return this.isConnected;
    }

    public void setConnected(boolean z) {
        this.isConnected = z;
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void startDiscovery(int dbcRawResourceId, String dbcFilename) {
        Intrinsics.checkNotNullParameter(dbcFilename, "dbcFilename");
        this.pmp4Manager.searchDevice();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void connect(int dbcRawResourceId, String dbcFilename, String vehicleSerial, long connectionTickRate) {
        Intrinsics.checkNotNullParameter(dbcFilename, "dbcFilename");
        Intrinsics.checkNotNullParameter(vehicleSerial, "vehicleSerial");
        this.pmp4Manager.connect(Vehicle.INSTANCE.convertSerialNumberToBluetoothAddress(vehicleSerial), dbcRawResourceId, dbcFilename);
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void disconnect() {
        this.pmp4Manager.reset();
    }

    public final void onBluetoothOff() {
        this.pmp4Manager.disconnect();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void deleteAndDisconnectVehicle(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Timber.INSTANCE.d("PMP4: delete and disconnect vehicle", new Object[0]);
        PersistentPreferences.INSTANCE.setCornerByCornerLogEnabled(false);
        this.pmp4Manager.reset();
    }

    @Override // com.piaggio.bike.connection.pmp4.PMP4Listener
    public void onLiveDataReceived(PMP4Data data) {
        Intrinsics.checkNotNullParameter(data, "data");
        DataListener dataListener = this.listener;
        if (dataListener != null) {
            dataListener.onDataReceived(data);
        }
    }

    @Override // com.piaggio.bike.connection.pmp4.PMP4Listener
    public void onDeviceFound(final String address, final PMP4Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (address != null) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PMP4DashboardConnector.onDeviceFound$lambda$0$0(address);
                }
            }, 2000L);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    PMP4DashboardConnector.onDeviceFound$lambda$1(error);
                }
            }, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDeviceFound$lambda$0$0(String str) {
        EventBus.getDefault().post(new ConnectionEvent.Pmp4.OnVehicleFound(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDeviceFound$lambda$1(PMP4Error pMP4Error) {
        EventBus.getDefault().post(new ConnectionEvent.Pmp4.OnVehicleNotFound(pMP4Error.getCode()));
    }

    @Override // com.piaggio.bike.connection.pmp4.PMP4Listener
    public void onDeviceConnected(String address) {
        Intrinsics.checkNotNullParameter(address, "address");
        Timber.INSTANCE.d("PMP4 onConnect", new Object[0]);
        boolean z = this.isReconnectingForInvalidVehicleInfo;
        this.isReconnectingForInvalidVehicleInfo = false;
        if (!z) {
            this.vehicleInfoReconnectAttempts = 0;
            EventBus.getDefault().post(new ConnectionEvent.Pmp4.OnConnected(address));
        }
        setConnected(true);
        Job job = this.initJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.initJob = CoroutinesExt.launchAnyIOScope(new C04521(null));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$onDeviceConnected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PMP4DashboardConnector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.vehicle.PMP4DashboardConnector$onDeviceConnected$1", f = "PMP4DashboardConnector.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, nl = {230}, s = {}, v = 2)
    static final class C04521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04521(Continuation<? super C04521> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PMP4DashboardConnector.this.new C04521(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04521) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (PMP4DashboardConnector.this.sendOnConnectPmp4Commands(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0090  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b A[PHI: r4
      0x011b: PHI (r4v5 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo) = 
      (r4v4 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo)
      (r4v4 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo)
      (r4v4 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo)
      (r4v4 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo)
      (r4v4 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo)
      (r4v7 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo)
     binds: [B:57:0x0118, B:54:0x0108, B:51:0x00f8, B:32:0x00a9, B:35:0x00ba, B:14:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x012b A[PHI: r4
      0x012b: PHI (r4v8 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo) = (r4v5 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo), (r4v10 com.piaggio.bike.connection.pmp4.PMP4VehicleInfo) binds: [B:60:0x0128, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014b, code lost:
    
        if (r1 == r3) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendOnConnectPmp4Commands(Continuation<? super Unit> continuation) {
        C04541 c04541;
        PMP4VehicleInfo pMP4VehicleInfo;
        int iM940getIdModelVpVg5ArA;
        if (continuation instanceof C04541) {
            c04541 = (C04541) continuation;
            if ((c04541.label & Integer.MIN_VALUE) != 0) {
                c04541.label -= Integer.MIN_VALUE;
            } else {
                c04541 = new C04541(continuation);
            }
        } else {
            c04541 = new C04541(continuation);
        }
        Object objAwaitValidVehicleInfo = c04541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c04541.label) {
            case 0:
                ResultKt.throwOnFailure(objAwaitValidVehicleInfo);
                Timber.INSTANCE.d("[Conn] Send initial connect commands", new Object[0]);
                PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.REAL_OFF, null, null, false, null, 30, null);
                c04541.label = 1;
                objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                if (objAwaitValidVehicleInfo != coroutine_suspended) {
                    pMP4VehicleInfo = (PMP4VehicleInfo) objAwaitValidVehicleInfo;
                    if (pMP4VehicleInfo == null) {
                        return Unit.INSTANCE;
                    }
                    iM940getIdModelVpVg5ArA = pMP4VehicleInfo.m940getIdModelVpVg5ArA();
                    if (iM940getIdModelVpVg5ArA != 55 || iM940getIdModelVpVg5ArA == 56 || iM940getIdModelVpVg5ArA == 58) {
                        c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                        c04541.label = 2;
                        if (sendRs660Dbc(c04541) != coroutine_suspended) {
                            c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                            c04541.label = 6;
                            if (sendLogCfg(c04541) != coroutine_suspended) {
                                PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                                PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                                c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                c04541.label = 7;
                                objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                            }
                        }
                    } else if (iM940getIdModelVpVg5ArA == 62) {
                        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (!Intrinsics.areEqual(associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null, "rsv4_x_works_adc")) {
                            VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                            if (Intrinsics.areEqual(associatedVehicleModel2 != null ? associatedVehicleModel2.getModelId() : null, "rsv4_x_works")) {
                                c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                c04541.label = 3;
                                if (sendXWorksDBC(c04541) != coroutine_suspended) {
                                    c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                    c04541.label = 6;
                                    if (sendLogCfg(c04541) != coroutine_suspended) {
                                        PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                                        PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                                        c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                        c04541.label = 7;
                                        objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                                    }
                                }
                            } else {
                                c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                c04541.label = 4;
                                if (sendPmp4DefaultDBC(c04541) != coroutine_suspended) {
                                    c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                    c04541.label = 6;
                                    if (sendLogCfg(c04541) != coroutine_suspended) {
                                        PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                                        PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                                        c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                        c04541.label = 7;
                                        objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                                    }
                                }
                            }
                        } else {
                            c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                            c04541.label = 3;
                            if (sendXWorksDBC(c04541) != coroutine_suspended) {
                                c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                c04541.label = 6;
                                if (sendLogCfg(c04541) != coroutine_suspended) {
                                    PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                                    PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                                    c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                    c04541.label = 7;
                                    objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                                }
                            }
                        }
                    } else if (iM940getIdModelVpVg5ArA == 63) {
                        c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                        c04541.label = 5;
                        if (sendPmp4DefaultDBC(c04541) != coroutine_suspended) {
                            c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                            c04541.label = 6;
                            if (sendLogCfg(c04541) != coroutine_suspended) {
                                PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                                PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                                c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                                c04541.label = 7;
                                objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                            }
                        }
                    } else {
                        c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                        c04541.label = 6;
                        if (sendLogCfg(c04541) != coroutine_suspended) {
                            PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                            PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                            c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                            c04541.label = 7;
                            objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(objAwaitValidVehicleInfo);
                pMP4VehicleInfo = (PMP4VehicleInfo) objAwaitValidVehicleInfo;
                if (pMP4VehicleInfo == null) {
                    return Unit.INSTANCE;
                }
                iM940getIdModelVpVg5ArA = pMP4VehicleInfo.m940getIdModelVpVg5ArA();
                if (iM940getIdModelVpVg5ArA != 55) {
                    c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                    c04541.label = 2;
                    if (sendRs660Dbc(c04541) != coroutine_suspended) {
                        c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                        c04541.label = 6;
                        if (sendLogCfg(c04541) != coroutine_suspended) {
                            PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                            PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                            c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                            c04541.label = 7;
                            objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                        }
                    }
                    break;
                } else {
                    c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                    c04541.label = 2;
                    if (sendRs660Dbc(c04541) != coroutine_suspended) {
                        c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                        c04541.label = 6;
                        if (sendLogCfg(c04541) != coroutine_suspended) {
                            PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                            PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                            c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                            c04541.label = 7;
                            objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
            case 3:
            case 4:
            case 5:
                pMP4VehicleInfo = (PMP4VehicleInfo) c04541.L$0;
                ResultKt.throwOnFailure(objAwaitValidVehicleInfo);
                c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                c04541.label = 6;
                if (sendLogCfg(c04541) != coroutine_suspended) {
                    PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                    PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                    c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                    c04541.label = 7;
                    objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                    break;
                }
                return coroutine_suspended;
            case 6:
                pMP4VehicleInfo = (PMP4VehicleInfo) c04541.L$0;
                ResultKt.throwOnFailure(objAwaitValidVehicleInfo);
                PMP4Manager.sendCommand$default(this.pmp4Manager, PMP4Command.QUIT_FTP, null, null, false, null, 30, null);
                PMP4Manager.setBikeTime$default(this.pmp4Manager, null, 1, null);
                c04541.L$0 = SpillingKt.nullOutSpilledVariable(pMP4VehicleInfo);
                c04541.label = 7;
                objAwaitValidVehicleInfo = awaitValidVehicleInfo(c04541);
                break;
            case 7:
                ResultKt.throwOnFailure(objAwaitValidVehicleInfo);
                PMP4VehicleInfo pMP4VehicleInfo2 = (PMP4VehicleInfo) objAwaitValidVehicleInfo;
                if (pMP4VehicleInfo2 == null) {
                    return Unit.INSTANCE;
                }
                DataListener dataListener = this.listener;
                if (dataListener != null) {
                    dataListener.onVehicleInfoReceived(pMP4VehicleInfo2);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitValidVehicleInfo(kotlin.coroutines.Continuation<? super com.piaggio.bike.connection.pmp4.PMP4VehicleInfo> r12) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.piaggio.bike.data.vehicle.PMP4DashboardConnector.awaitValidVehicleInfo(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object sendRs660Dbc(Continuation<? super Unit> continuation) {
        C04561 c04561;
        String response;
        if (continuation instanceof C04561) {
            c04561 = (C04561) continuation;
            if ((c04561.label & Integer.MIN_VALUE) != 0) {
                c04561.label -= Integer.MIN_VALUE;
            } else {
                c04561 = new C04561(continuation);
            }
        } else {
            c04561 = new C04561(continuation);
        }
        Object objAwaitGetFileList = c04561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04561.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitGetFileList);
            PMP4Manager pMP4Manager = this.pmp4Manager;
            c04561.label = 1;
            objAwaitGetFileList = pMP4Manager.awaitGetFileList(c04561);
            if (objAwaitGetFileList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitGetFileList);
        }
        PMP4Manager.Companion.PMP4CommandResponse pMP4CommandResponse = (PMP4Manager.Companion.PMP4CommandResponse) objAwaitGetFileList;
        if (pMP4CommandResponse.getError() == PMP4Error.NO_ERROR && (response = pMP4CommandResponse.getResponse()) != null) {
            byte[] bytes = null;
            if (!StringsKt.contains$default((CharSequence) response, (CharSequence) "pmp4_rs660.dbc", false, 2, (Object) null)) {
                InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(R.raw.pmp4_rs660);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                try {
                    bytes = ByteStreamsKt.readBytes(inputStreamOpenRawResource);
                } catch (Exception e) {
                    Timber.INSTANCE.e("Failed to read the dbc file: " + e.getLocalizedMessage(), new Object[0]);
                }
                byte[] bArr = bytes;
                if (bArr != null) {
                    PMP4Manager.storeFile$default(this.pmp4Manager, "pmp4_rs660.dbc", bArr, false, null, 8, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object sendXWorksDBC(Continuation<? super Unit> continuation) {
        C04571 c04571;
        String response;
        if (continuation instanceof C04571) {
            c04571 = (C04571) continuation;
            if ((c04571.label & Integer.MIN_VALUE) != 0) {
                c04571.label -= Integer.MIN_VALUE;
            } else {
                c04571 = new C04571(continuation);
            }
        } else {
            c04571 = new C04571(continuation);
        }
        Object objAwaitGetFileList = c04571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04571.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitGetFileList);
            PMP4Manager pMP4Manager = this.pmp4Manager;
            c04571.label = 1;
            objAwaitGetFileList = pMP4Manager.awaitGetFileList(c04571);
            if (objAwaitGetFileList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitGetFileList);
        }
        PMP4Manager.Companion.PMP4CommandResponse pMP4CommandResponse = (PMP4Manager.Companion.PMP4CommandResponse) objAwaitGetFileList;
        if (pMP4CommandResponse.getError() == PMP4Error.NO_ERROR && (response = pMP4CommandResponse.getResponse()) != null) {
            byte[] bytes = null;
            if (!StringsKt.contains$default((CharSequence) response, (CharSequence) "pmp4_rsx.dbc", false, 2, (Object) null)) {
                InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(R.raw.pmp4_rsx);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                try {
                    bytes = ByteStreamsKt.readBytes(inputStreamOpenRawResource);
                } catch (Exception e) {
                    Timber.INSTANCE.e("Failed to read the dbc file: " + e.getLocalizedMessage(), new Object[0]);
                }
                byte[] bArr = bytes;
                if (bArr != null) {
                    PMP4Manager.storeFile$default(this.pmp4Manager, "pmp4_rsx.dbc", bArr, false, null, 8, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object sendPmp4DefaultDBC(Continuation<? super Unit> continuation) {
        C04551 c04551;
        String response;
        if (continuation instanceof C04551) {
            c04551 = (C04551) continuation;
            if ((c04551.label & Integer.MIN_VALUE) != 0) {
                c04551.label -= Integer.MIN_VALUE;
            } else {
                c04551 = new C04551(continuation);
            }
        } else {
            c04551 = new C04551(continuation);
        }
        Object objAwaitGetFileList = c04551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04551.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitGetFileList);
            PMP4Manager pMP4Manager = this.pmp4Manager;
            c04551.label = 1;
            objAwaitGetFileList = pMP4Manager.awaitGetFileList(c04551);
            if (objAwaitGetFileList == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitGetFileList);
        }
        PMP4Manager.Companion.PMP4CommandResponse pMP4CommandResponse = (PMP4Manager.Companion.PMP4CommandResponse) objAwaitGetFileList;
        if (pMP4CommandResponse.getError() == PMP4Error.NO_ERROR && (response = pMP4CommandResponse.getResponse()) != null) {
            byte[] bytes = null;
            if (!StringsKt.contains$default((CharSequence) response, (CharSequence) "pmp4_default.dbc", false, 2, (Object) null)) {
                InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(R.raw.pmp4_default);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                try {
                    bytes = ByteStreamsKt.readBytes(inputStreamOpenRawResource);
                } catch (Exception e) {
                    Timber.INSTANCE.e("Failed to read the dbc file: " + e.getLocalizedMessage(), new Object[0]);
                }
                byte[] bArr = bytes;
                if (bArr != null) {
                    PMP4Manager.storeFile$default(this.pmp4Manager, "pmp4_default.dbc", bArr, false, null, 8, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object sendLogCfg(Continuation<? super Unit> continuation) throws IOException {
        C04531 c04531;
        String response;
        String response2;
        if (continuation instanceof C04531) {
            c04531 = (C04531) continuation;
            if ((c04531.label & Integer.MIN_VALUE) != 0) {
                c04531.label -= Integer.MIN_VALUE;
            } else {
                c04531 = new C04531(continuation);
            }
        } else {
            c04531 = new C04531(continuation);
        }
        Object objAwaitRetrieveFile = c04531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c04531.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitRetrieveFile);
            PMP4Manager pMP4Manager = this.pmp4Manager;
            c04531.label = 1;
            objAwaitRetrieveFile = pMP4Manager.awaitRetrieveFile("logCfg.ini", false, c04531);
            if (objAwaitRetrieveFile == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitRetrieveFile);
        }
        PMP4Manager.Companion.PMP4CommandResponse pMP4CommandResponse = (PMP4Manager.Companion.PMP4CommandResponse) objAwaitRetrieveFile;
        Timber.Companion companion = Timber.INSTANCE;
        PMP4Error error = pMP4CommandResponse.getError();
        byte[] bytes = null;
        companion.d("Retrieved logCfg.ini " + (error != null ? error.name() : null), new Object[0]);
        if (pMP4CommandResponse.getError() == PMP4Error.NO_ERROR && ((response = pMP4CommandResponse.getResponse()) == null || response.length() == 0 || ((response2 = pMP4CommandResponse.getResponse()) != null && !StringsKt.contains$default((CharSequence) response2, (CharSequence) "logEnabled = TRUE", false, 2, (Object) null)))) {
            Timber.INSTANCE.d("Try to turn on corner by corner logging to enabled", new Object[0]);
            InputStream inputStreamOpen = this.context.getAssets().open("logCfg.ini");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            try {
                bytes = ByteStreamsKt.readBytes(inputStreamOpen);
            } catch (Exception e) {
                Timber.INSTANCE.e("Failed to read the logCfg data file: " + e.getLocalizedMessage(), new Object[0]);
            }
            if (bytes != null) {
                this.pmp4Manager.storeFile("logCfg.ini", bytes, false, new Function2() { // from class: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PMP4DashboardConnector.sendLogCfg$lambda$0$0((PMP4Error) obj, (String) obj2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendLogCfg$lambda$0$0(PMP4Error error, String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error == PMP4Error.NO_ERROR) {
            PersistentPreferences.INSTANCE.setCornerByCornerLogEnabled(true);
        }
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.connection.pmp4.PMP4Listener
    public void onConnectionFailed(PMP4Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        EventBus.getDefault().post(new ConnectionEvent.Pmp4.OnConnectionError(error.getCode()));
    }

    @Override // com.piaggio.bike.connection.pmp4.PMP4Listener
    public void onDeviceDisconnected() {
        setConnected(false);
        if (this.isReconnectingForInvalidVehicleInfo) {
            return;
        }
        EventBus.getDefault().post(new ConnectionEvent.Pmp4.OnDisconnected());
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void startLiveTracking() {
        this.pmp4Manager.startLiveTracking();
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void setPMP2CustomMessage(byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        PMP4Manager pMP4Manager = this.pmp4Manager;
        if (pMP4Manager != null) {
            PMP4Manager.sendNaviData$default(pMP4Manager, payload, payload.length, null, 4, null);
        }
    }

    @Override // com.piaggio.bike.data.vehicle.IDashboardConnector
    public void sendCommand(int type, byte[] payload, final byte[] extra) {
        final PMP4Command pMP4Command;
        if (type == 68) {
            pMP4Command = PMP4Command.DBS;
        } else if (type == 75) {
            pMP4Command = PMP4Command.KEY;
        } else if (type != 83) {
            pMP4Command = type != 86 ? null : PMP4Command.VIN;
        } else {
            pMP4Command = PMP4Command.SEED;
        }
        if (pMP4Command == null) {
            Timber.INSTANCE.w("Invalid command type: " + type, new Object[0]);
            return;
        }
        if (pMP4Command != PMP4Command.KEY) {
            this.pmp4Manager.sendIAPCommand(pMP4Command, null, new Function2() { // from class: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PMP4DashboardConnector.sendCommand$lambda$2(this.f$0, pMP4Command, (PMP4Error) obj, (String) obj2);
                }
            });
            return;
        }
        if (payload == null) {
            handleIAPResponse(pMP4Command, PMP4Error.COMMAND_ERROR, "No key to send");
            return;
        }
        if (extra == null) {
            handleIAPResponse(pMP4Command, PMP4Error.COMMAND_ERROR, "No status to set");
            return;
        }
        Timber.Companion companion = Timber.INSTANCE;
        String string = Arrays.toString(payload);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = Arrays.toString(extra);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        companion.d("[DEBUG FU] Sending KEY command with payload: " + string + ", and set status: " + string2, new Object[0]);
        this.pmp4Manager.sendIAPCommand(pMP4Command, payload, new Function2() { // from class: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PMP4DashboardConnector.sendCommand$lambda$0(this.f$0, pMP4Command, (PMP4Error) obj, (String) obj2);
            }
        });
        this.pmp4Manager.sendIAPCommand(PMP4Command.SETDBS, ArraysKt.plus(new byte[]{(byte) 161}, extra), new Function2() { // from class: com.piaggio.bike.data.vehicle.PMP4DashboardConnector$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PMP4DashboardConnector.sendCommand$lambda$1(extra, this, pMP4Command, (PMP4Error) obj, (String) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendCommand$lambda$0(PMP4DashboardConnector pMP4DashboardConnector, PMP4Command pMP4Command, PMP4Error error, String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error != PMP4Error.NO_ERROR) {
            pMP4DashboardConnector.handleIAPResponse(pMP4Command, error, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendCommand$lambda$1(byte[] bArr, PMP4DashboardConnector pMP4DashboardConnector, PMP4Command pMP4Command, PMP4Error error, String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error == PMP4Error.NO_ERROR) {
            str = PMP4Utils.INSTANCE.encodeBytesToBase64String(bArr);
        }
        Timber.INSTANCE.d("[DEBUG FU] Set DBS command payload size " + bArr.length, new Object[0]);
        pMP4DashboardConnector.handleIAPResponse(pMP4Command, error, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendCommand$lambda$2(PMP4DashboardConnector pMP4DashboardConnector, PMP4Command pMP4Command, PMP4Error error, String str) {
        Intrinsics.checkNotNullParameter(error, "error");
        pMP4DashboardConnector.handleIAPResponse(pMP4Command, error, str);
        return Unit.INSTANCE;
    }

    private final byte[] generateIapHeader(PMP4Command command, PMP4Error error) {
        byte value;
        Timber.INSTANCE.d("[DEBUG FU] Generate header command " + command + " error " + error, new Object[0]);
        int i = WhenMappings.$EnumSwitchMapping$0[command.ordinal()];
        if (i == 1) {
            value = BaseVehicleData.RequestType.VIN.getValue();
        } else if (i == 2) {
            value = BaseVehicleData.RequestType.DBS.getValue();
        } else if (i == 3) {
            value = BaseVehicleData.RequestType.KEY.getValue();
        } else {
            value = i != 4 ? (byte) 0 : BaseVehicleData.RequestType.SEED.getValue();
        }
        return new byte[]{3, value, 0, 0, 0, 0, error.getCode() == PMP4Error.NO_ERROR.getCode() ? (byte) 0 : (byte) 1, 0};
    }

    private final void handleIAPResponse(PMP4Command command, PMP4Error error, String res) {
        byte[] byteArray;
        ByteString byteStringEncodeUtf8;
        byte[] bArrDecodeBase64ToByteArray;
        byte[] bArrDecodeBase64ToByteArray2;
        byte[] bArrDecodeBase64ToByteArray3;
        byte[] bArrGenerateIapHeader = generateIapHeader(command, error);
        Timber.INSTANCE.d("[DEBUG FU] Header size " + bArrGenerateIapHeader.length, new Object[0]);
        if (error == PMP4Error.NO_ERROR) {
            int i = WhenMappings.$EnumSwitchMapping$0[command.ordinal()];
            if (i == 1) {
                Timber.INSTANCE.d("[DEBUG FU] VIN raw: " + res, new Object[0]);
                if (res == null || (byteStringEncodeUtf8 = ByteString.INSTANCE.encodeUtf8(res)) == null || (byteArray = byteStringEncodeUtf8.toByteArray()) == null) {
                    byteArray = new byte[0];
                }
                Timber.INSTANCE.d("[DEBUG FU] VIN converted: " + byteArray.length, new Object[0]);
                bArrGenerateIapHeader = ArraysKt.plus(bArrGenerateIapHeader, byteArray);
            } else if (i == 2) {
                Timber.INSTANCE.d("[DEBUG FU] dbs raw: " + res, new Object[0]);
                if (res == null || (bArrDecodeBase64ToByteArray = PMP4Utils.INSTANCE.decodeBase64ToByteArray(res)) == null) {
                    bArrDecodeBase64ToByteArray = new byte[0];
                }
                Timber.INSTANCE.d("[DEBUG FU] dbs converted: " + bArrDecodeBase64ToByteArray.length, new Object[0]);
                bArrGenerateIapHeader = ArraysKt.plus(bArrGenerateIapHeader, bArrDecodeBase64ToByteArray);
            } else if (i == 3) {
                Timber.INSTANCE.d("[DEBUG FU] key raw: " + res, new Object[0]);
                if (res == null || (bArrDecodeBase64ToByteArray2 = PMP4Utils.INSTANCE.decodeBase64ToByteArray(res)) == null) {
                    bArrDecodeBase64ToByteArray2 = new byte[0];
                }
                Timber.INSTANCE.d("[DEBUG FU] key converted: " + bArrDecodeBase64ToByteArray2.length, new Object[0]);
                bArrGenerateIapHeader = bArrDecodeBase64ToByteArray2.length > 1 ? ArraysKt.plus(bArrGenerateIapHeader, ArraysKt.plus(bArrDecodeBase64ToByteArray2, new byte[]{ArraysKt.last(bArrDecodeBase64ToByteArray2)})) : ArraysKt.plus(bArrGenerateIapHeader, bArrDecodeBase64ToByteArray2);
            } else if (i == 4) {
                Timber.INSTANCE.d("[DEBUG FU] seed raw: " + res, new Object[0]);
                if (res == null || (bArrDecodeBase64ToByteArray3 = PMP4Utils.INSTANCE.decodeBase64ToByteArray(res)) == null) {
                    bArrDecodeBase64ToByteArray3 = new byte[0];
                }
                Timber.INSTANCE.d("[DEBUG FU] seed converted: " + bArrDecodeBase64ToByteArray3.length, new Object[0]);
                bArrGenerateIapHeader = ArraysKt.plus(bArrGenerateIapHeader, bArrDecodeBase64ToByteArray3);
            }
        }
        Timber.INSTANCE.d("[DEBUG FU] FINAL finalBytes size: " + bArrGenerateIapHeader.length, new Object[0]);
        DataListener dataListener = this.listener;
        if (dataListener != null) {
            byte[] bArrCopyOf = Arrays.copyOf(bArrGenerateIapHeader, bArrGenerateIapHeader.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            dataListener.mo955onCustomDataReceivedGBYM_sE(UByteArray.m1444constructorimpl(bArrCopyOf));
        }
    }

    private final PMP4VehicleInfo parseVehicleCommandResponse(String info) {
        byte[] bArrDecodeBase64ToByteArray;
        if (info == null || (bArrDecodeBase64ToByteArray = PMP4Utils.INSTANCE.decodeBase64ToByteArray(info)) == null) {
            bArrDecodeBase64ToByteArray = new byte[0];
        }
        Timber.INSTANCE.d("PMP4 Vehicle Info byte array len " + bArrDecodeBase64ToByteArray.length, new Object[0]);
        if (bArrDecodeBase64ToByteArray.length != 6) {
            Timber.INSTANCE.w("PMP4 Vehicle Info unexpected byte array length " + bArrDecodeBase64ToByteArray.length + ", expected 6", new Object[0]);
            return null;
        }
        return new PMP4VehicleInfo(UInt.m1468constructorimpl(bArrDecodeBase64ToByteArray[0]), UInt.m1468constructorimpl(bArrDecodeBase64ToByteArray[1]), UInt.m1468constructorimpl(bArrDecodeBase64ToByteArray[2]), UInt.m1468constructorimpl(bArrDecodeBase64ToByteArray[3]), UInt.m1468constructorimpl(bArrDecodeBase64ToByteArray[4]), UInt.m1468constructorimpl(bArrDecodeBase64ToByteArray[5]), null);
    }

    public final boolean getLiveTrackingState() {
        Boolean liveTrackingOn = this.pmp4Manager.getLiveTrackingOn();
        if (liveTrackingOn != null) {
            return liveTrackingOn.booleanValue();
        }
        return false;
    }
}
