package com.piaggio.bike.data.remote.api.interceptor;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class UnlockFeatureInterceptor_Factory implements Factory<UnlockFeatureInterceptor> {
    private final Provider<String> brandProvider;

    private UnlockFeatureInterceptor_Factory(Provider<String> brandProvider) {
        this.brandProvider = brandProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UnlockFeatureInterceptor get() {
        return newInstance(this.brandProvider.get());
    }

    public static UnlockFeatureInterceptor_Factory create(Provider<String> brandProvider) {
        return new UnlockFeatureInterceptor_Factory(brandProvider);
    }

    public static UnlockFeatureInterceptor newInstance(String brand) {
        return new UnlockFeatureInterceptor(brand);
    }
}
