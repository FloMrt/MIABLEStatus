package com.piaggio.bike.ui.navigator.purchase;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorPurchaseViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static NavigatorPurchaseViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return NavigatorPurchaseViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final NavigatorPurchaseViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new NavigatorPurchaseViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
