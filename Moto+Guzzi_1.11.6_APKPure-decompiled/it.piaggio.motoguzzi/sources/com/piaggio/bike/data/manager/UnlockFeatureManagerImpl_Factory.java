package com.piaggio.bike.data.manager;

import com.piaggio.bike.data.repository.UnlockFeatureRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class UnlockFeatureManagerImpl_Factory implements Factory<UnlockFeatureManagerImpl> {
    private final Provider<UnlockFeatureRepository> repositoryProvider;

    private UnlockFeatureManagerImpl_Factory(Provider<UnlockFeatureRepository> repositoryProvider) {
        this.repositoryProvider = repositoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UnlockFeatureManagerImpl get() {
        return newInstance(this.repositoryProvider.get());
    }

    public static UnlockFeatureManagerImpl_Factory create(Provider<UnlockFeatureRepository> repositoryProvider) {
        return new UnlockFeatureManagerImpl_Factory(repositoryProvider);
    }

    public static UnlockFeatureManagerImpl newInstance(UnlockFeatureRepository repository) {
        return new UnlockFeatureManagerImpl(repository);
    }
}
