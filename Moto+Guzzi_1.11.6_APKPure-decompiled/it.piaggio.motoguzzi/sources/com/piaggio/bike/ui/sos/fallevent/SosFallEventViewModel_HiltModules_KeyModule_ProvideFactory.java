package com.piaggio.bike.ui.sos.fallevent;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class SosFallEventViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static SosFallEventViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return SosFallEventViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final SosFallEventViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new SosFallEventViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
