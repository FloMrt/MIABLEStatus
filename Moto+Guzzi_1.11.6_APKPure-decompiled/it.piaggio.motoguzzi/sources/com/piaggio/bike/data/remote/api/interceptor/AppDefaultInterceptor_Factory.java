package com.piaggio.bike.data.remote.api.interceptor;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class AppDefaultInterceptor_Factory implements Factory<AppDefaultInterceptor> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AppDefaultInterceptor get() {
        return newInstance();
    }

    public static AppDefaultInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AppDefaultInterceptor newInstance() {
        return new AppDefaultInterceptor();
    }

    private static final class InstanceHolder {
        static final AppDefaultInterceptor_Factory INSTANCE = new AppDefaultInterceptor_Factory();

        private InstanceHolder() {
        }
    }
}
