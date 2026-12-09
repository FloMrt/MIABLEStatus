package com.piaggio.bike.ui.sos.receivedevent;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class SosReceivedEventViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static SosReceivedEventViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return SosReceivedEventViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final SosReceivedEventViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new SosReceivedEventViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
