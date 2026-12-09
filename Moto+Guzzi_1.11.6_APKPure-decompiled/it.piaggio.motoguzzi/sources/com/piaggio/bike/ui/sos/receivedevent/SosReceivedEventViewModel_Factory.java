package com.piaggio.bike.ui.sos.receivedevent;

import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.sos.SosManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosReceivedEventViewModel_Factory implements Factory<SosReceivedEventViewModel> {
    private final Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider;
    private final Provider<SosManager> sosManagerProvider;

    private SosReceivedEventViewModel_Factory(Provider<SosManager> sosManagerProvider, Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider) {
        this.sosManagerProvider = sosManagerProvider;
        this.navigatorLicenseManagerProvider = navigatorLicenseManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosReceivedEventViewModel get() {
        return newInstance(this.sosManagerProvider.get(), this.navigatorLicenseManagerProvider.get());
    }

    public static SosReceivedEventViewModel_Factory create(Provider<SosManager> sosManagerProvider, Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider) {
        return new SosReceivedEventViewModel_Factory(sosManagerProvider, navigatorLicenseManagerProvider);
    }

    public static SosReceivedEventViewModel newInstance(SosManager sosManager, NavigatorLicenseManager navigatorLicenseManager) {
        return new SosReceivedEventViewModel(sosManager, navigatorLicenseManager);
    }
}
