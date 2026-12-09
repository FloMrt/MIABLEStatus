package com.piaggio.bike.ui.sos.widget;

import com.piaggio.bike.data.sos.SosManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosWidgetViewModel_Factory implements Factory<SosWidgetViewModel> {
    private final Provider<SosManager> sosManagerProvider;

    private SosWidgetViewModel_Factory(Provider<SosManager> sosManagerProvider) {
        this.sosManagerProvider = sosManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosWidgetViewModel get() {
        return newInstance(this.sosManagerProvider.get());
    }

    public static SosWidgetViewModel_Factory create(Provider<SosManager> sosManagerProvider) {
        return new SosWidgetViewModel_Factory(sosManagerProvider);
    }

    public static SosWidgetViewModel newInstance(SosManager sosManager) {
        return new SosWidgetViewModel(sosManager);
    }
}
