package com.piaggio.bike.data.sos;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosNotificationManagerImpl_Factory implements Factory<SosNotificationManagerImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<SosManager> sosManagerProvider;

    private SosNotificationManagerImpl_Factory(Provider<Context> contextProvider, Provider<SosManager> sosManagerProvider) {
        this.contextProvider = contextProvider;
        this.sosManagerProvider = sosManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosNotificationManagerImpl get() {
        return newInstance(this.contextProvider.get(), this.sosManagerProvider.get());
    }

    public static SosNotificationManagerImpl_Factory create(Provider<Context> contextProvider, Provider<SosManager> sosManagerProvider) {
        return new SosNotificationManagerImpl_Factory(contextProvider, sosManagerProvider);
    }

    public static SosNotificationManagerImpl newInstance(Context context, SosManager sosManager) {
        return new SosNotificationManagerImpl(context, sosManager);
    }
}
