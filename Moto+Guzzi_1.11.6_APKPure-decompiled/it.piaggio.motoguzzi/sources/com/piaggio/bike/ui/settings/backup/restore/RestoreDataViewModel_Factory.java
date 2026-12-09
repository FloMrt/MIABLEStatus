package com.piaggio.bike.ui.settings.backup.restore;

import com.piaggio.bike.data.backupdata.BackupDataManager;
import com.piaggio.bike.data.backupdata.BluetoothConnectionRestorer;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes4.dex */
public final class RestoreDataViewModel_Factory implements Factory<RestoreDataViewModel> {
    private final Provider<BackupDataManager> backupDataManagerProvider;
    private final Provider<BluetoothConnectionRestorer> bluetoothConnectionRestorerProvider;
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;

    private RestoreDataViewModel_Factory(Provider<BackupDataManager> backupDataManagerProvider, Provider<BluetoothConnectionRestorer> bluetoothConnectionRestorerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        this.backupDataManagerProvider = backupDataManagerProvider;
        this.bluetoothConnectionRestorerProvider = bluetoothConnectionRestorerProvider;
        this.ioDispatcherProvider = ioDispatcherProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public RestoreDataViewModel get() {
        return newInstance(this.backupDataManagerProvider.get(), this.bluetoothConnectionRestorerProvider.get(), this.ioDispatcherProvider.get());
    }

    public static RestoreDataViewModel_Factory create(Provider<BackupDataManager> backupDataManagerProvider, Provider<BluetoothConnectionRestorer> bluetoothConnectionRestorerProvider, Provider<CoroutineDispatcher> ioDispatcherProvider) {
        return new RestoreDataViewModel_Factory(backupDataManagerProvider, bluetoothConnectionRestorerProvider, ioDispatcherProvider);
    }

    public static RestoreDataViewModel newInstance(BackupDataManager backupDataManager, BluetoothConnectionRestorer bluetoothConnectionRestorer, CoroutineDispatcher ioDispatcher) {
        return new RestoreDataViewModel(backupDataManager, bluetoothConnectionRestorer, ioDispatcher);
    }
}
