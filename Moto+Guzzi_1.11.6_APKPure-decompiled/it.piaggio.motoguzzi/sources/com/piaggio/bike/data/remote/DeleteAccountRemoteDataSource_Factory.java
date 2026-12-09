package com.piaggio.bike.data.remote;

import com.piaggio.bike.data.remote.api.UserApi;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class DeleteAccountRemoteDataSource_Factory implements Factory<DeleteAccountRemoteDataSource> {
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;
    private final Provider<UserApi> userApiProvider;

    private DeleteAccountRemoteDataSource_Factory(Provider<UserApi> userApiProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        this.userApiProvider = userApiProvider;
        this.ioDispatcherProvider = ioDispatcherProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DeleteAccountRemoteDataSource get() {
        return newInstance(this.userApiProvider.get(), this.ioDispatcherProvider.get());
    }

    public static DeleteAccountRemoteDataSource_Factory create(Provider<UserApi> userApiProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        return new DeleteAccountRemoteDataSource_Factory(userApiProvider, ioDispatcherProvider);
    }

    public static DeleteAccountRemoteDataSource newInstance(UserApi userApi, CoroutineDispatcher ioDispatcher) {
        return new DeleteAccountRemoteDataSource(userApi, ioDispatcher);
    }
}
