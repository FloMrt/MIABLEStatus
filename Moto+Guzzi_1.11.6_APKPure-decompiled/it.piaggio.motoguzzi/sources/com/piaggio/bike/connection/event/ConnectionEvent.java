package com.piaggio.bike.connection.event;

import android.bluetooth.le.ScanResult;
import com.dquid.dquidpmp2.btrouter.command.BTRouterCommand;
import com.dquid.dquidpmp2.btrouter.event.BluetoothStatus;
import com.dquid.dquidpmp2.core.PMP2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectionEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent;", "", "<init>", "()V", "OnConnecting", "NotFoundError", "Pmp2", "Pmp3", "Pmp4", "Lcom/piaggio/bike/connection/event/ConnectionEvent$NotFoundError;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$OnConnecting;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ConnectionEvent {
    public /* synthetic */ ConnectionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ConnectionEvent() {
    }

    /* JADX INFO: compiled from: ConnectionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$OnConnecting;", "Lcom/piaggio/bike/connection/event/ConnectionEvent;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnConnecting extends ConnectionEvent {
        public OnConnecting() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$NotFoundError;", "Lcom/piaggio/bike/connection/event/ConnectionEvent;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NotFoundError extends ConnectionEvent {
        public NotFoundError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ConnectionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2;", "", "<init>", "()V", "OnConnected", "OnVehicleFound", "OnDiscoveryError", "OnDisconnected", "OnConnectionError", "BluetoothStatusEvent", "BtCommandTimeoutEvent", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class Pmp2 {

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnDiscoveryError;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnDiscoveryError extends Pmp2 {
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnConnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2;", "pmp2", "Lcom/dquid/dquidpmp2/core/PMP2;", "<init>", "(Lcom/dquid/dquidpmp2/core/PMP2;)V", "getPmp2", "()Lcom/dquid/dquidpmp2/core/PMP2;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnConnected extends Pmp2 {
            private final PMP2 pmp2;

            public OnConnected(PMP2 pmp2) {
                Intrinsics.checkNotNullParameter(pmp2, "pmp2");
                this.pmp2 = pmp2;
            }

            public final PMP2 getPmp2() {
                return this.pmp2;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnVehicleFound;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2;", "pmp2", "Lcom/dquid/dquidpmp2/core/PMP2;", "<init>", "(Lcom/dquid/dquidpmp2/core/PMP2;)V", "getPmp2", "()Lcom/dquid/dquidpmp2/core/PMP2;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnVehicleFound extends Pmp2 {
            private final PMP2 pmp2;

            public OnVehicleFound(PMP2 pmp2) {
                Intrinsics.checkNotNullParameter(pmp2, "pmp2");
                this.pmp2 = pmp2;
            }

            public final PMP2 getPmp2() {
                return this.pmp2;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnDisconnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2;", "pmp2", "Lcom/dquid/dquidpmp2/core/PMP2;", "<init>", "(Lcom/dquid/dquidpmp2/core/PMP2;)V", "getPmp2", "()Lcom/dquid/dquidpmp2/core/PMP2;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnDisconnected extends Pmp2 {
            private final PMP2 pmp2;

            public OnDisconnected(PMP2 pmp2) {
                this.pmp2 = pmp2;
            }

            public final PMP2 getPmp2() {
                return this.pmp2;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnConnectionError;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2;", "pmp2", "Lcom/dquid/dquidpmp2/core/PMP2;", "<init>", "(Lcom/dquid/dquidpmp2/core/PMP2;)V", "getPmp2", "()Lcom/dquid/dquidpmp2/core/PMP2;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnConnectionError extends Pmp2 {
            private final PMP2 pmp2;

            public OnConnectionError(PMP2 pmp2) {
                this.pmp2 = pmp2;
            }

            public final PMP2 getPmp2() {
                return this.pmp2;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$BluetoothStatusEvent;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2;", "bluetoothStatus", "Lcom/dquid/dquidpmp2/btrouter/event/BluetoothStatus;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/event/BluetoothStatus;)V", "getBluetoothStatus", "()Lcom/dquid/dquidpmp2/btrouter/event/BluetoothStatus;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class BluetoothStatusEvent extends Pmp2 {
            private final BluetoothStatus bluetoothStatus;

            public BluetoothStatusEvent(BluetoothStatus bluetoothStatus) {
                Intrinsics.checkNotNullParameter(bluetoothStatus, "bluetoothStatus");
                this.bluetoothStatus = bluetoothStatus;
            }

            public final BluetoothStatus getBluetoothStatus() {
                return this.bluetoothStatus;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$BtCommandTimeoutEvent;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2;", "btRouterCommand", "Lcom/dquid/dquidpmp2/btrouter/command/BTRouterCommand;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/command/BTRouterCommand;)V", "getBtRouterCommand", "()Lcom/dquid/dquidpmp2/btrouter/command/BTRouterCommand;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class BtCommandTimeoutEvent extends Pmp2 {
            private final BTRouterCommand btRouterCommand;

            public BtCommandTimeoutEvent(BTRouterCommand btRouterCommand) {
                Intrinsics.checkNotNullParameter(btRouterCommand, "btRouterCommand");
                this.btRouterCommand = btRouterCommand;
            }

            public final BTRouterCommand getBtRouterCommand() {
                return this.btRouterCommand;
            }
        }
    }

    /* JADX INFO: compiled from: ConnectionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3;", "", "<init>", "()V", "OnConnected", "OnExcessiveAuthenticationFailures", "OnDisconnected", "OnIgnitionStatusChanged", "OnVehicleFound", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class Pmp3 {

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnDisconnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnDisconnected extends Pmp3 {
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnExcessiveAuthenticationFailures;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnExcessiveAuthenticationFailures extends Pmp3 {
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnConnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3;", "vehicleSerial", "", "<init>", "(Ljava/lang/String;)V", "getVehicleSerial", "()Ljava/lang/String;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnConnected extends Pmp3 {
            private final String vehicleSerial;

            public OnConnected(String vehicleSerial) {
                Intrinsics.checkNotNullParameter(vehicleSerial, "vehicleSerial");
                this.vehicleSerial = vehicleSerial;
            }

            public final String getVehicleSerial() {
                return this.vehicleSerial;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnIgnitionStatusChanged;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3;", "on", "", "<init>", "(Z)V", "getOn", "()Z", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnIgnitionStatusChanged extends Pmp3 {
            private final boolean on;

            public OnIgnitionStatusChanged(boolean z) {
                this.on = z;
            }

            public final boolean getOn() {
                return this.on;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3$OnVehicleFound;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp3;", "vehicleList", "", "Landroid/bluetooth/le/ScanResult;", "<init>", "(Ljava/util/List;)V", "getVehicleList", "()Ljava/util/List;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnVehicleFound extends Pmp3 {
            private final List<ScanResult> vehicleList;

            public OnVehicleFound(List<ScanResult> vehicleList) {
                Intrinsics.checkNotNullParameter(vehicleList, "vehicleList");
                this.vehicleList = vehicleList;
            }

            public final List<ScanResult> getVehicleList() {
                return this.vehicleList;
            }
        }
    }

    /* JADX INFO: compiled from: ConnectionEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "", "<init>", "()V", "OnConnected", "OnConnectionError", "OnDisconnected", "OnVehicleFound", "OnVehicleNotFound", "OnVehicleInfoInvalid", "OnVehicleInfoRetrying", "OnVehicleInfoRetrySucceeded", "ForceDisconnect", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class Pmp4 {

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$ForceDisconnect;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ForceDisconnect extends Pmp4 {
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnDisconnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnDisconnected extends Pmp4 {
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleInfoInvalid;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnVehicleInfoInvalid extends Pmp4 {
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleInfoRetrySucceeded;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnVehicleInfoRetrySucceeded extends Pmp4 {
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleInfoRetrying;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnVehicleInfoRetrying extends Pmp4 {
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnConnected;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "vehicleSerial", "", "<init>", "(Ljava/lang/String;)V", "getVehicleSerial", "()Ljava/lang/String;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnConnected extends Pmp4 {
            private final String vehicleSerial;

            public OnConnected(String vehicleSerial) {
                Intrinsics.checkNotNullParameter(vehicleSerial, "vehicleSerial");
                this.vehicleSerial = vehicleSerial;
            }

            public final String getVehicleSerial() {
                return this.vehicleSerial;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnConnectionError;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "errorCode", "", "<init>", "(I)V", "getErrorCode", "()I", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnConnectionError extends Pmp4 {
            private final int errorCode;

            public OnConnectionError(int i) {
                this.errorCode = i;
            }

            public final int getErrorCode() {
                return this.errorCode;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleFound;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "address", "", "<init>", "(Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnVehicleFound extends Pmp4 {
            private final String address;

            public OnVehicleFound(String address) {
                Intrinsics.checkNotNullParameter(address, "address");
                this.address = address;
            }

            public final String getAddress() {
                return this.address;
            }
        }

        /* JADX INFO: compiled from: ConnectionEvent.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4$OnVehicleNotFound;", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp4;", "errorCode", "", "<init>", "(I)V", "getErrorCode", "()I", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnVehicleNotFound extends Pmp4 {
            private final int errorCode;

            public OnVehicleNotFound(int i) {
                this.errorCode = i;
            }

            public final int getErrorCode() {
                return this.errorCode;
            }
        }
    }
}
