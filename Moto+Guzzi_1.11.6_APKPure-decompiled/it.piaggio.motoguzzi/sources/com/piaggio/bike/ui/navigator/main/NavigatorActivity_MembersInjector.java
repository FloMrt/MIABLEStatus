package com.piaggio.bike.ui.navigator.main;

import com.piaggio.bike.data.gpx.RouteManager;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorActivity_MembersInjector implements MembersInjector<NavigatorActivity> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;
    private final Provider<RouteManager> routeManagerProvider;

    private NavigatorActivity_MembersInjector(Provider<RouteManager> routeManagerProvider, Provider<AppPermissionManager> appPermissionManagerProvider) {
        this.routeManagerProvider = routeManagerProvider;
        this.appPermissionManagerProvider = appPermissionManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NavigatorActivity instance) {
        injectRouteManager(instance, this.routeManagerProvider.get());
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
    }

    public static MembersInjector<NavigatorActivity> create(Provider<RouteManager> routeManagerProvider, Provider<AppPermissionManager> appPermissionManagerProvider) {
        return new NavigatorActivity_MembersInjector(routeManagerProvider, appPermissionManagerProvider);
    }

    public static void injectRouteManager(NavigatorActivity instance, RouteManager routeManager) {
        instance.routeManager = routeManager;
    }

    public static void injectAppPermissionManager(NavigatorActivity instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }
}
