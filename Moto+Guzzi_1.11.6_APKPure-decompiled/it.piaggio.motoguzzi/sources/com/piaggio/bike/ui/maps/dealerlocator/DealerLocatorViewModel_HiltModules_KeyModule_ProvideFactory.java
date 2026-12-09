package com.piaggio.bike.ui.maps.dealerlocator;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class DealerLocatorViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static DealerLocatorViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return DealerLocatorViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final DealerLocatorViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new DealerLocatorViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
