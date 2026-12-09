package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.HDSApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideHDSApiFactory implements Factory<HDSApi> {
    private final Provider<Retrofit> retrofitProvider;

    private NetworkModule_ProvideHDSApiFactory(Provider<Retrofit> retrofitProvider) {
        this.retrofitProvider = retrofitProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public HDSApi get() {
        return provideHDSApi(this.retrofitProvider.get());
    }

    public static NetworkModule_ProvideHDSApiFactory create(Provider<Retrofit> retrofitProvider) {
        return new NetworkModule_ProvideHDSApiFactory(retrofitProvider);
    }

    public static HDSApi provideHDSApi(Retrofit retrofit) {
        return (HDSApi) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideHDSApi(retrofit));
    }
}
