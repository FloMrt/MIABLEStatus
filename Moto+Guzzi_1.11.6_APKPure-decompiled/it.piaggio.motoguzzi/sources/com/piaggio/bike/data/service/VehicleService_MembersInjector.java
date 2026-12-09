package com.piaggio.bike.data.service;

import com.piaggio.bike.data.sos.SosObserverManager;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class VehicleService_MembersInjector implements MembersInjector<VehicleService> {
    private final Provider<SosObserverManager> sosObserverManagerProvider;

    private VehicleService_MembersInjector(Provider<SosObserverManager> sosObserverManagerProvider) {
        this.sosObserverManagerProvider = sosObserverManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(VehicleService instance) {
        injectSosObserverManager(instance, this.sosObserverManagerProvider.get());
    }

    public static MembersInjector<VehicleService> create(Provider<SosObserverManager> sosObserverManagerProvider) {
        return new VehicleService_MembersInjector(sosObserverManagerProvider);
    }

    public static void injectSosObserverManager(VehicleService instance, SosObserverManager sosObserverManager) {
        instance.sosObserverManager = sosObserverManager;
    }
}
