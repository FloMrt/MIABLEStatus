package com.piaggio.bike.data.events;

import com.piaggio.bike.data.vehicle.BaseVehicleData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleManagerEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/piaggio/bike/data/events/VehicleManagerEvent;", "", "<init>", "()V", "OnDataUpdated", "OnLowLatencyDataUpdated", "OnVehicleFall", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleManagerEvent {

    /* JADX INFO: compiled from: VehicleManagerEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/events/VehicleManagerEvent$OnDataUpdated;", "", "vehicleData", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "<init>", "(Lcom/piaggio/bike/data/vehicle/BaseVehicleData;)V", "getVehicleData", "()Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnDataUpdated {
        private final BaseVehicleData vehicleData;

        public OnDataUpdated(BaseVehicleData vehicleData) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            this.vehicleData = vehicleData;
        }

        public final BaseVehicleData getVehicleData() {
            return this.vehicleData;
        }
    }

    /* JADX INFO: compiled from: VehicleManagerEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/events/VehicleManagerEvent$OnLowLatencyDataUpdated;", "", "vehicleData", "Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "<init>", "(Lcom/piaggio/bike/data/vehicle/BaseVehicleData;)V", "getVehicleData", "()Lcom/piaggio/bike/data/vehicle/BaseVehicleData;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnLowLatencyDataUpdated {
        private final BaseVehicleData vehicleData;

        public OnLowLatencyDataUpdated(BaseVehicleData vehicleData) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            this.vehicleData = vehicleData;
        }

        public final BaseVehicleData getVehicleData() {
            return this.vehicleData;
        }
    }

    /* JADX INFO: compiled from: VehicleManagerEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/events/VehicleManagerEvent$OnVehicleFall;", "", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnVehicleFall {
        public static final OnVehicleFall INSTANCE = new OnVehicleFall();

        private OnVehicleFall() {
        }
    }
}
