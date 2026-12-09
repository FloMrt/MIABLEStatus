package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.authenticator.CornerByCornerAuthenticator;
import com.piaggio.bike.data.remote.api.interceptor.CornerByCornerInterceptor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideCornerByCornerOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<CornerByCornerAuthenticator> authenticatorProvider;
    private final Provider<CornerByCornerInterceptor> interceptorProvider;

    private NetworkModule_ProvideCornerByCornerOkHttpClientFactory(Provider<CornerByCornerInterceptor> interceptorProvider, Provider<CornerByCornerAuthenticator> authenticatorProvider) {
        this.interceptorProvider = interceptorProvider;
        this.authenticatorProvider = authenticatorProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OkHttpClient get() {
        return provideCornerByCornerOkHttpClient(this.interceptorProvider.get(), this.authenticatorProvider.get());
    }

    public static NetworkModule_ProvideCornerByCornerOkHttpClientFactory create(Provider<CornerByCornerInterceptor> interceptorProvider, Provider<CornerByCornerAuthenticator> authenticatorProvider) {
        return new NetworkModule_ProvideCornerByCornerOkHttpClientFactory(interceptorProvider, authenticatorProvider);
    }

    public static OkHttpClient provideCornerByCornerOkHttpClient(CornerByCornerInterceptor interceptor, CornerByCornerAuthenticator authenticator) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideCornerByCornerOkHttpClient(interceptor, authenticator));
    }
}
