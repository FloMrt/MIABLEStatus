package it.dtales.aprilia.navigator;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class OfflineMapManager_Factory implements Factory<OfflineMapManager> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public OfflineMapManager get() {
        return newInstance();
    }

    public static OfflineMapManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OfflineMapManager newInstance() {
        return new OfflineMapManager();
    }

    private static final class InstanceHolder {
        static final OfflineMapManager_Factory INSTANCE = new OfflineMapManager_Factory();

        private InstanceHolder() {
        }
    }
}
