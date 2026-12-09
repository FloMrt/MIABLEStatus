package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.repository.CircuitsRepository;
import com.piaggio.bike.data.repository.CircuitsRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class RepositoryModule_ProvideCircuitsRepositoryFactory implements Factory<CircuitsRepository> {
    private final Provider<CircuitsRepositoryImpl> repositoryProvider;

    private RepositoryModule_ProvideCircuitsRepositoryFactory(Provider<CircuitsRepositoryImpl> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitsRepository get() {
        return provideCircuitsRepository(this.repositoryProvider.get());
    }

    public static RepositoryModule_ProvideCircuitsRepositoryFactory create(Provider<CircuitsRepositoryImpl> repositoryProvider) {
        return new RepositoryModule_ProvideCircuitsRepositoryFactory(repositoryProvider);
    }

    public static CircuitsRepository provideCircuitsRepository(CircuitsRepositoryImpl repository) {
        return (CircuitsRepository) Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideCircuitsRepository(repository));
    }
}
