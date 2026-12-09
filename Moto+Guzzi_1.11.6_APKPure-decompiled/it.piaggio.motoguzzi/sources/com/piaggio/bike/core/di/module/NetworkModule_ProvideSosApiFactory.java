package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.service.SosApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideSosApiFactory implements Factory<SosApi> {
    private final Provider<Retrofit> retrofitProvider;

    private NetworkModule_ProvideSosApiFactory(Provider<Retrofit> retrofitProvider) {
        this.retrofitProvider = retrofitProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosApi get() {
        return provideSosApi(this.retrofitProvider.get());
    }

    public static NetworkModule_ProvideSosApiFactory create(Provider<Retrofit> retrofitProvider) {
        return new NetworkModule_ProvideSosApiFactory(retrofitProvider);
    }

    public static SosApi provideSosApi(Retrofit retrofit) {
        return (SosApi) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideSosApi(retrofit));
    }
}
