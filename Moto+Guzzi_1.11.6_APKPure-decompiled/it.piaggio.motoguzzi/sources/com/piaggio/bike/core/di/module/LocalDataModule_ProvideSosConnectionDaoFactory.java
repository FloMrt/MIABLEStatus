package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.SosConnectionDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideSosConnectionDaoFactory implements Factory<SosConnectionDao> {
    private final Provider<AppDatabase> appDatabaseProvider;

    private LocalDataModule_ProvideSosConnectionDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosConnectionDao get() {
        return provideSosConnectionDao(this.appDatabaseProvider.get());
    }

    public static LocalDataModule_ProvideSosConnectionDaoFactory create(Provider<AppDatabase> appDatabaseProvider) {
        return new LocalDataModule_ProvideSosConnectionDaoFactory(appDatabaseProvider);
    }

    public static SosConnectionDao provideSosConnectionDao(AppDatabase appDatabase) {
        return (SosConnectionDao) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideSosConnectionDao(appDatabase));
    }
}
