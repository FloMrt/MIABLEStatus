package com.piaggio.bike.ui.navigator.settings.mapDownload;

import dagger.MembersInjector;
import dagger.internal.Provider;
import it.dtales.aprilia.navigator.OfflineMapManager;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigatorMapDownloaderFragment_MembersInjector implements MembersInjector<NavigatorMapDownloaderFragment> {
    private final Provider<OfflineMapManager> offlineMapManagerProvider;

    private NavigatorMapDownloaderFragment_MembersInjector(Provider<OfflineMapManager> offlineMapManagerProvider) {
        this.offlineMapManagerProvider = offlineMapManagerProvider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NavigatorMapDownloaderFragment instance) {
        injectOfflineMapManager(instance, this.offlineMapManagerProvider.get());
    }

    public static MembersInjector<NavigatorMapDownloaderFragment> create(Provider<OfflineMapManager> offlineMapManagerProvider) {
        return new NavigatorMapDownloaderFragment_MembersInjector(offlineMapManagerProvider);
    }

    public static void injectOfflineMapManager(NavigatorMapDownloaderFragment instance, OfflineMapManager offlineMapManager) {
        instance.offlineMapManager = offlineMapManager;
    }
}
