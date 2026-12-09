package com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class CornerByCornerWidgetViewModel_Factory implements Factory<CornerByCornerWidgetViewModel> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CornerByCornerWidgetViewModel get() {
        return newInstance();
    }

    public static CornerByCornerWidgetViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CornerByCornerWidgetViewModel newInstance() {
        return new CornerByCornerWidgetViewModel();
    }

    private static final class InstanceHolder {
        static final CornerByCornerWidgetViewModel_Factory INSTANCE = new CornerByCornerWidgetViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
