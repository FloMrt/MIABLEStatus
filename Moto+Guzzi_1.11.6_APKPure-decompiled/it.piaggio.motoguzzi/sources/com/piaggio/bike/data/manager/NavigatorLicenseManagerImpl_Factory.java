package com.piaggio.bike.data.manager;

import com.piaggio.bike.data.local.NavigatorLicenseLocalDataSource;
import com.piaggio.bike.data.remote.NavigatorLicenseRemoteDataSource;
import com.piaggio.bike.utils.InAppConsumer;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorLicenseManagerImpl_Factory implements Factory<NavigatorLicenseManagerImpl> {
    private final Provider<InAppConsumer> inAppConsumerProvider;
    private final Provider<NavigatorLicenseLocalDataSource> navigatorLicenseLocalDataSourceProvider;
    private final Provider<NavigatorLicenseRemoteDataSource> navigatorLicenseRemoteDataSourceProvider;

    private NavigatorLicenseManagerImpl_Factory(Provider<NavigatorLicenseRemoteDataSource> navigatorLicenseRemoteDataSourceProvider, Provider<NavigatorLicenseLocalDataSource> navigatorLicenseLocalDataSourceProvider, Provider<InAppConsumer> inAppConsumerProvider) {
        this.navigatorLicenseRemoteDataSourceProvider = navigatorLicenseRemoteDataSourceProvider;
        this.navigatorLicenseLocalDataSourceProvider = navigatorLicenseLocalDataSourceProvider;
        this.inAppConsumerProvider = inAppConsumerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorLicenseManagerImpl get() {
        return newInstance(this.navigatorLicenseRemoteDataSourceProvider.get(), this.navigatorLicenseLocalDataSourceProvider.get(), this.inAppConsumerProvider.get());
    }

    public static NavigatorLicenseManagerImpl_Factory create(Provider<NavigatorLicenseRemoteDataSource> navigatorLicenseRemoteDataSourceProvider, Provider<NavigatorLicenseLocalDataSource> navigatorLicenseLocalDataSourceProvider, Provider<InAppConsumer> inAppConsumerProvider) {
        return new NavigatorLicenseManagerImpl_Factory(navigatorLicenseRemoteDataSourceProvider, navigatorLicenseLocalDataSourceProvider, inAppConsumerProvider);
    }

    public static NavigatorLicenseManagerImpl newInstance(NavigatorLicenseRemoteDataSource navigatorLicenseRemoteDataSource, NavigatorLicenseLocalDataSource navigatorLicenseLocalDataSource, InAppConsumer inAppConsumer) {
        return new NavigatorLicenseManagerImpl(navigatorLicenseRemoteDataSource, navigatorLicenseLocalDataSource, inAppConsumer);
    }
}
