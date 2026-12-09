package com.piaggio.bike.data.gpx;

import android.content.Context;
import com.piaggio.bike.data.local.RouteLocalDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;
import it.dtales.aprilia.navigator.gpx.GpxRouteParser;

/* JADX INFO: loaded from: classes4.dex */
public final class RouteManagerImpl_Factory implements Factory<RouteManagerImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<GpxRouteParser> gpxRouteParserProvider;
    private final Provider<RouteLocalDataSource> routeLocalDataSourceProvider;

    private RouteManagerImpl_Factory(Provider<Context> contextProvider, Provider<GpxRouteParser> gpxRouteParserProvider, Provider<RouteLocalDataSource> routeLocalDataSourceProvider) {
        this.contextProvider = contextProvider;
        this.gpxRouteParserProvider = gpxRouteParserProvider;
        this.routeLocalDataSourceProvider = routeLocalDataSourceProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public RouteManagerImpl get() {
        return newInstance(this.contextProvider.get(), this.gpxRouteParserProvider.get(), this.routeLocalDataSourceProvider.get());
    }

    public static RouteManagerImpl_Factory create(Provider<Context> contextProvider, Provider<GpxRouteParser> gpxRouteParserProvider, Provider<RouteLocalDataSource> routeLocalDataSourceProvider) {
        return new RouteManagerImpl_Factory(contextProvider, gpxRouteParserProvider, routeLocalDataSourceProvider);
    }

    public static RouteManagerImpl newInstance(Context context, GpxRouteParser gpxRouteParser, RouteLocalDataSource routeLocalDataSource) {
        return new RouteManagerImpl(context, gpxRouteParser, routeLocalDataSource);
    }
}
