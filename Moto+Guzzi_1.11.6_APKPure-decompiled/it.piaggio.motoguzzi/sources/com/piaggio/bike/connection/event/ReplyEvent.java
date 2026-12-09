package com.piaggio.bike.connection.event;

import com.dquid.dquidpmp2.btrouter.commandreply.BTRouterCommandReply;
import com.dquid.dquidpmp2.btrouter.commandreply.GetDevicesListReply;
import com.dquid.dquidpmp2.btrouter.commandreply.ReadAssociatedDeviceTableRowReply;
import com.dquid.dquidpmp2.btrouter.commandreply.ReadSwVersionReply;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplyEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/connection/event/ReplyEvent;", "", "<init>", "()V", "DeviceList", "DeviceFWVersion", "Inquiry", "AbortInquiry", "Pmp2NameChanged", "ReadAssociatedTableRow", "DeleteAssociatedDevice", "EditAssociatedDevice", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReplyEvent {

    /* JADX INFO: compiled from: ReplyEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ReplyEvent$DeviceList;", "", "reply", "Lcom/dquid/dquidpmp2/btrouter/commandreply/GetDevicesListReply;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/commandreply/GetDevicesListReply;)V", "getReply", "()Lcom/dquid/dquidpmp2/btrouter/commandreply/GetDevicesListReply;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeviceList {
        private final GetDevicesListReply reply;

        public DeviceList(GetDevicesListReply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.reply = reply;
        }

        public final GetDevicesListReply getReply() {
            return this.reply;
        }
    }

    /* JADX INFO: compiled from: ReplyEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ReplyEvent$DeviceFWVersion;", "", "reply", "Lcom/dquid/dquidpmp2/btrouter/commandreply/ReadSwVersionReply;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/commandreply/ReadSwVersionReply;)V", "getReply", "()Lcom/dquid/dquidpmp2/btrouter/commandreply/ReadSwVersionReply;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeviceFWVersion {
        private final ReadSwVersionReply reply;

        public DeviceFWVersion(ReadSwVersionReply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.reply = reply;
        }

        public final ReadSwVersionReply getReply() {
            return this.reply;
        }
    }

    /* JADX INFO: compiled from: ReplyEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ReplyEvent$Inquiry;", "", "reply", "Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;)V", "getReply", "()Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Inquiry {
        private final BTRouterCommandReply reply;

        public Inquiry(BTRouterCommandReply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.reply = reply;
        }

        public final BTRouterCommandReply getReply() {
            return this.reply;
        }
    }

    /* JADX INFO: compiled from: ReplyEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ReplyEvent$AbortInquiry;", "", "reply", "Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;)V", "getReply", "()Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AbortInquiry {
        private final BTRouterCommandReply reply;

        public AbortInquiry(BTRouterCommandReply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.reply = reply;
        }

        public final BTRouterCommandReply getReply() {
            return this.reply;
        }
    }

    /* JADX INFO: compiled from: ReplyEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ReplyEvent$Pmp2NameChanged;", "", "reply", "Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;)V", "getReply", "()Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Pmp2NameChanged {
        private final BTRouterCommandReply reply;

        public Pmp2NameChanged(BTRouterCommandReply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.reply = reply;
        }

        public final BTRouterCommandReply getReply() {
            return this.reply;
        }
    }

    /* JADX INFO: compiled from: ReplyEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ReplyEvent$ReadAssociatedTableRow;", "", "reply", "Lcom/dquid/dquidpmp2/btrouter/commandreply/ReadAssociatedDeviceTableRowReply;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/commandreply/ReadAssociatedDeviceTableRowReply;)V", "getReply", "()Lcom/dquid/dquidpmp2/btrouter/commandreply/ReadAssociatedDeviceTableRowReply;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReadAssociatedTableRow {
        private final ReadAssociatedDeviceTableRowReply reply;

        public ReadAssociatedTableRow(ReadAssociatedDeviceTableRowReply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.reply = reply;
        }

        public final ReadAssociatedDeviceTableRowReply getReply() {
            return this.reply;
        }
    }

    /* JADX INFO: compiled from: ReplyEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ReplyEvent$DeleteAssociatedDevice;", "", "reply", "Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;)V", "getReply", "()Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeleteAssociatedDevice {
        private final BTRouterCommandReply reply;

        public DeleteAssociatedDevice(BTRouterCommandReply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.reply = reply;
        }

        public final BTRouterCommandReply getReply() {
            return this.reply;
        }
    }

    /* JADX INFO: compiled from: ReplyEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/ReplyEvent$EditAssociatedDevice;", "", "reply", "Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;)V", "getReply", "()Lcom/dquid/dquidpmp2/btrouter/commandreply/BTRouterCommandReply;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class EditAssociatedDevice {
        private final BTRouterCommandReply reply;

        public EditAssociatedDevice(BTRouterCommandReply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            this.reply = reply;
        }

        public final BTRouterCommandReply getReply() {
            return this.reply;
        }
    }
}
