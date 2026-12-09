package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.remote.DeleteAccountRemoteDataSource;
import com.piaggio.bike.data.repository.UserRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class RepositoryModule_ProvideUserRepositoryFactory implements Factory<UserRepository> {
    private final Provider<DeleteAccountRemoteDataSource> remoteDataSourceProvider;

    private RepositoryModule_ProvideUserRepositoryFactory(Provider<DeleteAccountRemoteDataSource> remoteDataSourceProvider) {
        this.remoteDataSourceProvider = remoteDataSourceProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public UserRepository get() {
        return provideUserRepository(this.remoteDataSourceProvider.get());
    }

    public static RepositoryModule_ProvideUserRepositoryFactory create(Provider<DeleteAccountRemoteDataSource> remoteDataSourceProvider) {
        return new RepositoryModule_ProvideUserRepositoryFactory(remoteDataSourceProvider);
    }

    public static UserRepository provideUserRepository(DeleteAccountRemoteDataSource remoteDataSource) {
        return (UserRepository) Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideUserRepository(remoteDataSource));
    }
}
