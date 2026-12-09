package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.repository.CircuitLapTimesRepository;
import com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class RepositoryModule_ProvideCircuitLapTimesRepositoryFactory implements Factory<CircuitLapTimesRepository> {
    private final Provider<CircuitLapTimesRepositoryImpl> repositoryProvider;

    private RepositoryModule_ProvideCircuitLapTimesRepositoryFactory(Provider<CircuitLapTimesRepositoryImpl> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitLapTimesRepository get() {
        return provideCircuitLapTimesRepository(this.repositoryProvider.get());
    }

    public static RepositoryModule_ProvideCircuitLapTimesRepositoryFactory create(Provider<CircuitLapTimesRepositoryImpl> repositoryProvider) {
        return new RepositoryModule_ProvideCircuitLapTimesRepositoryFactory(repositoryProvider);
    }

    public static CircuitLapTimesRepository provideCircuitLapTimesRepository(CircuitLapTimesRepositoryImpl repository) {
        return (CircuitLapTimesRepository) Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideCircuitLapTimesRepository(repository));
    }
}
