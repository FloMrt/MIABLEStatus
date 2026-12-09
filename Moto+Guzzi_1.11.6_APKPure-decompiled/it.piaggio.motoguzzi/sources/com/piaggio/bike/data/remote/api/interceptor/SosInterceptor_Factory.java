package com.piaggio.bike.data.remote.api.interceptor;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosInterceptor_Factory implements Factory<SosInterceptor> {
    private final Provider<String> brandProvider;

    private SosInterceptor_Factory(Provider<String> brandProvider) {
        this.brandProvider = brandProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosInterceptor get() {
        return newInstance(this.brandProvider.get());
    }

    public static SosInterceptor_Factory create(Provider<String> brandProvider) {
        return new SosInterceptor_Factory(brandProvider);
    }

    public static SosInterceptor newInstance(String brand) {
        return new SosInterceptor(brand);
    }
}
