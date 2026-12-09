package com.piaggio.bike.ui.vehicle.features.purchase.detail;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class FeaturePurchaseDetailViewModel_Factory implements Factory<FeaturePurchaseDetailViewModel> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public FeaturePurchaseDetailViewModel get() {
        return newInstance();
    }

    public static FeaturePurchaseDetailViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FeaturePurchaseDetailViewModel newInstance() {
        return new FeaturePurchaseDetailViewModel();
    }

    private static final class InstanceHolder {
        static final FeaturePurchaseDetailViewModel_Factory INSTANCE = new FeaturePurchaseDetailViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
