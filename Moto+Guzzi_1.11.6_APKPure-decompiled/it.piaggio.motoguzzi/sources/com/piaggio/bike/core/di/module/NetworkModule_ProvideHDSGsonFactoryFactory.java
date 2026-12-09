package com.piaggio.bike.core.di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class NetworkModule_ProvideHDSGsonFactoryFactory implements Factory<GsonConverterFactory> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public GsonConverterFactory get() {
        return provideHDSGsonFactory();
    }

    public static NetworkModule_ProvideHDSGsonFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GsonConverterFactory provideHDSGsonFactory() {
        return (GsonConverterFactory) Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideHDSGsonFactory());
    }

    private static final class InstanceHolder {
        static final NetworkModule_ProvideHDSGsonFactoryFactory INSTANCE = new NetworkModule_ProvideHDSGsonFactoryFactory();

        private InstanceHolder() {
        }
    }
}
