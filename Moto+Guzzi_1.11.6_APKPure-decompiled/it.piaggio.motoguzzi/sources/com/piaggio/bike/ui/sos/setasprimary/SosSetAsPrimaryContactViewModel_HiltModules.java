package com.piaggio.bike.ui.sos.setasprimary;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* JADX INFO: loaded from: classes4.dex */
public final class SosSetAsPrimaryContactViewModel_HiltModules {
    private SosSetAsPrimaryContactViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(SosSetAsPrimaryContactViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(SosSetAsPrimaryContactViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @LazyClassKey(SosSetAsPrimaryContactViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }

        private KeyModule() {
        }
    }
}
