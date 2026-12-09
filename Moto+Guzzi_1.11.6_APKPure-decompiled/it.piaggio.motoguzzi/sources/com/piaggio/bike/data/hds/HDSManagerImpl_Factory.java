package com.piaggio.bike.data.hds;

import com.piaggio.bike.data.repository.HDSRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class HDSManagerImpl_Factory implements Factory<HDSManagerImpl> {
    private final Provider<String> brandProvider;
    private final Provider<HDSRepository> hdsRepositoryProvider;

    private HDSManagerImpl_Factory(Provider<HDSRepository> hdsRepositoryProvider, Provider<String> brandProvider) {
        this.hdsRepositoryProvider = hdsRepositoryProvider;
        this.brandProvider = brandProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public HDSManagerImpl get() {
        return newInstance(this.hdsRepositoryProvider.get(), this.brandProvider.get());
    }

    public static HDSManagerImpl_Factory create(Provider<HDSRepository> hdsRepositoryProvider, Provider<String> brandProvider) {
        return new HDSManagerImpl_Factory(hdsRepositoryProvider, brandProvider);
    }

    public static HDSManagerImpl newInstance(HDSRepository hdsRepository, String brand) {
        return new HDSManagerImpl(hdsRepository, brand);
    }
}
