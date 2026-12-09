package com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitAllRideDataViewModel_HiltModules {
    private CircuitAllRideDataViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(CircuitAllRideDataViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(CircuitAllRideDataViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @LazyClassKey(CircuitAllRideDataViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }

        private KeyModule() {
        }
    }
}
