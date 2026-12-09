package com.piaggio.bike.ui.home;

import com.piaggio.bike.data.hds.HDSManager;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.sos.SosManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class HomeActivity_MembersInjector implements MembersInjector<HomeActivity> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;
    private final Provider<HDSManager> hdsManagerProvider;
    private final Provider<SosManager> sosManagerProvider;

    private HomeActivity_MembersInjector(Provider<AppPermissionManager> appPermissionManagerProvider, Provider<SosManager> sosManagerProvider, Provider<HDSManager> hdsManagerProvider) {
        this.appPermissionManagerProvider = appPermissionManagerProvider;
        this.sosManagerProvider = sosManagerProvider;
        this.hdsManagerProvider = hdsManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(HomeActivity instance) {
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
        injectSosManager(instance, this.sosManagerProvider.get());
        injectHdsManager(instance, this.hdsManagerProvider.get());
    }

    public static MembersInjector<HomeActivity> create(Provider<AppPermissionManager> appPermissionManagerProvider, Provider<SosManager> sosManagerProvider, Provider<HDSManager> hdsManagerProvider) {
        return new HomeActivity_MembersInjector(appPermissionManagerProvider, sosManagerProvider, hdsManagerProvider);
    }

    public static void injectAppPermissionManager(HomeActivity instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }

    public static void injectSosManager(HomeActivity instance, SosManager sosManager) {
        instance.sosManager = sosManager;
    }

    public static void injectHdsManager(HomeActivity instance, HDSManager hdsManager) {
        instance.hdsManager = hdsManager;
    }
}
