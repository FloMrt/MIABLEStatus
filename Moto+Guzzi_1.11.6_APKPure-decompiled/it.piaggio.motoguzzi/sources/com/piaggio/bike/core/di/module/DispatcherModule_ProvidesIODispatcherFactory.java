package com.piaggio.bike.core.di.module;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class DispatcherModule_ProvidesIODispatcherFactory implements Factory<CoroutineDispatcher> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CoroutineDispatcher get() {
        return providesIODispatcher();
    }

    public static DispatcherModule_ProvidesIODispatcherFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CoroutineDispatcher providesIODispatcher() {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(DispatcherModule.INSTANCE.providesIODispatcher());
    }

    private static final class InstanceHolder {
        static final DispatcherModule_ProvidesIODispatcherFactory INSTANCE = new DispatcherModule_ProvidesIODispatcherFactory();

        private InstanceHolder() {
        }
    }
}
