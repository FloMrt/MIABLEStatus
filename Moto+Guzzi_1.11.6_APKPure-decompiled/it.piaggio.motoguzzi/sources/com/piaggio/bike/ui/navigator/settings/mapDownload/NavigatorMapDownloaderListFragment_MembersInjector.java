package com.piaggio.bike.ui.navigator.settings.mapDownload;

import dagger.MembersInjector;
import dagger.internal.Provider;
import it.dtales.aprilia.navigator.OfflineMapManager;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorMapDownloaderListFragment_MembersInjector implements MembersInjector<NavigatorMapDownloaderListFragment> {
    private final Provider<OfflineMapManager> offlineMapManagerProvider;

    private NavigatorMapDownloaderListFragment_MembersInjector(Provider<OfflineMapManager> offlineMapManagerProvider) {
        this.offlineMapManagerProvider = offlineMapManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NavigatorMapDownloaderListFragment instance) {
        injectOfflineMapManager(instance, this.offlineMapManagerProvider.get());
    }

    public static MembersInjector<NavigatorMapDownloaderListFragment> create(Provider<OfflineMapManager> offlineMapManagerProvider) {
        return new NavigatorMapDownloaderListFragment_MembersInjector(offlineMapManagerProvider);
    }

    public static void injectOfflineMapManager(NavigatorMapDownloaderListFragment instance, OfflineMapManager offlineMapManager) {
        instance.offlineMapManager = offlineMapManager;
    }
}
