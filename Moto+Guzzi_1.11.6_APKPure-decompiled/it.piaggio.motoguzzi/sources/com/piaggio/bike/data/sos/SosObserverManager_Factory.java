package com.piaggio.bike.data.sos;

import android.content.Context;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosObserverManager_Factory implements Factory<SosObserverManager> {
    private final Provider<Context> contextProvider;
    private final Provider<SosManager> sosManagerProvider;
    private final Provider<SosNotificationManager> sosNotificationManagerProvider;
    private final Provider<SosSoundAlertManager> sosSoundAlertManagerProvider;

    private SosObserverManager_Factory(Provider<Context> contextProvider, Provider<SosManager> sosManagerProvider, Provider<SosSoundAlertManager> sosSoundAlertManagerProvider, Provider<SosNotificationManager> sosNotificationManagerProvider) {
        this.contextProvider = contextProvider;
        this.sosManagerProvider = sosManagerProvider;
        this.sosSoundAlertManagerProvider = sosSoundAlertManagerProvider;
        this.sosNotificationManagerProvider = sosNotificationManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosObserverManager get() {
        return newInstance(this.contextProvider.get(), DoubleCheck.lazy((Provider) this.sosManagerProvider), DoubleCheck.lazy((Provider) this.sosSoundAlertManagerProvider), DoubleCheck.lazy((Provider) this.sosNotificationManagerProvider));
    }

    public static SosObserverManager_Factory create(Provider<Context> contextProvider, Provider<SosManager> sosManagerProvider, Provider<SosSoundAlertManager> sosSoundAlertManagerProvider, Provider<SosNotificationManager> sosNotificationManagerProvider) {
        return new SosObserverManager_Factory(contextProvider, sosManagerProvider, sosSoundAlertManagerProvider, sosNotificationManagerProvider);
    }

    public static SosObserverManager newInstance(Context context, Lazy<SosManager> sosManager, Lazy<SosSoundAlertManager> sosSoundAlertManager, Lazy<SosNotificationManager> sosNotificationManager) {
        return new SosObserverManager(context, sosManager, sosSoundAlertManager, sosNotificationManager);
    }
}
