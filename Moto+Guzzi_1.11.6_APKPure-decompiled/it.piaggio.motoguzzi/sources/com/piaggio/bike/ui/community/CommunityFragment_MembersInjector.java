package com.piaggio.bike.ui.community;

import com.piaggio.bike.data.permissions.AppPermissionManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CommunityFragment_MembersInjector implements MembersInjector<CommunityFragment> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;

    private CommunityFragment_MembersInjector(Provider<AppPermissionManager> appPermissionManagerProvider) {
        this.appPermissionManagerProvider = appPermissionManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(CommunityFragment instance) {
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
    }

    public static MembersInjector<CommunityFragment> create(Provider<AppPermissionManager> appPermissionManagerProvider) {
        return new CommunityFragment_MembersInjector(appPermissionManagerProvider);
    }

    public static void injectAppPermissionManager(CommunityFragment instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }
}
