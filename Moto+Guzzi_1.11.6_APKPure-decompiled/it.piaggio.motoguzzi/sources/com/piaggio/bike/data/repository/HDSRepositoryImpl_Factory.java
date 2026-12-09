package com.piaggio.bike.data.repository;

import android.content.Context;
import com.piaggio.bike.data.remote.api.HDSApi;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class HDSRepositoryImpl_Factory implements Factory<HDSRepositoryImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<HDSApi> hdsApiProvider;

    private HDSRepositoryImpl_Factory(Provider<Context> contextProvider, Provider<HDSApi> hdsApiProvider) {
        this.contextProvider = contextProvider;
        this.hdsApiProvider = hdsApiProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public HDSRepositoryImpl get() {
        return newInstance(this.contextProvider.get(), this.hdsApiProvider.get());
    }

    public static HDSRepositoryImpl_Factory create(Provider<Context> contextProvider, Provider<HDSApi> hdsApiProvider) {
        return new HDSRepositoryImpl_Factory(contextProvider, hdsApiProvider);
    }

    public static HDSRepositoryImpl newInstance(Context context, HDSApi hdsApi) {
        return new HDSRepositoryImpl(context, hdsApi);
    }
}
