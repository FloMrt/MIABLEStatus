package com.piaggio.bike.data.backupdata;

import com.piaggio.bike.database.dao.VehicleDao;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class BluetoothConnectionRestorer_Factory implements Factory<BluetoothConnectionRestorer> {
    private final Provider<VehicleDao> vehicleDaoProvider;

    private BluetoothConnectionRestorer_Factory(Provider<VehicleDao> vehicleDaoProvider) {
        this.vehicleDaoProvider = vehicleDaoProvider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public BluetoothConnectionRestorer get() {
        return newInstance(this.vehicleDaoProvider.get());
    }

    public static BluetoothConnectionRestorer_Factory create(Provider<VehicleDao> vehicleDaoProvider) {
        return new BluetoothConnectionRestorer_Factory(vehicleDaoProvider);
    }

    public static BluetoothConnectionRestorer newInstance(VehicleDao vehicleDao) {
        return new BluetoothConnectionRestorer(vehicleDao);
    }
}
