package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.CornerByCornerSettingDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideCornerByCornerSettingDaoFactory implements Factory<CornerByCornerSettingDao> {
    private final Provider<AppDatabase> appDatabaseProvider;

    private LocalDataModule_ProvideCornerByCornerSettingDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CornerByCornerSettingDao get() {
        return provideCornerByCornerSettingDao(this.appDatabaseProvider.get());
    }

    public static LocalDataModule_ProvideCornerByCornerSettingDaoFactory create(Provider<AppDatabase> appDatabaseProvider) {
        return new LocalDataModule_ProvideCornerByCornerSettingDaoFactory(appDatabaseProvider);
    }

    public static CornerByCornerSettingDao provideCornerByCornerSettingDao(AppDatabase appDatabase) {
        return (CornerByCornerSettingDao) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideCornerByCornerSettingDao(appDatabase));
    }
}
