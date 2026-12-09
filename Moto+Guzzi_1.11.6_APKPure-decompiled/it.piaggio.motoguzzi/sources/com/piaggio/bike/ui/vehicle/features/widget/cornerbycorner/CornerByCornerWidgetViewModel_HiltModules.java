package com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* JADX INFO: loaded from: classes4.dex */
public final class CornerByCornerWidgetViewModel_HiltModules {
    private CornerByCornerWidgetViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(CornerByCornerWidgetViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(CornerByCornerWidgetViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @LazyClassKey(CornerByCornerWidgetViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }

        private KeyModule() {
        }
    }
}
