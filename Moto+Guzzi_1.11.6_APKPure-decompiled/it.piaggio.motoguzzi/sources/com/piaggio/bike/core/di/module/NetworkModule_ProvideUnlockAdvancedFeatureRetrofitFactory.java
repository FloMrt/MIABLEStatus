package com.piaggio.bike.core.di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideUnlockAdvancedFeatureRetrofitFactory implements Factory<Retrofit> {
    private final Provider<OkHttpClient> clientProvider;
    private final Provider<GsonConverterFactory> gsonConverterFactoryProvider;

    private NetworkModule_ProvideUnlockAdvancedFeatureRetrofitFactory(Provider<OkHttpClient> clientProvider, Provider<GsonConverterFactory> gsonConverterFactoryProvider) {
        this.clientProvider = clientProvider;
        this.gsonConverterFactoryProvider = gsonConverterFactoryProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Retrofit get() {
        return provideUnlockAdvancedFeatureRetrofit(this.clientProvider.get(), this.gsonConverterFactoryProvider.get());
    }

    public static NetworkModule_ProvideUnlockAdvancedFeatureRetrofitFactory create(Provider<OkHttpClient> clientProvider, Provider<GsonConverterFactory> gsonConverterFactoryProvider) {
        return new NetworkModule_ProvideUnlockAdvancedFeatureRetrofitFactory(clientProvider, gsonConverterFactoryProvider);
    }

    public static Retrofit provideUnlockAdvancedFeatureRetrofit(OkHttpClient client, GsonConverterFactory gsonConverterFactory) {
        return (Retrofit) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideUnlockAdvancedFeatureRetrofit(client, gsonConverterFactory));
    }
}
