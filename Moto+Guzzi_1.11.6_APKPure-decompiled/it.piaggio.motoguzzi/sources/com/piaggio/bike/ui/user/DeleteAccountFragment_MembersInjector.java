package com.piaggio.bike.ui.user;

import com.piaggio.bike.data.sos.SosManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DeleteAccountFragment_MembersInjector implements MembersInjector<DeleteAccountFragment> {
    private final Provider<SosManager> sosManagerProvider;

    private DeleteAccountFragment_MembersInjector(Provider<SosManager> sosManagerProvider) {
        this.sosManagerProvider = sosManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(DeleteAccountFragment instance) {
        injectSosManager(instance, this.sosManagerProvider.get());
    }

    public static MembersInjector<DeleteAccountFragment> create(Provider<SosManager> sosManagerProvider) {
        return new DeleteAccountFragment_MembersInjector(sosManagerProvider);
    }

    public static void injectSosManager(DeleteAccountFragment instance, SosManager sosManager) {
        instance.sosManager = sosManager;
    }
}
