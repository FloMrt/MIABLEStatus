package com.piaggio.bike.ui.sos.sentevent;

import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.sos.SosManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosSentEventViewModel_Factory implements Factory<SosSentEventViewModel> {
    private final Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider;
    private final Provider<SosManager> sosManagerProvider;

    private SosSentEventViewModel_Factory(Provider<SosManager> sosManagerProvider, Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider) {
        this.sosManagerProvider = sosManagerProvider;
        this.navigatorLicenseManagerProvider = navigatorLicenseManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosSentEventViewModel get() {
        return newInstance(this.sosManagerProvider.get(), this.navigatorLicenseManagerProvider.get());
    }

    public static SosSentEventViewModel_Factory create(Provider<SosManager> sosManagerProvider, Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider) {
        return new SosSentEventViewModel_Factory(sosManagerProvider, navigatorLicenseManagerProvider);
    }

    public static SosSentEventViewModel newInstance(SosManager sosManager, NavigatorLicenseManager navigatorLicenseManager) {
        return new SosSentEventViewModel(sosManager, navigatorLicenseManager);
    }
}
