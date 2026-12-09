package com.piaggio.bike.ui.vehicle.pairing.save;

import com.piaggio.bike.data.permissions.AppPermissionManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class ConnectionVehicleSaveFragment_MembersInjector implements MembersInjector<ConnectionVehicleSaveFragment> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;

    private ConnectionVehicleSaveFragment_MembersInjector(Provider<AppPermissionManager> appPermissionManagerProvider) {
        this.appPermissionManagerProvider = appPermissionManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(ConnectionVehicleSaveFragment instance) {
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
    }

    public static MembersInjector<ConnectionVehicleSaveFragment> create(Provider<AppPermissionManager> appPermissionManagerProvider) {
        return new ConnectionVehicleSaveFragment_MembersInjector(appPermissionManagerProvider);
    }

    public static void injectAppPermissionManager(ConnectionVehicleSaveFragment instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }
}
