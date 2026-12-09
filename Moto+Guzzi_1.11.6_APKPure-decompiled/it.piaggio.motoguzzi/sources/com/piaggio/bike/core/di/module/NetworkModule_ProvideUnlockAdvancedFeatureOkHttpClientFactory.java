package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.authenticator.UnlockFeatureAuthenticator;
import com.piaggio.bike.data.remote.api.interceptor.UnlockFeatureInterceptor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideUnlockAdvancedFeatureOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<UnlockFeatureAuthenticator> authenticatorProvider;
    private final Provider<UnlockFeatureInterceptor> interceptorProvider;

    private NetworkModule_ProvideUnlockAdvancedFeatureOkHttpClientFactory(Provider<UnlockFeatureInterceptor> interceptorProvider, Provider<UnlockFeatureAuthenticator> authenticatorProvider) {
        this.interceptorProvider = interceptorProvider;
        this.authenticatorProvider = authenticatorProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OkHttpClient get() {
        return provideUnlockAdvancedFeatureOkHttpClient(this.interceptorProvider.get(), this.authenticatorProvider.get());
    }

    public static NetworkModule_ProvideUnlockAdvancedFeatureOkHttpClientFactory create(Provider<UnlockFeatureInterceptor> interceptorProvider, Provider<UnlockFeatureAuthenticator> authenticatorProvider) {
        return new NetworkModule_ProvideUnlockAdvancedFeatureOkHttpClientFactory(interceptorProvider, authenticatorProvider);
    }

    public static OkHttpClient provideUnlockAdvancedFeatureOkHttpClient(UnlockFeatureInterceptor interceptor, UnlockFeatureAuthenticator authenticator) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideUnlockAdvancedFeatureOkHttpClient(interceptor, authenticator));
    }
}
