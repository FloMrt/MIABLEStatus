package com.piaggio.bike.data.remote;

import com.piaggio.bike.data.remote.api.DealerApi;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class DealerRemoteDataSource_Factory implements Factory<DealerRemoteDataSource> {
    private final Provider<DealerApi> dealerApiProvider;

    private DealerRemoteDataSource_Factory(Provider<DealerApi> dealerApiProvider) {
        this.dealerApiProvider = dealerApiProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DealerRemoteDataSource get() {
        return newInstance(this.dealerApiProvider.get());
    }

    public static DealerRemoteDataSource_Factory create(Provider<DealerApi> dealerApiProvider) {
        return new DealerRemoteDataSource_Factory(dealerApiProvider);
    }

    public static DealerRemoteDataSource newInstance(DealerApi dealerApi) {
        return new DealerRemoteDataSource(dealerApi);
    }
}
