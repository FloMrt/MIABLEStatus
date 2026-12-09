package com.piaggio.bike.ui.sos.widget;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class SosWidgetViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<Boolean> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Boolean get() {
        return Boolean.valueOf(provide());
    }

    public static SosWidgetViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return SosWidgetViewModel_HiltModules.KeyModule.provide();
    }

    private static final class InstanceHolder {
        static final SosWidgetViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new SosWidgetViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
