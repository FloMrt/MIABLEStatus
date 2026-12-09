package com.piaggio.bike.core.di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideHDSRetrofitFactory implements Factory<Retrofit> {
    private final Provider<OkHttpClient> clientProvider;
    private final Provider<GsonConverterFactory> gsonConverterFactoryProvider;

    private NetworkModule_ProvideHDSRetrofitFactory(Provider<OkHttpClient> clientProvider, Provider<GsonConverterFactory> gsonConverterFactoryProvider) {
        this.clientProvider = clientProvider;
        this.gsonConverterFactoryProvider = gsonConverterFactoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Retrofit get() {
        return provideHDSRetrofit(this.clientProvider.get(), this.gsonConverterFactoryProvider.get());
    }

    public static NetworkModule_ProvideHDSRetrofitFactory create(Provider<OkHttpClient> clientProvider, Provider<GsonConverterFactory> gsonConverterFactoryProvider) {
        return new NetworkModule_ProvideHDSRetrofitFactory(clientProvider, gsonConverterFactoryProvider);
    }

    public static Retrofit provideHDSRetrofit(OkHttpClient client, GsonConverterFactory gsonConverterFactory) {
        return (Retrofit) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideHDSRetrofit(client, gsonConverterFactory));
    }
}
