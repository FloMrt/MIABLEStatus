package com.piaggio.bike.ui.sos.setasprimary;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class SosSetAsPrimaryContactViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static SosSetAsPrimaryContactViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return SosSetAsPrimaryContactViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final SosSetAsPrimaryContactViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new SosSetAsPrimaryContactViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
