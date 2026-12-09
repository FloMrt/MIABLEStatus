package com.piaggio.bike.data.local;

import com.piaggio.bike.database.dao.RouteDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class RouteLocalDataSource_Factory implements Factory<RouteLocalDataSource> {
    private final Provider<RouteDao> routeDaoProvider;

    private RouteLocalDataSource_Factory(Provider<RouteDao> routeDaoProvider) {
        this.routeDaoProvider = routeDaoProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public RouteLocalDataSource get() {
        return newInstance(this.routeDaoProvider.get());
    }

    public static RouteLocalDataSource_Factory create(Provider<RouteDao> routeDaoProvider) {
        return new RouteLocalDataSource_Factory(routeDaoProvider);
    }

    public static RouteLocalDataSource newInstance(RouteDao routeDao) {
        return new RouteLocalDataSource(routeDao);
    }
}
