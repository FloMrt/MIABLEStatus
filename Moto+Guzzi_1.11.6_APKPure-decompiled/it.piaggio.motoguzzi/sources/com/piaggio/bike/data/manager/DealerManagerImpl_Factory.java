package com.piaggio.bike.data.manager;

import com.piaggio.bike.data.remote.DealerRemoteDataSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DealerManagerImpl_Factory implements Factory<DealerManagerImpl> {
    private final Provider<DealerRemoteDataSource> dealerRemoteDataSourceProvider;

    private DealerManagerImpl_Factory(Provider<DealerRemoteDataSource> dealerRemoteDataSourceProvider) {
        this.dealerRemoteDataSourceProvider = dealerRemoteDataSourceProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DealerManagerImpl get() {
        return newInstance(this.dealerRemoteDataSourceProvider.get());
    }

    public static DealerManagerImpl_Factory create(Provider<DealerRemoteDataSource> dealerRemoteDataSourceProvider) {
        return new DealerManagerImpl_Factory(dealerRemoteDataSourceProvider);
    }

    public static DealerManagerImpl newInstance(DealerRemoteDataSource dealerRemoteDataSource) {
        return new DealerManagerImpl(dealerRemoteDataSource);
    }
}
