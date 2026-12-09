package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.interceptor.AppDefaultInterceptor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideAuthInterceptorOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<AppDefaultInterceptor> appDefaultInterceptorProvider;

    private NetworkModule_ProvideAuthInterceptorOkHttpClientFactory(Provider<AppDefaultInterceptor> appDefaultInterceptorProvider) {
        this.appDefaultInterceptorProvider = appDefaultInterceptorProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OkHttpClient get() {
        return provideAuthInterceptorOkHttpClient(this.appDefaultInterceptorProvider.get());
    }

    public static NetworkModule_ProvideAuthInterceptorOkHttpClientFactory create(Provider<AppDefaultInterceptor> appDefaultInterceptorProvider) {
        return new NetworkModule_ProvideAuthInterceptorOkHttpClientFactory(appDefaultInterceptorProvider);
    }

    public static OkHttpClient provideAuthInterceptorOkHttpClient(AppDefaultInterceptor appDefaultInterceptor) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideAuthInterceptorOkHttpClient(appDefaultInterceptor));
    }
}
