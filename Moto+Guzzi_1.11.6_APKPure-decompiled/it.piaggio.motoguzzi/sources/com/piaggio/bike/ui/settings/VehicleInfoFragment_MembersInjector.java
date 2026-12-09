package com.piaggio.bike.ui.settings;

import com.piaggio.bike.data.permissions.AppPermissionManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class VehicleInfoFragment_MembersInjector implements MembersInjector<VehicleInfoFragment> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;

    private VehicleInfoFragment_MembersInjector(Provider<AppPermissionManager> appPermissionManagerProvider) {
        this.appPermissionManagerProvider = appPermissionManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(VehicleInfoFragment instance) {
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
    }

    public static MembersInjector<VehicleInfoFragment> create(Provider<AppPermissionManager> appPermissionManagerProvider) {
        return new VehicleInfoFragment_MembersInjector(appPermissionManagerProvider);
    }

    public static void injectAppPermissionManager(VehicleInfoFragment instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }
}
