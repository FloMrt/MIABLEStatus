package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.CircuitDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideCircuitDaoFactory implements Factory<CircuitDao> {
    private final Provider<AppDatabase> appDatabaseProvider;

    private LocalDataModule_ProvideCircuitDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitDao get() {
        return provideCircuitDao(this.appDatabaseProvider.get());
    }

    public static LocalDataModule_ProvideCircuitDaoFactory create(Provider<AppDatabase> appDatabaseProvider) {
        return new LocalDataModule_ProvideCircuitDaoFactory(appDatabaseProvider);
    }

    public static CircuitDao provideCircuitDao(AppDatabase appDatabase) {
        return (CircuitDao) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideCircuitDao(appDatabase));
    }
}
