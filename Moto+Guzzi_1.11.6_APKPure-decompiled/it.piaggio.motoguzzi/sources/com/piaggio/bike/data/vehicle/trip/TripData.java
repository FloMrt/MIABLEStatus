package com.piaggio.bike.data.vehicle.trip;

import com.piaggio.bike.data.vehicle.VehicleModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/data/vehicle/trip/TripData;", "", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "<init>", "(Lcom/piaggio/bike/data/vehicle/VehicleModel;)V", "getVehicleModel", "()Lcom/piaggio/bike/data/vehicle/VehicleModel;", "startingTimestamp", "", "getStartingTimestamp", "()D", "setStartingTimestamp", "(D)V", "originalPositionSamplingList", "", "Lcom/piaggio/bike/data/vehicle/trip/TripCoordinate;", "getOriginalPositionSamplingList", "()Ljava/util/List;", "setOriginalPositionSamplingList", "(Ljava/util/List;)V", "tripPoints", "", "Lcom/piaggio/bike/data/vehicle/trip/TripPoint;", "getTripPoints", "()Ljava/util/Map;", "setTripPoints", "(Ljava/util/Map;)V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripData {
    private List<TripCoordinate> originalPositionSamplingList;
    private double startingTimestamp;
    private Map<Double, TripPoint> tripPoints;
    private final VehicleModel vehicleModel;

    public TripData(VehicleModel vehicleModel) {
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        this.vehicleModel = vehicleModel;
    }

    public final VehicleModel getVehicleModel() {
        return this.vehicleModel;
    }

    public final double getStartingTimestamp() {
        return this.startingTimestamp;
    }

    public final void setStartingTimestamp(double d) {
        this.startingTimestamp = d;
    }

    public final List<TripCoordinate> getOriginalPositionSamplingList() {
        return this.originalPositionSamplingList;
    }

    public final void setOriginalPositionSamplingList(List<TripCoordinate> list) {
        this.originalPositionSamplingList = list;
    }

    public final Map<Double, TripPoint> getTripPoints() {
        return this.tripPoints;
    }

    public final void setTripPoints(Map<Double, TripPoint> map) {
        this.tripPoints = map;
    }
}
