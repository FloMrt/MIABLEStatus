package com.piaggio.bike.ui.navigator.gpx.editroute;

import com.piaggio.bike.data.gpx.RouteManager;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class EditRouteViewModel_Factory implements Factory<EditRouteViewModel> {
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;
    private final Provider<RouteManager> routeManagerProvider;

    private EditRouteViewModel_Factory(Provider<RouteManager> routeManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        this.routeManagerProvider = routeManagerProvider;
        this.ioDispatcherProvider = ioDispatcherProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public EditRouteViewModel get() {
        return newInstance(this.routeManagerProvider.get(), this.ioDispatcherProvider.get());
    }

    public static EditRouteViewModel_Factory create(Provider<RouteManager> routeManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        return new EditRouteViewModel_Factory(routeManagerProvider, ioDispatcherProvider);
    }

    public static EditRouteViewModel newInstance(RouteManager routeManager, CoroutineDispatcher ioDispatcher) {
        return new EditRouteViewModel(routeManager, ioDispatcher);
    }
}
