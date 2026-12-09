package com.piaggio.bike.data.remote.api.interceptor;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CornerByCornerInterceptor_Factory implements Factory<CornerByCornerInterceptor> {
    private final Provider<String> brandProvider;

    private CornerByCornerInterceptor_Factory(Provider<String> brandProvider) {
        this.brandProvider = brandProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CornerByCornerInterceptor get() {
        return newInstance(this.brandProvider.get());
    }

    public static CornerByCornerInterceptor_Factory create(Provider<String> brandProvider) {
        return new CornerByCornerInterceptor_Factory(brandProvider);
    }

    public static CornerByCornerInterceptor newInstance(String brand) {
        return new CornerByCornerInterceptor(brand);
    }
}
