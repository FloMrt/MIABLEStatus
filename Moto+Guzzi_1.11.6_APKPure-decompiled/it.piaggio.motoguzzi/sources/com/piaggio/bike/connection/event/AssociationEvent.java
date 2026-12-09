package com.piaggio.bike.connection.event;

import com.dquid.dquidpmp2.btrouter.event.DeviceAssociationEnd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssociationEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/piaggio/bike/connection/event/AssociationEvent;", "", "<init>", "()V", "OnAssociationEnd", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AssociationEvent {

    /* JADX INFO: compiled from: AssociationEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/AssociationEvent$OnAssociationEnd;", "", "deviceAssociationEnd", "Lcom/dquid/dquidpmp2/btrouter/event/DeviceAssociationEnd;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/event/DeviceAssociationEnd;)V", "getDeviceAssociationEnd", "()Lcom/dquid/dquidpmp2/btrouter/event/DeviceAssociationEnd;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnAssociationEnd {
        private final DeviceAssociationEnd deviceAssociationEnd;

        public OnAssociationEnd(DeviceAssociationEnd deviceAssociationEnd) {
            Intrinsics.checkNotNullParameter(deviceAssociationEnd, "deviceAssociationEnd");
            this.deviceAssociationEnd = deviceAssociationEnd;
        }

        public final DeviceAssociationEnd getDeviceAssociationEnd() {
            return this.deviceAssociationEnd;
        }
    }
}
