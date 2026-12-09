package com.piaggio.bike.ui.authentication.fragment;

import com.piaggio.bike.data.hds.HDSManager;
import com.piaggio.bike.data.sos.SosManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SignInFragment_MembersInjector implements MembersInjector<SignInFragment> {
    private final Provider<HDSManager> hdsManagerProvider;
    private final Provider<SosManager> sosManagerProvider;

    private SignInFragment_MembersInjector(Provider<SosManager> sosManagerProvider, Provider<HDSManager> hdsManagerProvider) {
        this.sosManagerProvider = sosManagerProvider;
        this.hdsManagerProvider = hdsManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SignInFragment instance) {
        injectSosManager(instance, this.sosManagerProvider.get());
        injectHdsManager(instance, this.hdsManagerProvider.get());
    }

    public static MembersInjector<SignInFragment> create(Provider<SosManager> sosManagerProvider, Provider<HDSManager> hdsManagerProvider) {
        return new SignInFragment_MembersInjector(sosManagerProvider, hdsManagerProvider);
    }

    public static void injectSosManager(SignInFragment instance, SosManager sosManager) {
        instance.sosManager = sosManager;
    }

    public static void injectHdsManager(SignInFragment instance, HDSManager hdsManager) {
        instance.hdsManager = hdsManager;
    }
}
