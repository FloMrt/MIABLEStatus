package com.piaggio.bike.data.repository;

import com.piaggio.bike.data.remote.DeleteAccountRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class UserRepository_Factory implements Factory<UserRepository> {
    private final Provider<DeleteAccountRemoteDataSource> remoteDataSourceProvider;

    private UserRepository_Factory(Provider<DeleteAccountRemoteDataSource> remoteDataSourceProvider) {
        this.remoteDataSourceProvider = remoteDataSourceProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UserRepository get() {
        return newInstance(this.remoteDataSourceProvider.get());
    }

    public static UserRepository_Factory create(Provider<DeleteAccountRemoteDataSource> remoteDataSourceProvider) {
        return new UserRepository_Factory(remoteDataSourceProvider);
    }

    public static UserRepository newInstance(DeleteAccountRemoteDataSource remoteDataSource) {
        return new UserRepository(remoteDataSource);
    }
}
