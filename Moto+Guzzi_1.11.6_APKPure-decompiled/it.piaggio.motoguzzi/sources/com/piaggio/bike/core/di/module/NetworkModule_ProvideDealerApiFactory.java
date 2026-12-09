package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.DealerApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideDealerApiFactory implements Factory<DealerApi> {
    private final Provider<Retrofit> retrofitProvider;

    private NetworkModule_ProvideDealerApiFactory(Provider<Retrofit> retrofitProvider) {
        this.retrofitProvider = retrofitProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DealerApi get() {
        return provideDealerApi(this.retrofitProvider.get());
    }

    public static NetworkModule_ProvideDealerApiFactory create(Provider<Retrofit> retrofitProvider) {
        return new NetworkModule_ProvideDealerApiFactory(retrofitProvider);
    }

    public static DealerApi provideDealerApi(Retrofit retrofit) {
        return (DealerApi) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideDealerApi(retrofit));
    }
}
