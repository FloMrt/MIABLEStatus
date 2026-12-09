package com.piaggio.bike.data.remote.api.authenticator;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class HDSTokenProvider_Factory implements Factory<HDSTokenProvider> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public HDSTokenProvider get() {
        return newInstance();
    }

    public static HDSTokenProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HDSTokenProvider newInstance() {
        return new HDSTokenProvider();
    }

    private static final class InstanceHolder {
        static final HDSTokenProvider_Factory INSTANCE = new HDSTokenProvider_Factory();

        private InstanceHolder() {
        }
    }
}
