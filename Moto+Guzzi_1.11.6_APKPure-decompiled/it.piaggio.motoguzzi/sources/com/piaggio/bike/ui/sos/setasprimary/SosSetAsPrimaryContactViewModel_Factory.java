package com.piaggio.bike.ui.sos.setasprimary;

import com.piaggio.bike.data.sos.SosManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosSetAsPrimaryContactViewModel_Factory implements Factory<SosSetAsPrimaryContactViewModel> {
    private final Provider<SosManager> sosManagerProvider;

    private SosSetAsPrimaryContactViewModel_Factory(Provider<SosManager> sosManagerProvider) {
        this.sosManagerProvider = sosManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosSetAsPrimaryContactViewModel get() {
        return newInstance(this.sosManagerProvider.get());
    }

    public static SosSetAsPrimaryContactViewModel_Factory create(Provider<SosManager> sosManagerProvider) {
        return new SosSetAsPrimaryContactViewModel_Factory(sosManagerProvider);
    }

    public static SosSetAsPrimaryContactViewModel newInstance(SosManager sosManager) {
        return new SosSetAsPrimaryContactViewModel(sosManager);
    }
}
