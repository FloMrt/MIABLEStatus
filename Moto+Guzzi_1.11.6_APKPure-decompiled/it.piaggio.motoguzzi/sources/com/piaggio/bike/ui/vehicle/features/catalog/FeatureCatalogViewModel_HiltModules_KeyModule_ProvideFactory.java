package com.piaggio.bike.ui.vehicle.features.catalog;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class FeatureCatalogViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static FeatureCatalogViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return FeatureCatalogViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final FeatureCatalogViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new FeatureCatalogViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
