package com.piaggio.bike.ui.navigator.main;

import com.piaggio.bike.data.gpx.RouteManager;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class GpxNavigatorViewModel_Factory implements Factory<GpxNavigatorViewModel> {
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;
    private final Provider<RouteManager> routeManagerProvider;

    private GpxNavigatorViewModel_Factory(Provider<RouteManager> routeManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        this.routeManagerProvider = routeManagerProvider;
        this.ioDispatcherProvider = ioDispatcherProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public GpxNavigatorViewModel get() {
        return newInstance(this.routeManagerProvider.get(), this.ioDispatcherProvider.get());
    }

    public static GpxNavigatorViewModel_Factory create(Provider<RouteManager> routeManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        return new GpxNavigatorViewModel_Factory(routeManagerProvider, ioDispatcherProvider);
    }

    public static GpxNavigatorViewModel newInstance(RouteManager routeManager, CoroutineDispatcher ioDispatcher) {
        return new GpxNavigatorViewModel(routeManager, ioDispatcher);
    }
}
