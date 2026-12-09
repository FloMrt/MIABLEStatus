package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section;

import com.piaggio.bike.data.manager.CornerByCornerManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitSectionSettingViewModel_Factory implements Factory<CircuitSectionSettingViewModel> {
    private final Provider<CornerByCornerManager> cornerManagerProvider;

    private CircuitSectionSettingViewModel_Factory(Provider<CornerByCornerManager> cornerManagerProvider) {
        this.cornerManagerProvider = cornerManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitSectionSettingViewModel get() {
        return newInstance(this.cornerManagerProvider.get());
    }

    public static CircuitSectionSettingViewModel_Factory create(Provider<CornerByCornerManager> cornerManagerProvider) {
        return new CircuitSectionSettingViewModel_Factory(cornerManagerProvider);
    }

    public static CircuitSectionSettingViewModel newInstance(CornerByCornerManager cornerManager) {
        return new CircuitSectionSettingViewModel(cornerManager);
    }
}
