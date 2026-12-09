package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.authenticator.SosAuthenticator;
import com.piaggio.bike.data.remote.api.interceptor.SosInterceptor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideSosHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<SosAuthenticator> authenticatorProvider;
    private final Provider<SosInterceptor> interceptorProvider;

    private NetworkModule_ProvideSosHttpClientFactory(Provider<SosInterceptor> interceptorProvider, Provider<SosAuthenticator> authenticatorProvider) {
        this.interceptorProvider = interceptorProvider;
        this.authenticatorProvider = authenticatorProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OkHttpClient get() {
        return provideSosHttpClient(this.interceptorProvider.get(), this.authenticatorProvider.get());
    }

    public static NetworkModule_ProvideSosHttpClientFactory create(Provider<SosInterceptor> interceptorProvider, Provider<SosAuthenticator> authenticatorProvider) {
        return new NetworkModule_ProvideSosHttpClientFactory(interceptorProvider, authenticatorProvider);
    }

    public static OkHttpClient provideSosHttpClient(SosInterceptor interceptor, SosAuthenticator authenticator) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideSosHttpClient(interceptor, authenticator));
    }
}
