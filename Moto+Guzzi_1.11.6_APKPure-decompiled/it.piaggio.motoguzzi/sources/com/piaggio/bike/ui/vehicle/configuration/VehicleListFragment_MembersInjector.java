package com.piaggio.bike.ui.vehicle.configuration;

import com.piaggio.bike.data.permissions.AppPermissionManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class VehicleListFragment_MembersInjector implements MembersInjector<VehicleListFragment> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;

    private VehicleListFragment_MembersInjector(Provider<AppPermissionManager> appPermissionManagerProvider) {
        this.appPermissionManagerProvider = appPermissionManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(VehicleListFragment instance) {
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
    }

    public static MembersInjector<VehicleListFragment> create(Provider<AppPermissionManager> appPermissionManagerProvider) {
        return new VehicleListFragment_MembersInjector(appPermissionManagerProvider);
    }

    public static void injectAppPermissionManager(VehicleListFragment instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }
}
