package com.piaggio.bike.ui.maps.detail;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class MapDetailViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static MapDetailViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return MapDetailViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final MapDetailViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new MapDetailViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
