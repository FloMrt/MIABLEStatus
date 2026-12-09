package com.piaggio.bike.ui.maps.dealerlocator;

import com.piaggio.bike.data.manager.DealerManager;
import com.piaggio.bike.utils.LocationHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class DealerLocatorViewModel_Factory implements Factory<DealerLocatorViewModel> {
    private final Provider<DealerManager> dealerManagerProvider;
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;
    private final Provider<LocationHelper> locationHelperProvider;

    private DealerLocatorViewModel_Factory(Provider<DealerManager> dealerManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider, Provider<LocationHelper> locationHelperProvider) {
        this.dealerManagerProvider = dealerManagerProvider;
        this.ioDispatcherProvider = ioDispatcherProvider;
        this.locationHelperProvider = locationHelperProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DealerLocatorViewModel get() {
        return newInstance(this.dealerManagerProvider.get(), this.ioDispatcherProvider.get(), this.locationHelperProvider.get());
    }

    public static DealerLocatorViewModel_Factory create(Provider<DealerManager> dealerManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider, Provider<LocationHelper> locationHelperProvider) {
        return new DealerLocatorViewModel_Factory(dealerManagerProvider, ioDispatcherProvider, locationHelperProvider);
    }

    public static DealerLocatorViewModel newInstance(DealerManager dealerManager, CoroutineDispatcher ioDispatcher, LocationHelper locationHelper) {
        return new DealerLocatorViewModel(dealerManager, ioDispatcher, locationHelper);
    }
}
