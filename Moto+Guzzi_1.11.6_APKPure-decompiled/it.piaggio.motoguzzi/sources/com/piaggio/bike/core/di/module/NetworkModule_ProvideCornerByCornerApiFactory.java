package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.CornerByCornerApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideCornerByCornerApiFactory implements Factory<CornerByCornerApi> {
    private final Provider<Retrofit> retrofitProvider;

    private NetworkModule_ProvideCornerByCornerApiFactory(Provider<Retrofit> retrofitProvider) {
        this.retrofitProvider = retrofitProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CornerByCornerApi get() {
        return provideCornerByCornerApi(this.retrofitProvider.get());
    }

    public static NetworkModule_ProvideCornerByCornerApiFactory create(Provider<Retrofit> retrofitProvider) {
        return new NetworkModule_ProvideCornerByCornerApiFactory(retrofitProvider);
    }

    public static CornerByCornerApi provideCornerByCornerApi(Retrofit retrofit) {
        return (CornerByCornerApi) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideCornerByCornerApi(retrofit));
    }
}
