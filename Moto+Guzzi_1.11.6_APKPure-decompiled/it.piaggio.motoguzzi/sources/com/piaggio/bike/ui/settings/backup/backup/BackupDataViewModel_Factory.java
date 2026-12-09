package com.piaggio.bike.ui.settings.backup.backup;

import com.piaggio.bike.data.backupdata.BackupDataManager;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class BackupDataViewModel_Factory implements Factory<BackupDataViewModel> {
    private final Provider<BackupDataManager> backupDataManagerProvider;
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;

    private BackupDataViewModel_Factory(Provider<BackupDataManager> backupDataManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        this.backupDataManagerProvider = backupDataManagerProvider;
        this.ioDispatcherProvider = ioDispatcherProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public BackupDataViewModel get() {
        return newInstance(this.backupDataManagerProvider.get(), this.ioDispatcherProvider.get());
    }

    public static BackupDataViewModel_Factory create(Provider<BackupDataManager> backupDataManagerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        return new BackupDataViewModel_Factory(backupDataManagerProvider, ioDispatcherProvider);
    }

    public static BackupDataViewModel newInstance(BackupDataManager backupDataManager, CoroutineDispatcher ioDispatcher) {
        return new BackupDataViewModel(backupDataManager, ioDispatcher);
    }
}
