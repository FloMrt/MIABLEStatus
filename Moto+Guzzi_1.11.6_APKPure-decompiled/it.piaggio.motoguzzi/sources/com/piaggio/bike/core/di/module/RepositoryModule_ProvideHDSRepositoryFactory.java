package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.repository.HDSRepository;
import com.piaggio.bike.data.repository.HDSRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class RepositoryModule_ProvideHDSRepositoryFactory implements Factory<HDSRepository> {
    private final Provider<HDSRepositoryImpl> repositoryProvider;

    private RepositoryModule_ProvideHDSRepositoryFactory(Provider<HDSRepositoryImpl> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public HDSRepository get() {
        return provideHDSRepository(this.repositoryProvider.get());
    }

    public static RepositoryModule_ProvideHDSRepositoryFactory create(Provider<HDSRepositoryImpl> repositoryProvider) {
        return new RepositoryModule_ProvideHDSRepositoryFactory(repositoryProvider);
    }

    public static HDSRepository provideHDSRepository(HDSRepositoryImpl repository) {
        return (HDSRepository) Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideHDSRepository(repository));
    }
}
