package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ActivityDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideActivityDaoFactory implements Factory<ActivityDao> {
    private final Provider<AppDatabase> appDatabaseProvider;

    private LocalDataModule_ProvideActivityDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ActivityDao get() {
        return provideActivityDao(this.appDatabaseProvider.get());
    }

    public static LocalDataModule_ProvideActivityDaoFactory create(Provider<AppDatabase> appDatabaseProvider) {
        return new LocalDataModule_ProvideActivityDaoFactory(appDatabaseProvider);
    }

    public static ActivityDao provideActivityDao(AppDatabase appDatabase) {
        return (ActivityDao) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideActivityDao(appDatabase));
    }
}
