package com.piaggio.bike.data.manager;

import com.piaggio.bike.data.repository.CircuitLapTimesRepository;
import com.piaggio.bike.data.repository.CircuitSettingsRepository;
import com.piaggio.bike.data.repository.CircuitsRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CornerByCornerManagerImpl_Factory implements Factory<CornerByCornerManagerImpl> {
    private final Provider<CircuitLapTimesRepository> circuitLapTimesRepositoryProvider;
    private final Provider<CircuitSettingsRepository> circuitSettingsRepositoryProvider;
    private final Provider<CircuitsRepository> circuitsRepositoryProvider;

    private CornerByCornerManagerImpl_Factory(Provider<CircuitsRepository> circuitsRepositoryProvider, Provider<CircuitSettingsRepository> circuitSettingsRepositoryProvider, Provider<CircuitLapTimesRepository> circuitLapTimesRepositoryProvider) {
        this.circuitsRepositoryProvider = circuitsRepositoryProvider;
        this.circuitSettingsRepositoryProvider = circuitSettingsRepositoryProvider;
        this.circuitLapTimesRepositoryProvider = circuitLapTimesRepositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CornerByCornerManagerImpl get() {
        return newInstance(this.circuitsRepositoryProvider.get(), this.circuitSettingsRepositoryProvider.get(), this.circuitLapTimesRepositoryProvider.get());
    }

    public static CornerByCornerManagerImpl_Factory create(Provider<CircuitsRepository> circuitsRepositoryProvider, Provider<CircuitSettingsRepository> circuitSettingsRepositoryProvider, Provider<CircuitLapTimesRepository> circuitLapTimesRepositoryProvider) {
        return new CornerByCornerManagerImpl_Factory(circuitsRepositoryProvider, circuitSettingsRepositoryProvider, circuitLapTimesRepositoryProvider);
    }

    public static CornerByCornerManagerImpl newInstance(CircuitsRepository circuitsRepository, CircuitSettingsRepository circuitSettingsRepository, CircuitLapTimesRepository circuitLapTimesRepository) {
        return new CornerByCornerManagerImpl(circuitsRepository, circuitSettingsRepository, circuitLapTimesRepository);
    }
}
