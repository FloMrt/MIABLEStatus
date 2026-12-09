package com.piaggio.bike.core.di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideCornerByCornerRetrofitFactory implements Factory<Retrofit> {
    private final Provider<OkHttpClient> clientProvider;

    private NetworkModule_ProvideCornerByCornerRetrofitFactory(Provider<OkHttpClient> clientProvider) {
        this.clientProvider = clientProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Retrofit get() {
        return provideCornerByCornerRetrofit(this.clientProvider.get());
    }

    public static NetworkModule_ProvideCornerByCornerRetrofitFactory create(Provider<OkHttpClient> clientProvider) {
        return new NetworkModule_ProvideCornerByCornerRetrofitFactory(clientProvider);
    }

    public static Retrofit provideCornerByCornerRetrofit(OkHttpClient client) {
        return (Retrofit) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideCornerByCornerRetrofit(client));
    }
}
