package com.piaggio.bike.data.remote;

import com.piaggio.bike.data.remote.api.NavigatorApi;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorLicenseRemoteDataSource_Factory implements Factory<NavigatorLicenseRemoteDataSource> {
    private final Provider<NavigatorApi> navigatorApiProvider;

    private NavigatorLicenseRemoteDataSource_Factory(Provider<NavigatorApi> navigatorApiProvider) {
        this.navigatorApiProvider = navigatorApiProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorLicenseRemoteDataSource get() {
        return newInstance(this.navigatorApiProvider.get());
    }

    public static NavigatorLicenseRemoteDataSource_Factory create(Provider<NavigatorApi> navigatorApiProvider) {
        return new NavigatorLicenseRemoteDataSource_Factory(navigatorApiProvider);
    }

    public static NavigatorLicenseRemoteDataSource newInstance(NavigatorApi navigatorApi) {
        return new NavigatorLicenseRemoteDataSource(navigatorApi);
    }
}
