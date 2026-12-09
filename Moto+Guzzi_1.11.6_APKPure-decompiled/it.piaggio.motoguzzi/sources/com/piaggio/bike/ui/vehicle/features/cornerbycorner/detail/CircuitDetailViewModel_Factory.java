package com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail;

import com.piaggio.bike.data.manager.CornerByCornerManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitDetailViewModel_Factory implements Factory<CircuitDetailViewModel> {
    private final Provider<CornerByCornerManager> cornerManagerProvider;

    private CircuitDetailViewModel_Factory(Provider<CornerByCornerManager> cornerManagerProvider) {
        this.cornerManagerProvider = cornerManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitDetailViewModel get() {
        return newInstance(this.cornerManagerProvider.get());
    }

    public static CircuitDetailViewModel_Factory create(Provider<CornerByCornerManager> cornerManagerProvider) {
        return new CircuitDetailViewModel_Factory(cornerManagerProvider);
    }

    public static CircuitDetailViewModel newInstance(CornerByCornerManager cornerManager) {
        return new CircuitDetailViewModel(cornerManager);
    }
}
