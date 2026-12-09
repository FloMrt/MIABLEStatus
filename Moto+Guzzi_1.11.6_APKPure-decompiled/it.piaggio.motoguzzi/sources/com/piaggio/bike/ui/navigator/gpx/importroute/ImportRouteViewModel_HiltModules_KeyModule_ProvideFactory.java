package com.piaggio.bike.ui.navigator.gpx.importroute;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class ImportRouteViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static ImportRouteViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ImportRouteViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final ImportRouteViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new ImportRouteViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
