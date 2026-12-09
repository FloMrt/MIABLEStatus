package com.piaggio.bike.ui.vehicle.features;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class VehicleFeaturesViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static VehicleFeaturesViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return VehicleFeaturesViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final VehicleFeaturesViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new VehicleFeaturesViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
