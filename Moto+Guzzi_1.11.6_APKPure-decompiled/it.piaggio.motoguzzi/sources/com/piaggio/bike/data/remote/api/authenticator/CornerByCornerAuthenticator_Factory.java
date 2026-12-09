package com.piaggio.bike.data.remote.api.authenticator;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CornerByCornerAuthenticator_Factory implements Factory<CornerByCornerAuthenticator> {
    private final Provider<String> brandProvider;

    private CornerByCornerAuthenticator_Factory(Provider<String> brandProvider) {
        this.brandProvider = brandProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CornerByCornerAuthenticator get() {
        return newInstance(this.brandProvider.get());
    }

    public static CornerByCornerAuthenticator_Factory create(Provider<String> brandProvider) {
        return new CornerByCornerAuthenticator_Factory(brandProvider);
    }

    public static CornerByCornerAuthenticator newInstance(String brand) {
        return new CornerByCornerAuthenticator(brand);
    }
}
