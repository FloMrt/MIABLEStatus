package com.piaggio.bike.data.sos;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosSoundAlertManagerImpl_Factory implements Factory<SosSoundAlertManagerImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<SosManager> sosManagerProvider;

    private SosSoundAlertManagerImpl_Factory(Provider<Context> contextProvider, Provider<SosManager> sosManagerProvider) {
        this.contextProvider = contextProvider;
        this.sosManagerProvider = sosManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosSoundAlertManagerImpl get() {
        return newInstance(this.contextProvider.get(), this.sosManagerProvider.get());
    }

    public static SosSoundAlertManagerImpl_Factory create(Provider<Context> contextProvider, Provider<SosManager> sosManagerProvider) {
        return new SosSoundAlertManagerImpl_Factory(contextProvider, sosManagerProvider);
    }

    public static SosSoundAlertManagerImpl newInstance(Context context, SosManager sosManager) {
        return new SosSoundAlertManagerImpl(context, sosManager);
    }
}
