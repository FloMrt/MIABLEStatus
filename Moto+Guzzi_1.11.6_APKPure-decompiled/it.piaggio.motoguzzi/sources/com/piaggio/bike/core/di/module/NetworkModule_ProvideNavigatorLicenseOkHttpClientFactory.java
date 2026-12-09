package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.interceptor.NavigatorLicenseInterceptor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideNavigatorLicenseOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<NavigatorLicenseInterceptor> interceptorProvider;

    private NetworkModule_ProvideNavigatorLicenseOkHttpClientFactory(Provider<NavigatorLicenseInterceptor> interceptorProvider) {
        this.interceptorProvider = interceptorProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OkHttpClient get() {
        return provideNavigatorLicenseOkHttpClient(this.interceptorProvider.get());
    }

    public static NetworkModule_ProvideNavigatorLicenseOkHttpClientFactory create(Provider<NavigatorLicenseInterceptor> interceptorProvider) {
        return new NetworkModule_ProvideNavigatorLicenseOkHttpClientFactory(interceptorProvider);
    }

    public static OkHttpClient provideNavigatorLicenseOkHttpClient(NavigatorLicenseInterceptor interceptor) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideNavigatorLicenseOkHttpClient(interceptor));
    }
}
