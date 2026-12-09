package com.piaggio.bike.ui.vehicle.features.purchase.process;

import com.piaggio.bike.data.manager.UnlockFeatureManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class FeaturePurchaseProcessViewModel_Factory implements Factory<FeaturePurchaseProcessViewModel> {
    private final Provider<String> brandProvider;
    private final Provider<UnlockFeatureManager> unlockFeatureManagerProvider;

    private FeaturePurchaseProcessViewModel_Factory(Provider<UnlockFeatureManager> unlockFeatureManagerProvider, Provider<String> brandProvider) {
        this.unlockFeatureManagerProvider = unlockFeatureManagerProvider;
        this.brandProvider = brandProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public FeaturePurchaseProcessViewModel get() {
        return newInstance(this.unlockFeatureManagerProvider.get(), this.brandProvider.get());
    }

    public static FeaturePurchaseProcessViewModel_Factory create(Provider<UnlockFeatureManager> unlockFeatureManagerProvider, Provider<String> brandProvider) {
        return new FeaturePurchaseProcessViewModel_Factory(unlockFeatureManagerProvider, brandProvider);
    }

    public static FeaturePurchaseProcessViewModel newInstance(UnlockFeatureManager unlockFeatureManager, String brand) {
        return new FeaturePurchaseProcessViewModel(unlockFeatureManager, brand);
    }
}
