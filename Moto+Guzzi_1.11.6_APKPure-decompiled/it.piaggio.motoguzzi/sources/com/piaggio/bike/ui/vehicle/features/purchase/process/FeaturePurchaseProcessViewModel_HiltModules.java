package com.piaggio.bike.ui.vehicle.features.purchase.process;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* JADX INFO: loaded from: classes4.dex */
public final class FeaturePurchaseProcessViewModel_HiltModules {
    private FeaturePurchaseProcessViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(FeaturePurchaseProcessViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(FeaturePurchaseProcessViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @LazyClassKey(FeaturePurchaseProcessViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }

        private KeyModule() {
        }
    }
}
