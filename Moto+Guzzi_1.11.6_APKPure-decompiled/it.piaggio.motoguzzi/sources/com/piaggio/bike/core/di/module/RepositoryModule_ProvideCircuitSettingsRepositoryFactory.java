package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.repository.CircuitSettingsRepository;
import com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class RepositoryModule_ProvideCircuitSettingsRepositoryFactory implements Factory<CircuitSettingsRepository> {
    private final Provider<CircuitSettingsRepositoryImpl> repositoryProvider;

    private RepositoryModule_ProvideCircuitSettingsRepositoryFactory(Provider<CircuitSettingsRepositoryImpl> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitSettingsRepository get() {
        return provideCircuitSettingsRepository(this.repositoryProvider.get());
    }

    public static RepositoryModule_ProvideCircuitSettingsRepositoryFactory create(Provider<CircuitSettingsRepositoryImpl> repositoryProvider) {
        return new RepositoryModule_ProvideCircuitSettingsRepositoryFactory(repositoryProvider);
    }

    public static CircuitSettingsRepository provideCircuitSettingsRepository(CircuitSettingsRepositoryImpl repository) {
        return (CircuitSettingsRepository) Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideCircuitSettingsRepository(repository));
    }
}
