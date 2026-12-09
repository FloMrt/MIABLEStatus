package com.piaggio.bike.ui.home.viewmodel;

import com.piaggio.bike.data.sos.SosManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosHomeViewModel_Factory implements Factory<SosHomeViewModel> {
    private final Provider<SosManager> sosManagerProvider;

    private SosHomeViewModel_Factory(Provider<SosManager> sosManagerProvider) {
        this.sosManagerProvider = sosManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosHomeViewModel get() {
        return newInstance(this.sosManagerProvider.get());
    }

    public static SosHomeViewModel_Factory create(Provider<SosManager> sosManagerProvider) {
        return new SosHomeViewModel_Factory(sosManagerProvider);
    }

    public static SosHomeViewModel newInstance(SosManager sosManager) {
        return new SosHomeViewModel(sosManager);
    }
}
