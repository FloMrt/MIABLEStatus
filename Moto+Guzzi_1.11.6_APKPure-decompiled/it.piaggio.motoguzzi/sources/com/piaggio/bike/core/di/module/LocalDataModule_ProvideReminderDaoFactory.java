package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ReminderDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideReminderDaoFactory implements Factory<ReminderDao> {
    private final Provider<AppDatabase> appDatabaseProvider;

    private LocalDataModule_ProvideReminderDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ReminderDao get() {
        return provideReminderDao(this.appDatabaseProvider.get());
    }

    public static LocalDataModule_ProvideReminderDaoFactory create(Provider<AppDatabase> appDatabaseProvider) {
        return new LocalDataModule_ProvideReminderDaoFactory(appDatabaseProvider);
    }

    public static ReminderDao provideReminderDao(AppDatabase appDatabase) {
        return (ReminderDao) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideReminderDao(appDatabase));
    }
}
