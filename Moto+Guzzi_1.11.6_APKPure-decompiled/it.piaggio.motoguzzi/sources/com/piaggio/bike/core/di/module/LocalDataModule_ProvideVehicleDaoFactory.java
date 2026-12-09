package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.VehicleDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideVehicleDaoFactory implements Factory<VehicleDao> {
    private final Provider<AppDatabase> appDatabaseProvider;

    private LocalDataModule_ProvideVehicleDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public VehicleDao get() {
        return provideVehicleDao(this.appDatabaseProvider.get());
    }

    public static LocalDataModule_ProvideVehicleDaoFactory create(Provider<AppDatabase> appDatabaseProvider) {
        return new LocalDataModule_ProvideVehicleDaoFactory(appDatabaseProvider);
    }

    public static VehicleDao provideVehicleDao(AppDatabase appDatabase) {
        return (VehicleDao) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideVehicleDao(appDatabase));
    }
}
