package com.piaggio.bike.ui.navigator.gpx.routes;

import com.piaggio.bike.data.gpx.RouteManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class GpxRoutesViewModel_Factory implements Factory<GpxRoutesViewModel> {
    private final Provider<RouteManager> routeManagerProvider;

    private GpxRoutesViewModel_Factory(Provider<RouteManager> routeManagerProvider) {
        this.routeManagerProvider = routeManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public GpxRoutesViewModel get() {
        return newInstance(this.routeManagerProvider.get());
    }

    public static GpxRoutesViewModel_Factory create(Provider<RouteManager> routeManagerProvider) {
        return new GpxRoutesViewModel_Factory(routeManagerProvider);
    }

    public static GpxRoutesViewModel newInstance(RouteManager routeManager) {
        return new GpxRoutesViewModel(routeManager);
    }
}
