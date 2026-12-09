package com.piaggio.bike.utils;

import android.content.Context;
import com.piaggio.bike.data.sos.SosObserverManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class LocationHelper_Factory implements Factory<LocationHelper> {
    private final Provider<Context> contextProvider;
    private final Provider<SosObserverManager> sosObserverManagerProvider;

    private LocationHelper_Factory(Provider<Context> contextProvider, Provider<SosObserverManager> sosObserverManagerProvider) {
        this.contextProvider = contextProvider;
        this.sosObserverManagerProvider = sosObserverManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public LocationHelper get() {
        return newInstance(this.contextProvider.get(), this.sosObserverManagerProvider.get());
    }

    public static LocationHelper_Factory create(Provider<Context> contextProvider, Provider<SosObserverManager> sosObserverManagerProvider) {
        return new LocationHelper_Factory(contextProvider, sosObserverManagerProvider);
    }

    public static LocationHelper newInstance(Context context, SosObserverManager sosObserverManager) {
        return new LocationHelper(context, sosObserverManager);
    }
}
