package com.piaggio.bike.data.backupdata;

import android.content.Context;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.database.dao.ActivityDao;
import com.piaggio.bike.database.dao.ReminderDao;
import com.piaggio.bike.database.dao.SosConnectionDao;
import com.piaggio.bike.database.dao.VehicleDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class BackupDataManagerImpl_Factory implements Factory<BackupDataManagerImpl> {
    private final Provider<ActivityDao> activityDaoProvider;
    private final Provider<Context> contextProvider;
    private final Provider<CornerByCornerManager> cornerByCornerManagerProvider;
    private final Provider<ReminderDao> reminderDaoProvider;
    private final Provider<SosConnectionDao> sosConnectionDaoProvider;
    private final Provider<VehicleDao> vehicleDaoProvider;

    private BackupDataManagerImpl_Factory(Provider<Context> contextProvider, Provider<VehicleDao> vehicleDaoProvider, Provider<ReminderDao> reminderDaoProvider, Provider<ActivityDao> activityDaoProvider, Provider<SosConnectionDao> sosConnectionDaoProvider, Provider<CornerByCornerManager> cornerByCornerManagerProvider) {
        this.contextProvider = contextProvider;
        this.vehicleDaoProvider = vehicleDaoProvider;
        this.reminderDaoProvider = reminderDaoProvider;
        this.activityDaoProvider = activityDaoProvider;
        this.sosConnectionDaoProvider = sosConnectionDaoProvider;
        this.cornerByCornerManagerProvider = cornerByCornerManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public BackupDataManagerImpl get() {
        return newInstance(this.contextProvider.get(), this.vehicleDaoProvider.get(), this.reminderDaoProvider.get(), this.activityDaoProvider.get(), this.sosConnectionDaoProvider.get(), this.cornerByCornerManagerProvider.get());
    }

    public static BackupDataManagerImpl_Factory create(Provider<Context> contextProvider, Provider<VehicleDao> vehicleDaoProvider, Provider<ReminderDao> reminderDaoProvider, Provider<ActivityDao> activityDaoProvider, Provider<SosConnectionDao> sosConnectionDaoProvider, Provider<CornerByCornerManager> cornerByCornerManagerProvider) {
        return new BackupDataManagerImpl_Factory(contextProvider, vehicleDaoProvider, reminderDaoProvider, activityDaoProvider, sosConnectionDaoProvider, cornerByCornerManagerProvider);
    }

    public static BackupDataManagerImpl newInstance(Context context, VehicleDao vehicleDao, ReminderDao reminderDao, ActivityDao activityDao, SosConnectionDao sosConnectionDao, CornerByCornerManager cornerByCornerManager) {
        return new BackupDataManagerImpl(context, vehicleDao, reminderDao, activityDao, sosConnectionDao, cornerByCornerManager);
    }
}
