package com.piaggio.bike;

import androidx.hilt.work.HiltWorkerFactory;
import com.piaggio.bike.data.sos.SosObserverManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class PiaggioApplication_MembersInjector implements MembersInjector<PiaggioApplication> {
    private final Provider<HiltWorkerFactory> hiltWorkerFactoryProvider;
    private final Provider<SosObserverManager> sosObserverManagerProvider;

    private PiaggioApplication_MembersInjector(Provider<SosObserverManager> sosObserverManagerProvider, Provider<HiltWorkerFactory> hiltWorkerFactoryProvider) {
        this.sosObserverManagerProvider = sosObserverManagerProvider;
        this.hiltWorkerFactoryProvider = hiltWorkerFactoryProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(PiaggioApplication instance) {
        injectSosObserverManager(instance, this.sosObserverManagerProvider.get());
        injectHiltWorkerFactory(instance, this.hiltWorkerFactoryProvider.get());
    }

    public static MembersInjector<PiaggioApplication> create(Provider<SosObserverManager> sosObserverManagerProvider, Provider<HiltWorkerFactory> hiltWorkerFactoryProvider) {
        return new PiaggioApplication_MembersInjector(sosObserverManagerProvider, hiltWorkerFactoryProvider);
    }

    public static void injectSosObserverManager(PiaggioApplication instance, SosObserverManager sosObserverManager) {
        instance.sosObserverManager = sosObserverManager;
    }

    public static void injectHiltWorkerFactory(PiaggioApplication instance, HiltWorkerFactory hiltWorkerFactory) {
        instance.hiltWorkerFactory = hiltWorkerFactory;
    }
}
