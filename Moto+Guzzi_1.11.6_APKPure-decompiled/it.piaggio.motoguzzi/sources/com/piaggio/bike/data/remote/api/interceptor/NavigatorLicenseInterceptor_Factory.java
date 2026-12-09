package com.piaggio.bike.data.remote.api.interceptor;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorLicenseInterceptor_Factory implements Factory<NavigatorLicenseInterceptor> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NavigatorLicenseInterceptor get() {
        return newInstance();
    }

    public static NavigatorLicenseInterceptor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NavigatorLicenseInterceptor newInstance() {
        return new NavigatorLicenseInterceptor();
    }

    private static final class InstanceHolder {
        static final NavigatorLicenseInterceptor_Factory INSTANCE = new NavigatorLicenseInterceptor_Factory();

        private InstanceHolder() {
        }
    }
}
