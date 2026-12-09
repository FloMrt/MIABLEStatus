package com.piaggio.bike.data.remote.api.authenticator;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosAuthenticator_Factory implements Factory<SosAuthenticator> {
    private final Provider<String> brandProvider;

    private SosAuthenticator_Factory(Provider<String> brandProvider) {
        this.brandProvider = brandProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosAuthenticator get() {
        return newInstance(this.brandProvider.get());
    }

    public static SosAuthenticator_Factory create(Provider<String> brandProvider) {
        return new SosAuthenticator_Factory(brandProvider);
    }

    public static SosAuthenticator newInstance(String brand) {
        return new SosAuthenticator(brand);
    }
}
