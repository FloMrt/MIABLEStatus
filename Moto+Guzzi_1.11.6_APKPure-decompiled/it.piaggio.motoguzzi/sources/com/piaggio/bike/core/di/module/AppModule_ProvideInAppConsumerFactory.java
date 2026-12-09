package com.piaggio.bike.core.di.module;

import android.content.Context;
import com.piaggio.bike.utils.InAppConsumer;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class AppModule_ProvideInAppConsumerFactory implements Factory<InAppConsumer> {
    private final Provider<Context> contextProvider;

    private AppModule_ProvideInAppConsumerFactory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public InAppConsumer get() {
        return provideInAppConsumer(this.contextProvider.get());
    }

    public static AppModule_ProvideInAppConsumerFactory create(Provider<Context> contextProvider) {
        return new AppModule_ProvideInAppConsumerFactory(contextProvider);
    }

    public static InAppConsumer provideInAppConsumer(Context context) {
        return (InAppConsumer) Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideInAppConsumer(context));
    }
}
