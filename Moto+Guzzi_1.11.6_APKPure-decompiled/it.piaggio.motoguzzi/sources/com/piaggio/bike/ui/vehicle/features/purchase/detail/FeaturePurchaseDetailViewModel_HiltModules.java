package com.piaggio.bike.ui.vehicle.features.purchase.detail;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* JADX INFO: loaded from: classes4.dex */
public final class FeaturePurchaseDetailViewModel_HiltModules {
    private FeaturePurchaseDetailViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(FeaturePurchaseDetailViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(FeaturePurchaseDetailViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @LazyClassKey(FeaturePurchaseDetailViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }

        private KeyModule() {
        }
    }
}
