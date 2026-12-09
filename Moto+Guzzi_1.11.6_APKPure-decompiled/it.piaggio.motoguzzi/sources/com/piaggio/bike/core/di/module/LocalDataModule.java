package com.piaggio.bike.core.di.module;

import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.dao.CircuitDao;
import com.piaggio.bike.database.dao.CornerByCornerSettingDao;
import com.piaggio.bike.database.dao.NavigatorLicenseDao;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.dao.RouteDao;
import com.piaggio.bike.database.dao.SosConnectionDao;
import com.piaggio.bike.database.dao.VehicleDao;
import com.piaggio.bike.database.dao.VehicleLapTimesDao;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalDataModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0005H\u0007¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/core/di/module/LocalDataModule;", "", "<init>", "()V", "provideDatabase", "Lcom/piaggio/bike/database/AppDatabase;", "provideVehicleDao", "Lcom/piaggio/bike/database/dao/VehicleDao;", "appDatabase", "provideReminderDao", "Lcom/piaggio/bike/database/dao/ReminderDao;", "provideActivityDao", "Lcom/piaggio/bike/database/dao/ActivityDao;", "provideNavigatorLicenseDao", "Lcom/piaggio/bike/database/dao/NavigatorLicenseDao;", "provideRouteDao", "Lcom/piaggio/bike/database/dao/RouteDao;", "provideSosConnectionDao", "Lcom/piaggio/bike/database/dao/SosConnectionDao;", "provideCircuitDao", "Lcom/piaggio/bike/database/dao/CircuitDao;", "provideCornerByCornerSettingDao", "Lcom/piaggio/bike/database/dao/CornerByCornerSettingDao;", "provideVehicleLapTimesDao", "Lcom/piaggio/bike/database/dao/VehicleLapTimesDao;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public final class LocalDataModule {
    public static final LocalDataModule INSTANCE = new LocalDataModule();

    private LocalDataModule() {
    }

    @Provides
    @Singleton
    public final AppDatabase provideDatabase() {
        return AppDatabase.INSTANCE.getINSTANCE();
    }

    @Provides
    public final VehicleDao provideVehicleDao(AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.vehicle();
    }

    @Provides
    public final ReminderDao provideReminderDao(AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.reminder();
    }

    @Provides
    public final ActivityDao provideActivityDao(AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.activity();
    }

    @Provides
    public final NavigatorLicenseDao provideNavigatorLicenseDao(AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.navigatorLicense();
    }

    @Provides
    public final RouteDao provideRouteDao(AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.route();
    }

    @Provides
    public final SosConnectionDao provideSosConnectionDao(AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.sosConnection();
    }

    @Provides
    public final CircuitDao provideCircuitDao(AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.circuit();
    }

    @Provides
    public final CornerByCornerSettingDao provideCornerByCornerSettingDao(AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.cornerByCornerSetting();
    }

    @Provides
    public final VehicleLapTimesDao provideVehicleLapTimesDao(AppDatabase appDatabase) {
        Intrinsics.checkNotNullParameter(appDatabase, "appDatabase");
        return appDatabase.vehicleLapTimes();
    }
}
