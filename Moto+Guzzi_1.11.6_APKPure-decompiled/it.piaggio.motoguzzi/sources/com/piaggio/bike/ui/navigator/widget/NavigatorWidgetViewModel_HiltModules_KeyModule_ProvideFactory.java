package com.piaggio.bike.ui.navigator.widget;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorWidgetViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static NavigatorWidgetViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return NavigatorWidgetViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final NavigatorWidgetViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new NavigatorWidgetViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
