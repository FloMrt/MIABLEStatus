package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.VehicleLapTimesDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocalDataModule_ProvideVehicleLapTimesDaoFactory implements Factory<VehicleLapTimesDao> {
    private final Provider<AppDatabase> appDatabaseProvider;

    private LocalDataModule_ProvideVehicleLapTimesDaoFactory(Provider<AppDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public VehicleLapTimesDao get() {
        return provideVehicleLapTimesDao(this.appDatabaseProvider.get());
    }

    public static LocalDataModule_ProvideVehicleLapTimesDaoFactory create(Provider<AppDatabase> appDatabaseProvider) {
        return new LocalDataModule_ProvideVehicleLapTimesDaoFactory(appDatabaseProvider);
    }

    public static VehicleLapTimesDao provideVehicleLapTimesDao(AppDatabase appDatabase) {
        return (VehicleLapTimesDao) Preconditions.checkNotNullFromProvides(LocalDataModule.INSTANCE.provideVehicleLapTimesDao(appDatabase));
    }
}
