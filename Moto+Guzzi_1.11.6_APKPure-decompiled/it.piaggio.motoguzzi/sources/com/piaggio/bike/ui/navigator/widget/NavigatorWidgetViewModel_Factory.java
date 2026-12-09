package com.piaggio.bike.ui.navigator.widget;

import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorWidgetViewModel_Factory implements Factory<NavigatorWidgetViewModel> {
    private final Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider;

    private NavigatorWidgetViewModel_Factory(Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider) {
        this.navigatorLicenseManagerProvider = navigatorLicenseManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorWidgetViewModel get() {
        return newInstance(this.navigatorLicenseManagerProvider.get());
    }

    public static NavigatorWidgetViewModel_Factory create(Provider<NavigatorLicenseManager> navigatorLicenseManagerProvider) {
        return new NavigatorWidgetViewModel_Factory(navigatorLicenseManagerProvider);
    }

    public static NavigatorWidgetViewModel newInstance(NavigatorLicenseManager navigatorLicenseManager) {
        return new NavigatorWidgetViewModel(navigatorLicenseManager);
    }
}
