package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.NavigatorLicenseDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideNavigatorLicenseDaoFactory implements Factory<NavigatorLicenseDao> {
    private final Provider<AppDatabase> appDatabaseProvider;

    private LocalDataModule_ProvideNavigatorLicenseDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorLicenseDao get() {
        return provideNavigatorLicenseDao(this.appDatabaseProvider.get());
    }

    public static LocalDataModule_ProvideNavigatorLicenseDaoFactory create(Provider<AppDatabase> appDatabaseProvider) {
        return new LocalDataModule_ProvideNavigatorLicenseDaoFactory(appDatabaseProvider);
    }

    public static NavigatorLicenseDao provideNavigatorLicenseDao(AppDatabase appDatabase) {
        return (NavigatorLicenseDao) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideNavigatorLicenseDao(appDatabase));
    }
}
