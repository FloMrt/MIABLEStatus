package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.repository.UnlockFeatureRepository;
import com.piaggio.bike.data.repository.UnlockFeatureRepositoryImpl;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class RepositoryModule_ProvideUnlockFeatureRepositoryFactory implements Factory<UnlockFeatureRepository> {
    private final Provider<UnlockFeatureRepositoryImpl> implProvider;

    private RepositoryModule_ProvideUnlockFeatureRepositoryFactory(Provider<UnlockFeatureRepositoryImpl> implProvider) {
        this.implProvider = implProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UnlockFeatureRepository get() {
        return provideUnlockFeatureRepository(this.implProvider.get());
    }

    public static RepositoryModule_ProvideUnlockFeatureRepositoryFactory create(Provider<UnlockFeatureRepositoryImpl> implProvider) {
        return new RepositoryModule_ProvideUnlockFeatureRepositoryFactory(implProvider);
    }

    public static UnlockFeatureRepository provideUnlockFeatureRepository(UnlockFeatureRepositoryImpl impl) {
        return (UnlockFeatureRepository) Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideUnlockFeatureRepository(impl));
    }
}
