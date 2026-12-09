package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.UserApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideUserApiFactory implements Factory<UserApi> {
    private final Provider<Retrofit> retrofitProvider;

    private NetworkModule_ProvideUserApiFactory(Provider<Retrofit> retrofitProvider) {
        this.retrofitProvider = retrofitProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UserApi get() {
        return provideUserApi(this.retrofitProvider.get());
    }

    public static NetworkModule_ProvideUserApiFactory create(Provider<Retrofit> retrofitProvider) {
        return new NetworkModule_ProvideUserApiFactory(retrofitProvider);
    }

    public static UserApi provideUserApi(Retrofit retrofit) {
        return (UserApi) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideUserApi(retrofit));
    }
}
