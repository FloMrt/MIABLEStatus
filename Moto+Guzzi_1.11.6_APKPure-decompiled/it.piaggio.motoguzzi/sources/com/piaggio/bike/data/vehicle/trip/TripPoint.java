package com.piaggio.bike.data.vehicle.trip;

import com.piaggio.bike.data.backupdata.backuper.TripsBackuper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/data/vehicle/trip/TripPoint;", "", TripsBackuper.KEY_TRIP_DATA, "Lcom/piaggio/bike/data/vehicle/trip/TripLiveSampling;", "coord", "Lcom/piaggio/bike/data/vehicle/trip/TripCoordinate;", "<init>", "(Lcom/piaggio/bike/data/vehicle/trip/TripLiveSampling;Lcom/piaggio/bike/data/vehicle/trip/TripCoordinate;)V", "getTripData", "()Lcom/piaggio/bike/data/vehicle/trip/TripLiveSampling;", "getCoord", "()Lcom/piaggio/bike/data/vehicle/trip/TripCoordinate;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripPoint {
    private final TripCoordinate coord;
    private final TripLiveSampling tripData;

    public TripPoint(TripLiveSampling tripData, TripCoordinate coord) {
        Intrinsics.checkNotNullParameter(tripData, "tripData");
        Intrinsics.checkNotNullParameter(coord, "coord");
        this.tripData = tripData;
        this.coord = coord;
    }

    public final TripCoordinate getCoord() {
        return this.coord;
    }

    public final TripLiveSampling getTripData() {
        return this.tripData;
    }
}
