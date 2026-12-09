package com.piaggio.bike.ui.navigator.gpx.routes;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class GpxRoutesViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static GpxRoutesViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return GpxRoutesViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final GpxRoutesViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new GpxRoutesViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
