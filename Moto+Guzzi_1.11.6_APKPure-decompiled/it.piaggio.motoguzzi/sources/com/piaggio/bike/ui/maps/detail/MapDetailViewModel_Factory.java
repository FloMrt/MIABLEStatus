package com.piaggio.bike.ui.maps.detail;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class MapDetailViewModel_Factory implements Factory<MapDetailViewModel> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public MapDetailViewModel get() {
        return newInstance();
    }

    public static MapDetailViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static MapDetailViewModel newInstance() {
        return new MapDetailViewModel();
    }

    private static final class InstanceHolder {
        static final MapDetailViewModel_Factory INSTANCE = new MapDetailViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
