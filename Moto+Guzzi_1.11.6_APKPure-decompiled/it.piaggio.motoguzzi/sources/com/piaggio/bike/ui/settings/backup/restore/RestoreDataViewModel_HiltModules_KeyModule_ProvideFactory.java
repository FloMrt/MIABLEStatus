package com.piaggio.bike.ui.settings.backup.restore;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class RestoreDataViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static RestoreDataViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return RestoreDataViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final RestoreDataViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new RestoreDataViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
