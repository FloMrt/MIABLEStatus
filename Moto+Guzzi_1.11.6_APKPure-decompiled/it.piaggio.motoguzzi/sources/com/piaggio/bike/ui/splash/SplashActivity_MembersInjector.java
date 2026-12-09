package com.piaggio.bike.ui.splash;

import com.piaggio.bike.data.hds.HDSManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SplashActivity_MembersInjector implements MembersInjector<SplashActivity> {
    private final Provider<HDSManager> hdsManagerProvider;

    private SplashActivity_MembersInjector(Provider<HDSManager> hdsManagerProvider) {
        this.hdsManagerProvider = hdsManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SplashActivity instance) {
        injectHdsManager(instance, this.hdsManagerProvider.get());
    }

    public static MembersInjector<SplashActivity> create(Provider<HDSManager> hdsManagerProvider) {
        return new SplashActivity_MembersInjector(hdsManagerProvider);
    }

    public static void injectHdsManager(SplashActivity instance, HDSManager hdsManager) {
        instance.hdsManager = hdsManager;
    }
}
