package com.piaggio.bike.core.di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideNavigatorRetrofitFactory implements Factory<Retrofit> {
    private final Provider<OkHttpClient> clientProvider;
    private final Provider<GsonConverterFactory> gsonConverterFactoryProvider;

    private NetworkModule_ProvideNavigatorRetrofitFactory(Provider<OkHttpClient> clientProvider, Provider<GsonConverterFactory> gsonConverterFactoryProvider) {
        this.clientProvider = clientProvider;
        this.gsonConverterFactoryProvider = gsonConverterFactoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Retrofit get() {
        return provideNavigatorRetrofit(this.clientProvider.get(), this.gsonConverterFactoryProvider.get());
    }

    public static NetworkModule_ProvideNavigatorRetrofitFactory create(Provider<OkHttpClient> clientProvider, Provider<GsonConverterFactory> gsonConverterFactoryProvider) {
        return new NetworkModule_ProvideNavigatorRetrofitFactory(clientProvider, gsonConverterFactoryProvider);
    }

    public static Retrofit provideNavigatorRetrofit(OkHttpClient client, GsonConverterFactory gsonConverterFactory) {
        return (Retrofit) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideNavigatorRetrofit(client, gsonConverterFactory));
    }
}
