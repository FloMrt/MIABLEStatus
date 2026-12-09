package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.interceptor.AppDefaultInterceptor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideDealerOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<AppDefaultInterceptor> interceptorProvider;

    private NetworkModule_ProvideDealerOkHttpClientFactory(Provider<AppDefaultInterceptor> interceptorProvider) {
        this.interceptorProvider = interceptorProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OkHttpClient get() {
        return provideDealerOkHttpClient(this.interceptorProvider.get());
    }

    public static NetworkModule_ProvideDealerOkHttpClientFactory create(Provider<AppDefaultInterceptor> interceptorProvider) {
        return new NetworkModule_ProvideDealerOkHttpClientFactory(interceptorProvider);
    }

    public static OkHttpClient provideDealerOkHttpClient(AppDefaultInterceptor interceptor) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideDealerOkHttpClient(interceptor));
    }
}
