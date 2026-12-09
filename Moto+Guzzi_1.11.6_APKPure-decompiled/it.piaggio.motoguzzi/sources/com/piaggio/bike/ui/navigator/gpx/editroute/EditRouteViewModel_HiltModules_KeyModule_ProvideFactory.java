package com.piaggio.bike.ui.navigator.gpx.editroute;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class EditRouteViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static EditRouteViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return EditRouteViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final EditRouteViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new EditRouteViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
