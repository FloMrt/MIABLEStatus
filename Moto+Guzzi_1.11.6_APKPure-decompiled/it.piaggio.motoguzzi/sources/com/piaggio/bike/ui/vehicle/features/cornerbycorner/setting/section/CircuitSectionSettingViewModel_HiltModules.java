package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitSectionSettingViewModel_HiltModules {
    private CircuitSectionSettingViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(CircuitSectionSettingViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(CircuitSectionSettingViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @LazyClassKey(CircuitSectionSettingViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }

        private KeyModule() {
        }
    }
}
