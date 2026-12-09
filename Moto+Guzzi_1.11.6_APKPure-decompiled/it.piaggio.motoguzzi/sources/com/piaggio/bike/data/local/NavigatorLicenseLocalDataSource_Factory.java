package com.piaggio.bike.data.local;

import com.piaggio.bike.database.dao.NavigatorLicenseDao;
import com.piaggio.bike.database.dao.ReminderDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorLicenseLocalDataSource_Factory implements Factory<NavigatorLicenseLocalDataSource> {
    private final Provider<NavigatorLicenseDao> navigatorLicenseDaoProvider;
    private final Provider<ReminderDao> reminderDaoProvider;

    private NavigatorLicenseLocalDataSource_Factory(Provider<NavigatorLicenseDao> navigatorLicenseDaoProvider, Provider<ReminderDao> reminderDaoProvider) {
        this.navigatorLicenseDaoProvider = navigatorLicenseDaoProvider;
        this.reminderDaoProvider = reminderDaoProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorLicenseLocalDataSource get() {
        return newInstance(this.navigatorLicenseDaoProvider.get(), this.reminderDaoProvider.get());
    }

    public static NavigatorLicenseLocalDataSource_Factory create(Provider<NavigatorLicenseDao> navigatorLicenseDaoProvider, Provider<ReminderDao> reminderDaoProvider) {
        return new NavigatorLicenseLocalDataSource_Factory(navigatorLicenseDaoProvider, reminderDaoProvider);
    }

    public static NavigatorLicenseLocalDataSource newInstance(NavigatorLicenseDao navigatorLicenseDao, ReminderDao reminderDao) {
        return new NavigatorLicenseLocalDataSource(navigatorLicenseDao, reminderDao);
    }
}
