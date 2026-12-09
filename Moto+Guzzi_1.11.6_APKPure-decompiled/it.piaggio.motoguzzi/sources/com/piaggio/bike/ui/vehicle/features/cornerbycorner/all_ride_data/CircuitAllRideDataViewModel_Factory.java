package com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data;

import com.piaggio.bike.data.manager.CornerByCornerManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitAllRideDataViewModel_Factory implements Factory<CircuitAllRideDataViewModel> {
    private final Provider<CornerByCornerManager> cornerManagerProvider;

    private CircuitAllRideDataViewModel_Factory(Provider<CornerByCornerManager> cornerManagerProvider) {
        this.cornerManagerProvider = cornerManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitAllRideDataViewModel get() {
        return newInstance(this.cornerManagerProvider.get());
    }

    public static CircuitAllRideDataViewModel_Factory create(Provider<CornerByCornerManager> cornerManagerProvider) {
        return new CircuitAllRideDataViewModel_Factory(cornerManagerProvider);
    }

    public static CircuitAllRideDataViewModel newInstance(CornerByCornerManager cornerManager) {
        return new CircuitAllRideDataViewModel(cornerManager);
    }
}
