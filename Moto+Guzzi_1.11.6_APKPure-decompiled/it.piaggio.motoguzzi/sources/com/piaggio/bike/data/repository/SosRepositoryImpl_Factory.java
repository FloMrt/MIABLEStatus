package com.piaggio.bike.data.repository;

import com.google.gson.Gson;
import com.piaggio.bike.data.remote.api.service.SosApi;
import com.piaggio.bike.database.dao.SosConnectionDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SosRepositoryImpl_Factory implements Factory<SosRepositoryImpl> {
    private final Provider<Gson> gsonProvider;
    private final Provider<SosApi> sosApiProvider;
    private final Provider<SosConnectionDao> sosConnectionDaoProvider;

    private SosRepositoryImpl_Factory(Provider<SosApi> sosApiProvider, Provider<SosConnectionDao> sosConnectionDaoProvider, Provider<Gson> gsonProvider) {
        this.sosApiProvider = sosApiProvider;
        this.sosConnectionDaoProvider = sosConnectionDaoProvider;
        this.gsonProvider = gsonProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SosRepositoryImpl get() {
        return newInstance(this.sosApiProvider.get(), this.sosConnectionDaoProvider.get(), this.gsonProvider.get());
    }

    public static SosRepositoryImpl_Factory create(Provider<SosApi> sosApiProvider, Provider<SosConnectionDao> sosConnectionDaoProvider, Provider<Gson> gsonProvider) {
        return new SosRepositoryImpl_Factory(sosApiProvider, sosConnectionDaoProvider, gsonProvider);
    }

    public static SosRepositoryImpl newInstance(SosApi sosApi, SosConnectionDao sosConnectionDao, Gson gson) {
        return new SosRepositoryImpl(sosApi, sosConnectionDao, gson);
    }
}
