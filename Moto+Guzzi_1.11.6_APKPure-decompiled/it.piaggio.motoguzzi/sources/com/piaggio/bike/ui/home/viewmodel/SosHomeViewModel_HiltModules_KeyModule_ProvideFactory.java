package com.piaggio.bike.ui.home.viewmodel;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class SosHomeViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static SosHomeViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return SosHomeViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final SosHomeViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new SosHomeViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
