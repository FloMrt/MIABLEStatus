package com.piaggio.bike.data.repository;

import android.content.Context;
import com.piaggio.bike.data.remote.api.CornerByCornerApi;
import com.piaggio.bike.database.dao.CircuitDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CircuitsRepositoryImpl_Factory implements Factory<CircuitsRepositoryImpl> {
    private final Provider<CornerByCornerApi> apiProvider;
    private final Provider<Context> appContextProvider;
    private final Provider<CircuitDao> circuitDaoProvider;

    private CircuitsRepositoryImpl_Factory(Provider<CornerByCornerApi> apiProvider, Provider<CircuitDao> circuitDaoProvider, Provider<Context> appContextProvider) {
        this.apiProvider = apiProvider;
        this.circuitDaoProvider = circuitDaoProvider;
        this.appContextProvider = appContextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CircuitsRepositoryImpl get() {
        return newInstance(this.apiProvider.get(), this.circuitDaoProvider.get(), this.appContextProvider.get());
    }

    public static CircuitsRepositoryImpl_Factory create(Provider<CornerByCornerApi> apiProvider, Provider<CircuitDao> circuitDaoProvider, Provider<Context> appContextProvider) {
        return new CircuitsRepositoryImpl_Factory(apiProvider, circuitDaoProvider, appContextProvider);
    }

    public static CircuitsRepositoryImpl newInstance(CornerByCornerApi api, CircuitDao circuitDao, Context appContext) {
        return new CircuitsRepositoryImpl(api, circuitDao, appContext);
    }
}
