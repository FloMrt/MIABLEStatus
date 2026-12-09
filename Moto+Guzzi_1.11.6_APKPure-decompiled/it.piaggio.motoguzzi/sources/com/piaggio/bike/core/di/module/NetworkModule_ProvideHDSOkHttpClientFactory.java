package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.interceptor.HDSInterceptor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideHDSOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<HDSInterceptor> interceptorProvider;

    private NetworkModule_ProvideHDSOkHttpClientFactory(Provider<HDSInterceptor> interceptorProvider) {
        this.interceptorProvider = interceptorProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OkHttpClient get() {
        return provideHDSOkHttpClient(this.interceptorProvider.get());
    }

    public static NetworkModule_ProvideHDSOkHttpClientFactory create(Provider<HDSInterceptor> interceptorProvider) {
        return new NetworkModule_ProvideHDSOkHttpClientFactory(interceptorProvider);
    }

    public static OkHttpClient provideHDSOkHttpClient(HDSInterceptor interceptor) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideHDSOkHttpClient(interceptor));
    }
}
