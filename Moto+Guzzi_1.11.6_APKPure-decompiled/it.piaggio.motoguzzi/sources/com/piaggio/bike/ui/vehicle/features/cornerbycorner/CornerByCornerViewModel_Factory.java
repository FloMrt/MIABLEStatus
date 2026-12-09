package com.piaggio.bike.ui.vehicle.features.cornerbycorner;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class CornerByCornerViewModel_Factory implements Factory<CornerByCornerViewModel> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CornerByCornerViewModel get() {
        return newInstance();
    }

    public static CornerByCornerViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CornerByCornerViewModel newInstance() {
        return new CornerByCornerViewModel();
    }

    private static final class InstanceHolder {
        static final CornerByCornerViewModel_Factory INSTANCE = new CornerByCornerViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
