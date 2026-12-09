package com.piaggio.bike.ui.sos.fallevent;

import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.data.sos.SosNotificationManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosFallEventViewModel_Factory implements Factory<SosFallEventViewModel> {
    private final Provider<SosManager> sosManagerProvider;
    private final Provider<SosNotificationManager> sosNotificationManagerProvider;

    private SosFallEventViewModel_Factory(Provider<SosManager> sosManagerProvider, Provider<SosNotificationManager> sosNotificationManagerProvider) {
        this.sosManagerProvider = sosManagerProvider;
        this.sosNotificationManagerProvider = sosNotificationManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosFallEventViewModel get() {
        return newInstance(this.sosManagerProvider.get(), this.sosNotificationManagerProvider.get());
    }

    public static SosFallEventViewModel_Factory create(Provider<SosManager> sosManagerProvider, Provider<SosNotificationManager> sosNotificationManagerProvider) {
        return new SosFallEventViewModel_Factory(sosManagerProvider, sosNotificationManagerProvider);
    }

    public static SosFallEventViewModel newInstance(SosManager sosManager, SosNotificationManager sosNotificationManager) {
        return new SosFallEventViewModel(sosManager, sosNotificationManager);
    }
}
