package com.piaggio.bike.core.di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideGsonFactoryFactory implements Factory<GsonConverterFactory> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public GsonConverterFactory get() {
        return provideGsonFactory();
    }

    public static NetworkModule_ProvideGsonFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GsonConverterFactory provideGsonFactory() {
        return (GsonConverterFactory) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideGsonFactory());
    }

    private static final class InstanceHolder {
        static final NetworkModule_ProvideGsonFactoryFactory INSTANCE = new NetworkModule_ProvideGsonFactoryFactory();

        private InstanceHolder() {
        }
    }
}
