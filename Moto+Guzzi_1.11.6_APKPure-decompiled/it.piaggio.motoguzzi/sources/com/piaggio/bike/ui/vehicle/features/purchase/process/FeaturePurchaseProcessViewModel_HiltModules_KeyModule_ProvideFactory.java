package com.piaggio.bike.ui.vehicle.features.purchase.process;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class FeaturePurchaseProcessViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static FeaturePurchaseProcessViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return FeaturePurchaseProcessViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final FeaturePurchaseProcessViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new FeaturePurchaseProcessViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
