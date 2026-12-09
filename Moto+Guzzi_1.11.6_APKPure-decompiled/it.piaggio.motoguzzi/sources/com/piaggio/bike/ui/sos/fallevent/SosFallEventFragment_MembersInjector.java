package com.piaggio.bike.ui.sos.fallevent;

import com.piaggio.bike.data.sos.SosObserverManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosFallEventFragment_MembersInjector implements MembersInjector<SosFallEventFragment> {
    private final Provider<SosObserverManager> sosObserverManagerProvider;

    private SosFallEventFragment_MembersInjector(Provider<SosObserverManager> sosObserverManagerProvider) {
        this.sosObserverManagerProvider = sosObserverManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SosFallEventFragment instance) {
        injectSosObserverManager(instance, this.sosObserverManagerProvider.get());
    }

    public static MembersInjector<SosFallEventFragment> create(Provider<SosObserverManager> sosObserverManagerProvider) {
        return new SosFallEventFragment_MembersInjector(sosObserverManagerProvider);
    }

    public static void injectSosObserverManager(SosFallEventFragment instance, SosObserverManager sosObserverManager) {
        instance.sosObserverManager = sosObserverManager;
    }
}
