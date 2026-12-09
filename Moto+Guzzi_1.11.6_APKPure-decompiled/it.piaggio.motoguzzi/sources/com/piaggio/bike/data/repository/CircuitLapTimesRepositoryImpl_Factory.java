package com.piaggio.bike.data.repository;

import com.piaggio.bike.database.dao.VehicleLapTimesDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitLapTimesRepositoryImpl_Factory implements Factory<CircuitLapTimesRepositoryImpl> {
    private final Provider<VehicleLapTimesDao> vehicleLapTimesDaoProvider;

    private CircuitLapTimesRepositoryImpl_Factory(Provider<VehicleLapTimesDao> vehicleLapTimesDaoProvider) {
        this.vehicleLapTimesDaoProvider = vehicleLapTimesDaoProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitLapTimesRepositoryImpl get() {
        return newInstance(this.vehicleLapTimesDaoProvider.get());
    }

    public static CircuitLapTimesRepositoryImpl_Factory create(Provider<VehicleLapTimesDao> vehicleLapTimesDaoProvider) {
        return new CircuitLapTimesRepositoryImpl_Factory(vehicleLapTimesDaoProvider);
    }

    public static CircuitLapTimesRepositoryImpl newInstance(VehicleLapTimesDao vehicleLapTimesDao) {
        return new CircuitLapTimesRepositoryImpl(vehicleLapTimesDao);
    }
}
