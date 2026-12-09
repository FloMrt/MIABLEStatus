package com.piaggio.bike.ui.navigator.purchase;

import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorPurchaseViewModel_Factory implements Factory<NavigatorPurchaseViewModel> {
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;
    private final Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider;

    private NavigatorPurchaseViewModel_Factory(Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        this.navigatorLicenseManagerProvider = navigatorLicenseManagerProvider;
        this.ioDispatcherProvider = ioDispatcherProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorPurchaseViewModel get() {
        return newInstance(this.navigatorLicenseManagerProvider.get(), this.ioDispatcherProvider.get());
    }

    public static NavigatorPurchaseViewModel_Factory create(Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        return new NavigatorPurchaseViewModel_Factory(navigatorLicenseManagerProvider, ioDispatcherProvider);
    }

    public static NavigatorPurchaseViewModel newInstance(NavigatorLicenseManager navigatorLicenseManager, CoroutineDispatcher ioDispatcher) {
        return new NavigatorPurchaseViewModel(navigatorLicenseManager, ioDispatcher);
    }
}
