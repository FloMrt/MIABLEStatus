package com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitDetailViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static CircuitDetailViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CircuitDetailViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final CircuitDetailViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new CircuitDetailViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
