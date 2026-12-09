package com.piaggio.bike.data.sos;

import com.piaggio.bike.data.repository.SosRepository;
import com.piaggio.bike.utils.LocationHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosManagerImpl_Factory implements Factory<SosManagerImpl> {
    private final Provider<String> brandProvider;
    private final Provider<LocationHelper> locationHelperProvider;
    private final Provider<SosRepository> sosRepositoryProvider;

    private SosManagerImpl_Factory(Provider<SosRepository> sosRepositoryProvider, Provider<LocationHelper> locationHelperProvider, Provider<String> brandProvider) {
        this.sosRepositoryProvider = sosRepositoryProvider;
        this.locationHelperProvider = locationHelperProvider;
        this.brandProvider = brandProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosManagerImpl get() {
        return newInstance(this.sosRepositoryProvider.get(), this.locationHelperProvider.get(), this.brandProvider.get());
    }

    public static SosManagerImpl_Factory create(Provider<SosRepository> sosRepositoryProvider, Provider<LocationHelper> locationHelperProvider, Provider<String> brandProvider) {
        return new SosManagerImpl_Factory(sosRepositoryProvider, locationHelperProvider, brandProvider);
    }

    public static SosManagerImpl newInstance(SosRepository sosRepository, LocationHelper locationHelper, String brand) {
        return new SosManagerImpl(sosRepository, locationHelper, brand);
    }
}
