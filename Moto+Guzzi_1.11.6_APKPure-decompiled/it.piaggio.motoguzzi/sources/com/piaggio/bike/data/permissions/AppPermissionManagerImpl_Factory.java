package com.piaggio.bike.data.permissions;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class AppPermissionManagerImpl_Factory implements Factory<AppPermissionManagerImpl> {
    private final Provider<Context> contextProvider;

    private AppPermissionManagerImpl_Factory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public AppPermissionManagerImpl get() {
        return newInstance(this.contextProvider.get());
    }

    public static AppPermissionManagerImpl_Factory create(Provider<Context> contextProvider) {
        return new AppPermissionManagerImpl_Factory(contextProvider);
    }

    public static AppPermissionManagerImpl newInstance(Context context) {
        return new AppPermissionManagerImpl(context);
    }
}
