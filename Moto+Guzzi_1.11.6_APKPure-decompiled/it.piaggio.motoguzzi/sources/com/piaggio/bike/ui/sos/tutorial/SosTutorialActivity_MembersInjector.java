package com.piaggio.bike.ui.sos.tutorial;

import com.piaggio.bike.data.permissions.AppPermissionManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosTutorialActivity_MembersInjector implements MembersInjector<SosTutorialActivity> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;

    private SosTutorialActivity_MembersInjector(Provider<AppPermissionManager> appPermissionManagerProvider) {
        this.appPermissionManagerProvider = appPermissionManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SosTutorialActivity instance) {
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
    }

    public static MembersInjector<SosTutorialActivity> create(Provider<AppPermissionManager> appPermissionManagerProvider) {
        return new SosTutorialActivity_MembersInjector(appPermissionManagerProvider);
    }

    public static void injectAppPermissionManager(SosTutorialActivity instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }
}
