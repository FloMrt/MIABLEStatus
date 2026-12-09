package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.repository.SosRepository;
import com.piaggio.bike.data.repository.SosRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class RepositoryModule_ProvideSosRepositoryFactory implements Factory<SosRepository> {
    private final Provider<SosRepositoryImpl> implProvider;

    private RepositoryModule_ProvideSosRepositoryFactory(Provider<SosRepositoryImpl> implProvider) {
        this.implProvider = implProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosRepository get() {
        return provideSosRepository(this.implProvider.get());
    }

    public static RepositoryModule_ProvideSosRepositoryFactory create(Provider<SosRepositoryImpl> implProvider) {
        return new RepositoryModule_ProvideSosRepositoryFactory(implProvider);
    }

    public static SosRepository provideSosRepository(SosRepositoryImpl impl) {
        return (SosRepository) Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideSosRepository(impl));
    }
}
