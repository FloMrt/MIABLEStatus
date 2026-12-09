package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitSectionSettingViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static CircuitSectionSettingViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CircuitSectionSettingViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final CircuitSectionSettingViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new CircuitSectionSettingViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
