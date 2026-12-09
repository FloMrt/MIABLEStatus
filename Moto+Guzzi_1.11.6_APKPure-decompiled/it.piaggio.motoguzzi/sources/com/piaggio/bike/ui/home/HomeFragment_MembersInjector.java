package com.piaggio.bike.ui.home;

import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.sos.SosManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class HomeFragment_MembersInjector implements MembersInjector<HomeFragment> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;
    private final Provider<SosManager> sosManagerProvider;

    private HomeFragment_MembersInjector(Provider<AppPermissionManager> appPermissionManagerProvider, Provider<SosManager> sosManagerProvider) {
        this.appPermissionManagerProvider = appPermissionManagerProvider;
        this.sosManagerProvider = sosManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(HomeFragment instance) {
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
        injectSosManager(instance, this.sosManagerProvider.get());
    }

    public static MembersInjector<HomeFragment> create(Provider<AppPermissionManager> appPermissionManagerProvider, Provider<SosManager> sosManagerProvider) {
        return new HomeFragment_MembersInjector(appPermissionManagerProvider, sosManagerProvider);
    }

    public static void injectAppPermissionManager(HomeFragment instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }

    public static void injectSosManager(HomeFragment instance, SosManager sosManager) {
        instance.sosManager = sosManager;
    }
}
