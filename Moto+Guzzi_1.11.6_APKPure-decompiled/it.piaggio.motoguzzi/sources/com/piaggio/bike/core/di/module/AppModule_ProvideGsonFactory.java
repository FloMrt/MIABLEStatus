package com.piaggio.bike.core.di.module;

import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class AppModule_ProvideGsonFactory implements Factory<Gson> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public Gson get() {
        return provideGson();
    }

    public static AppModule_ProvideGsonFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Gson provideGson() {
        return (Gson) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideGson());
    }

    private static final class InstanceHolder {
        static final AppModule_ProvideGsonFactory INSTANCE = new AppModule_ProvideGsonFactory();

        private InstanceHolder() {
        }
    }
}
