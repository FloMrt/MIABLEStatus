package com.piaggio.bike.ui.community.photo.camera;

import com.piaggio.bike.data.permissions.AppPermissionManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CameraFragment_MembersInjector implements MembersInjector<CameraFragment> {
    private final Provider<AppPermissionManager> appPermissionManagerProvider;

    private CameraFragment_MembersInjector(Provider<AppPermissionManager> appPermissionManagerProvider) {
        this.appPermissionManagerProvider = appPermissionManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(CameraFragment instance) {
        injectAppPermissionManager(instance, this.appPermissionManagerProvider.get());
    }

    public static MembersInjector<CameraFragment> create(Provider<AppPermissionManager> appPermissionManagerProvider) {
        return new CameraFragment_MembersInjector(appPermissionManagerProvider);
    }

    public static void injectAppPermissionManager(CameraFragment instance, AppPermissionManager appPermissionManager) {
        instance.appPermissionManager = appPermissionManager;
    }
}
