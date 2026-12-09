package com.piaggio.bike.ui.sos.sentevent;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class SosSentEventViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static SosSentEventViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return SosSentEventViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final SosSentEventViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new SosSentEventViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
