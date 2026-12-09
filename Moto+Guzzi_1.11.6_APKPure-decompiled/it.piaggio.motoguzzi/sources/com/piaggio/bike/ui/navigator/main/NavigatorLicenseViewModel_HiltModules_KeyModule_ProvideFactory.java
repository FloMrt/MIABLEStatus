package com.piaggio.bike.ui.navigator.main;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorLicenseViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static NavigatorLicenseViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return NavigatorLicenseViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final NavigatorLicenseViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new NavigatorLicenseViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
