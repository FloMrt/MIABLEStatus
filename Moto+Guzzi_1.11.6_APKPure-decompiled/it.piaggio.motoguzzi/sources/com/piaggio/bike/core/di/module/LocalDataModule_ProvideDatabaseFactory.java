package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideDatabaseFactory implements Factory<AppDatabase> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AppDatabase get() {
        return provideDatabase();
    }

    public static LocalDataModule_ProvideDatabaseFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppDatabase provideDatabase() {
        return (AppDatabase) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideDatabase());
    }

    private static final class InstanceHolder {
        static final LocalDataModule_ProvideDatabaseFactory INSTANCE = new LocalDataModule_ProvideDatabaseFactory();

        private InstanceHolder() {
        }
    }
}
