package com.piaggio.bike.ui.sos.request;

import com.piaggio.bike.data.sos.SosManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosRequestViewModel_Factory implements Factory<SosRequestViewModel> {
    private final Provider<SosManager> sosManagerProvider;

    private SosRequestViewModel_Factory(Provider<SosManager> sosManagerProvider) {
        this.sosManagerProvider = sosManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosRequestViewModel get() {
        return newInstance(this.sosManagerProvider.get());
    }

    public static SosRequestViewModel_Factory create(Provider<SosManager> sosManagerProvider) {
        return new SosRequestViewModel_Factory(sosManagerProvider);
    }

    public static SosRequestViewModel newInstance(SosManager sosManager) {
        return new SosRequestViewModel(sosManager);
    }
}
