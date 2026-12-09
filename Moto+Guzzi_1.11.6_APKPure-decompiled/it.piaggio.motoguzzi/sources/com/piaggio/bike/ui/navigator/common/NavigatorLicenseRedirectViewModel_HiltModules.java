package com.piaggio.bike.ui.navigator.common;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.LazyClassKey;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorLicenseRedirectViewModel_HiltModules {
    private NavigatorLicenseRedirectViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @LazyClassKey(NavigatorLicenseRedirectViewModel.class)
        @Binds
        @IntoMap
        public abstract ViewModel binds(NavigatorLicenseRedirectViewModel vm);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @LazyClassKey(NavigatorLicenseRedirectViewModel.class)
        @IntoMap
        public static boolean provide() {
            return true;
        }

        private KeyModule() {
        }
    }
}
