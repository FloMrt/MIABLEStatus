package com.piaggio.bike.ui.navigator.main;

import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorLicenseViewModel_Factory implements Factory<NavigatorLicenseViewModel> {
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;
    private final Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider;

    private NavigatorLicenseViewModel_Factory(Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        this.navigatorLicenseManagerProvider = navigatorLicenseManagerProvider;
        this.ioDispatcherProvider = ioDispatcherProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorLicenseViewModel get() {
        return newInstance(this.navigatorLicenseManagerProvider.get(), this.ioDispatcherProvider.get());
    }

    public static NavigatorLicenseViewModel_Factory create(Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        return new NavigatorLicenseViewModel_Factory(navigatorLicenseManagerProvider, ioDispatcherProvider);
    }

    public static NavigatorLicenseViewModel newInstance(NavigatorLicenseManager navigatorLicenseManager, CoroutineDispatcher ioDispatcher) {
        return new NavigatorLicenseViewModel(navigatorLicenseManager, ioDispatcher);
    }
}
