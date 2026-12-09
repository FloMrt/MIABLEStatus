package com.piaggio.bike.ui.sos.contact;

import android.content.Context;
import com.piaggio.bike.data.sos.SosManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosContactViewModel_Factory implements Factory<SosContactViewModel> {
    private final Provider<Context> contextProvider;
    private final Provider<SosManager> sosManagerProvider;

    private SosContactViewModel_Factory(Provider<SosManager> sosManagerProvider, Provider<Context> contextProvider) {
        this.sosManagerProvider = sosManagerProvider;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosContactViewModel get() {
        return newInstance(this.sosManagerProvider.get(), this.contextProvider.get());
    }

    public static SosContactViewModel_Factory create(Provider<SosManager> sosManagerProvider, Provider<Context> contextProvider) {
        return new SosContactViewModel_Factory(sosManagerProvider, contextProvider);
    }

    public static SosContactViewModel newInstance(SosManager sosManager, Context context) {
        return new SosContactViewModel(sosManager, context);
    }
}
