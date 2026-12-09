package com.piaggio.bike.ui.vehicle.features.catalog;

import com.piaggio.bike.data.manager.UnlockFeatureManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class FeatureCatalogViewModel_Factory implements Factory<FeatureCatalogViewModel> {
    private final Provider<UnlockFeatureManager> unlockFeatureManagerProvider;

    private FeatureCatalogViewModel_Factory(Provider<UnlockFeatureManager> unlockFeatureManagerProvider) {
        this.unlockFeatureManagerProvider = unlockFeatureManagerProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public FeatureCatalogViewModel get() {
        return newInstance(this.unlockFeatureManagerProvider.get());
    }

    public static FeatureCatalogViewModel_Factory create(Provider<UnlockFeatureManager> unlockFeatureManagerProvider) {
        return new FeatureCatalogViewModel_Factory(unlockFeatureManagerProvider);
    }

    public static FeatureCatalogViewModel newInstance(UnlockFeatureManager unlockFeatureManager) {
        return new FeatureCatalogViewModel(unlockFeatureManager);
    }
}
