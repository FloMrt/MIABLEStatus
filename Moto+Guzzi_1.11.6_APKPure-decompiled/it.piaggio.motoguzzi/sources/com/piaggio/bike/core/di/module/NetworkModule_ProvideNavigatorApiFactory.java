package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.NavigatorApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideNavigatorApiFactory implements Factory<NavigatorApi> {
    private final Provider<Retrofit> retrofitProvider;

    private NetworkModule_ProvideNavigatorApiFactory(Provider<Retrofit> retrofitProvider) {
        this.retrofitProvider = retrofitProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorApi get() {
        return provideNavigatorApi(this.retrofitProvider.get());
    }

    public static NetworkModule_ProvideNavigatorApiFactory create(Provider<Retrofit> retrofitProvider) {
        return new NetworkModule_ProvideNavigatorApiFactory(retrofitProvider);
    }

    public static NavigatorApi provideNavigatorApi(Retrofit retrofit) {
        return (NavigatorApi) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideNavigatorApi(retrofit));
    }
}
