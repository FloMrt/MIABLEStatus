package com.piaggio.bike.ui.vehicle.statistics;

import com.piaggio.bike.data.permissions.AppPermissionManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StatisticsFragment_MembersInjector implements MembersInjector<StatisticsFragment> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;

    private StatisticsFragment_MembersInjector(Provider<AppPermissionManager> appPermissionManagerProvider) {
        this.appPermissionManagerProvider = appPermissionManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(StatisticsFragment instance) {
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
    }

    public static MembersInjector<StatisticsFragment> create(Provider<AppPermissionManager> appPermissionManagerProvider) {
        return new StatisticsFragment_MembersInjector(appPermissionManagerProvider);
    }

    public static void injectAppPermissionManager(StatisticsFragment instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }
}
