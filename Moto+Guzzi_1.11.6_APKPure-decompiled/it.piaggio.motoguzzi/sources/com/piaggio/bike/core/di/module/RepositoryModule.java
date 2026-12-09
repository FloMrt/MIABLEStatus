package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.DeleteAccountRemoteDataSource;
import com.piaggio.bike.data.repository.CircuitLapTimesRepository;
import com.piaggio.bike.data.repository.CircuitLapTimesRepositoryImpl;
import com.piaggio.bike.data.repository.CircuitSettingsRepository;
import com.piaggio.bike.data.repository.CircuitSettingsRepositoryImpl;
import com.piaggio.bike.data.repository.CircuitsRepository;
import com.piaggio.bike.data.repository.CircuitsRepositoryImpl;
import com.piaggio.bike.data.repository.HDSRepository;
import com.piaggio.bike.data.repository.HDSRepositoryImpl;
import com.piaggio.bike.data.repository.SosRepository;
import com.piaggio.bike.data.repository.SosRepositoryImpl;
import com.piaggio.bike.data.repository.UnlockFeatureRepository;
import com.piaggio.bike.data.repository.UnlockFeatureRepositoryImpl;
import com.piaggio.bike.data.repository.UserRepository;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepositoryModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u001bH\u0007¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/core/di/module/RepositoryModule;", "", "<init>", "()V", "provideUserRepository", "Lcom/piaggio/bike/data/repository/UserRepository;", "remoteDataSource", "Lcom/piaggio/bike/data/remote/DeleteAccountRemoteDataSource;", "provideSosRepository", "Lcom/piaggio/bike/data/repository/SosRepository;", "impl", "Lcom/piaggio/bike/data/repository/SosRepositoryImpl;", "provideUnlockFeatureRepository", "Lcom/piaggio/bike/data/repository/UnlockFeatureRepository;", "Lcom/piaggio/bike/data/repository/UnlockFeatureRepositoryImpl;", "provideHDSRepository", "Lcom/piaggio/bike/data/repository/HDSRepository;", "repository", "Lcom/piaggio/bike/data/repository/HDSRepositoryImpl;", "provideCircuitsRepository", "Lcom/piaggio/bike/data/repository/CircuitsRepository;", "Lcom/piaggio/bike/data/repository/CircuitsRepositoryImpl;", "provideCircuitSettingsRepository", "Lcom/piaggio/bike/data/repository/CircuitSettingsRepository;", "Lcom/piaggio/bike/data/repository/CircuitSettingsRepositoryImpl;", "provideCircuitLapTimesRepository", "Lcom/piaggio/bike/data/repository/CircuitLapTimesRepository;", "Lcom/piaggio/bike/data/repository/CircuitLapTimesRepositoryImpl;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public final class RepositoryModule {
    public static final RepositoryModule INSTANCE = new RepositoryModule();

    private RepositoryModule() {
    }

    @Provides
    @Singleton
    public final UserRepository provideUserRepository(DeleteAccountRemoteDataSource remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        return new UserRepository(remoteDataSource);
    }

    @Provides
    @Singleton
    public final SosRepository provideSosRepository(SosRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    @Singleton
    public final UnlockFeatureRepository provideUnlockFeatureRepository(UnlockFeatureRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Provides
    @Singleton
    public final HDSRepository provideHDSRepository(HDSRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }

    @Provides
    @Singleton
    public final CircuitsRepository provideCircuitsRepository(CircuitsRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }

    @Provides
    @Singleton
    public final CircuitSettingsRepository provideCircuitSettingsRepository(CircuitSettingsRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }

    @Provides
    @Singleton
    public final CircuitLapTimesRepository provideCircuitLapTimesRepository(CircuitLapTimesRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return repository;
    }
}
