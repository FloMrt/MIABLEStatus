package com.piaggio.bike.ui.vehicle.features;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class VehicleFeaturesViewModel_Factory implements Factory<VehicleFeaturesViewModel> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public VehicleFeaturesViewModel get() {
        return newInstance();
    }

    public static VehicleFeaturesViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static VehicleFeaturesViewModel newInstance() {
        return new VehicleFeaturesViewModel();
    }

    private static final class InstanceHolder {
        static final VehicleFeaturesViewModel_Factory INSTANCE = new VehicleFeaturesViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
