package com.piaggio.bike.core.di.module;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class ConstantModule_ProvideBrandFactory implements Factory<String> {
    private final Provider<Context> contextProvider;

    private ConstantModule_ProvideBrandFactory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public String get() {
        return provideBrand(this.contextProvider.get());
    }

    public static ConstantModule_ProvideBrandFactory create(Provider<Context> contextProvider) {
        return new ConstantModule_ProvideBrandFactory(contextProvider);
    }

    public static String provideBrand(Context context) {
        return (String) Preconditions.checkNotNullFromProvides(ConstantModule.INSTANCE.provideBrand(context));
    }
}
