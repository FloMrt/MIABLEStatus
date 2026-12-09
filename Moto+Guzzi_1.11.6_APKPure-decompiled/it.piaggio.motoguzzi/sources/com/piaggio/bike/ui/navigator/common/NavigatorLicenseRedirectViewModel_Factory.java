package com.piaggio.bike.ui.navigator.common;

import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorLicenseRedirectViewModel_Factory implements Factory<NavigatorLicenseRedirectViewModel> {
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;
    private final Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider;

    private NavigatorLicenseRedirectViewModel_Factory(Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        this.navigatorLicenseManagerProvider = navigatorLicenseManagerProvider;
        this.ioDispatcherProvider = ioDispatcherProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorLicenseRedirectViewModel get() {
        return newInstance(this.navigatorLicenseManagerProvider.get(), this.ioDispatcherProvider.get());
    }

    public static NavigatorLicenseRedirectViewModel_Factory create(Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        return new NavigatorLicenseRedirectViewModel_Factory(navigatorLicenseManagerProvider, ioDispatcherProvider);
    }

    public static NavigatorLicenseRedirectViewModel newInstance(NavigatorLicenseManager navigatorLicenseManager, CoroutineDispatcher ioDispatcher) {
        return new NavigatorLicenseRedirectViewModel(navigatorLicenseManager, ioDispatcher);
    }
}
