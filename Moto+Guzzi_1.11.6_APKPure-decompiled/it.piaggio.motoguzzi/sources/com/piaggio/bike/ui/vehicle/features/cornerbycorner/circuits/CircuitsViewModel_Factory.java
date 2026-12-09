package com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits;

import com.piaggio.bike.data.manager.CornerByCornerManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitsViewModel_Factory implements Factory<CircuitsViewModel> {
    private final Provider<CornerByCornerManager> cornerByCornerManagerProvider;

    private CircuitsViewModel_Factory(Provider<CornerByCornerManager> cornerByCornerManagerProvider) {
        this.cornerByCornerManagerProvider = cornerByCornerManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitsViewModel get() {
        return newInstance(this.cornerByCornerManagerProvider.get());
    }

    public static CircuitsViewModel_Factory create(Provider<CornerByCornerManager> cornerByCornerManagerProvider) {
        return new CircuitsViewModel_Factory(cornerByCornerManagerProvider);
    }

    public static CircuitsViewModel newInstance(CornerByCornerManager cornerByCornerManager) {
        return new CircuitsViewModel(cornerByCornerManager);
    }
}
