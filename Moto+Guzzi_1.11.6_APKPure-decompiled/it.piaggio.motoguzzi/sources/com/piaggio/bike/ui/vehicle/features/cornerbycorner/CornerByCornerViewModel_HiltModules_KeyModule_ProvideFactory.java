package com.piaggio.bike.ui.vehicle.features.cornerbycorner;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class CornerByCornerViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static CornerByCornerViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CornerByCornerViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final CornerByCornerViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new CornerByCornerViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
