package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.api.UnlockApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideUnlockAdvancedFeatureApiFactory implements Factory<UnlockApi> {
    private final Provider<Retrofit> retrofitProvider;

    private NetworkModule_ProvideUnlockAdvancedFeatureApiFactory(Provider<Retrofit> retrofitProvider) {
        this.retrofitProvider = retrofitProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UnlockApi get() {
        return provideUnlockAdvancedFeatureApi(this.retrofitProvider.get());
    }

    public static NetworkModule_ProvideUnlockAdvancedFeatureApiFactory create(Provider<Retrofit> retrofitProvider) {
        return new NetworkModule_ProvideUnlockAdvancedFeatureApiFactory(retrofitProvider);
    }

    public static UnlockApi provideUnlockAdvancedFeatureApi(Retrofit retrofit) {
        return (UnlockApi) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideUnlockAdvancedFeatureApi(retrofit));
    }
}
