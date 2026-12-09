package com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitAllRideDataViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static CircuitAllRideDataViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return CircuitAllRideDataViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final CircuitAllRideDataViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new CircuitAllRideDataViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
