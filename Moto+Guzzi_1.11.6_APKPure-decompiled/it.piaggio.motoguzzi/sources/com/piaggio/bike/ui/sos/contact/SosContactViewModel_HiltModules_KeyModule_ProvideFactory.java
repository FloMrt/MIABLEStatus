package com.piaggio.bike.ui.sos.contact;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class SosContactViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static SosContactViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return SosContactViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final SosContactViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new SosContactViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
