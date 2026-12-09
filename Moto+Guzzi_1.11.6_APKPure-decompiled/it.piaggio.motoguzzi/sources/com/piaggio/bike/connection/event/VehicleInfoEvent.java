package com.piaggio.bike.connection.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VehicleInfoEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/connection/event/VehicleInfoEvent;", "", "<init>", "()V", "OnVehicleInfoUpdated", "Lcom/piaggio/bike/connection/event/VehicleInfoEvent$OnVehicleInfoUpdated;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VehicleInfoEvent {
    public /* synthetic */ VehicleInfoEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private VehicleInfoEvent() {
    }

    /* JADX INFO: compiled from: VehicleInfoEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/connection/event/VehicleInfoEvent$OnVehicleInfoUpdated;", "Lcom/piaggio/bike/connection/event/VehicleInfoEvent;", "<init>", "()V", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnVehicleInfoUpdated extends VehicleInfoEvent {
        public OnVehicleInfoUpdated() {
            super(null);
        }
    }
}
