package com.piaggio.bike.ui.navigator.gpx.importroute;

import com.piaggio.bike.data.gpx.RouteManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class ImportRouteViewModel_Factory implements Factory<ImportRouteViewModel> {
    private final Provider<RouteManager> routeManagerProvider;

    private ImportRouteViewModel_Factory(Provider<RouteManager> routeManagerProvider) {
        this.routeManagerProvider = routeManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ImportRouteViewModel get() {
        return newInstance(this.routeManagerProvider.get());
    }

    public static ImportRouteViewModel_Factory create(Provider<RouteManager> routeManagerProvider) {
        return new ImportRouteViewModel_Factory(routeManagerProvider);
    }

    public static ImportRouteViewModel newInstance(RouteManager routeManager) {
        return new ImportRouteViewModel(routeManager);
    }
}
