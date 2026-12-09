package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.RouteDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideRouteDaoFactory implements Factory<RouteDao> {
    private final Provider<AppDatabase> appDatabaseProvider;

    private LocalDataModule_ProvideRouteDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public RouteDao get() {
        return provideRouteDao(this.appDatabaseProvider.get());
    }

    public static LocalDataModule_ProvideRouteDaoFactory create(Provider<AppDatabase> appDatabaseProvider) {
        return new LocalDataModule_ProvideRouteDaoFactory(appDatabaseProvider);
    }

    public static RouteDao provideRouteDao(AppDatabase appDatabase) {
        return (RouteDao) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideRouteDao(appDatabase));
    }
}
