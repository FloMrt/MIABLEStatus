package com.piaggio.bike.data.remote.api.authenticator;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class UnlockFeatureAuthenticator_Factory implements Factory<UnlockFeatureAuthenticator> {
    private final Provider<String> brandProvider;

    private UnlockFeatureAuthenticator_Factory(Provider<String> brandProvider) {
        this.brandProvider = brandProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UnlockFeatureAuthenticator get() {
        return newInstance(this.brandProvider.get());
    }

    public static UnlockFeatureAuthenticator_Factory create(Provider<String> brandProvider) {
        return new UnlockFeatureAuthenticator_Factory(brandProvider);
    }

    public static UnlockFeatureAuthenticator newInstance(String brand) {
        return new UnlockFeatureAuthenticator(brand);
    }
}
