package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting;

import com.piaggio.bike.data.manager.CornerByCornerManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitSettingViewModel_Factory implements Factory<CircuitSettingViewModel> {
    private final Provider<CornerByCornerManager> cornerManagerProvider;

    private CircuitSettingViewModel_Factory(Provider<CornerByCornerManager> cornerManagerProvider) {
        this.cornerManagerProvider = cornerManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitSettingViewModel get() {
        return newInstance(this.cornerManagerProvider.get());
    }

    public static CircuitSettingViewModel_Factory create(Provider<CornerByCornerManager> cornerManagerProvider) {
        return new CircuitSettingViewModel_Factory(cornerManagerProvider);
    }

    public static CircuitSettingViewModel newInstance(CornerByCornerManager cornerManager) {
        return new CircuitSettingViewModel(cornerManager);
    }
}
