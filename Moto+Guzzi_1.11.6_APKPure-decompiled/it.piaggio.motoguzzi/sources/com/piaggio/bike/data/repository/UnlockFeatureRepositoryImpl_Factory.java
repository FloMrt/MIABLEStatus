package com.piaggio.bike.data.repository;

import com.piaggio.bike.data.remote.api.UnlockApi;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class UnlockFeatureRepositoryImpl_Factory implements Factory<UnlockFeatureRepositoryImpl> {
    private final Provider<UnlockApi> apiProvider;
    private final Provider<String> brandProvider;

    private UnlockFeatureRepositoryImpl_Factory(Provider<String> brandProvider, Provider<UnlockApi> apiProvider) {
        this.brandProvider = brandProvider;
        this.apiProvider = apiProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UnlockFeatureRepositoryImpl get() {
        return newInstance(this.brandProvider.get(), this.apiProvider.get());
    }

    public static UnlockFeatureRepositoryImpl_Factory create(Provider<String> brandProvider, Provider<UnlockApi> apiProvider) {
        return new UnlockFeatureRepositoryImpl_Factory(brandProvider, apiProvider);
    }

    public static UnlockFeatureRepositoryImpl newInstance(String brand, UnlockApi api) {
        return new UnlockFeatureRepositoryImpl(brand, api);
    }
}
