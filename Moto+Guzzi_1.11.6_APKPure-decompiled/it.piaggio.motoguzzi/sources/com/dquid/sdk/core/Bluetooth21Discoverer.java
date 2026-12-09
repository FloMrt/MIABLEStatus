package com.dquid.sdk.core;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes.dex */
class Bluetooth21Discoverer extends Discoverer {
    private static final int DQIO_NAME_LEN = 20;
    private static final String DQIO_NAME_PREFIX = "DQIO";
    private Context applicationContext;
    private DQConnectivityType connectivityType;
    private BluetoothAdapter mBluetoothAdapter;
    private final BroadcastReceiver mReceiver;

    Bluetooth21Discoverer(DiscovererListener discovererListener) {
        super(discovererListener);
        this.connectivityType = DQConnectivityType.Bluetooth_2_1;
        this.mReceiver = new BroadcastReceiver() { // from class: com.dquid.sdk.core.Bluetooth21Discoverer.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    try {
                        String action = intent.getAction();
                        if (action.hashCode() == 1167529923 && action.equals("android.bluetooth.device.action.FOUND")) {
                            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            if (bluetoothDevice != null && bluetoothDevice.getName() != null && bluetoothDevice.getName().startsWith(Bluetooth21Discoverer.DQIO_NAME_PREFIX) && bluetoothDevice.getName().length() == 20) {
                                try {
                                    Bluetooth21Discoverer.this.listener.onDQUnitDiscovered(bluetoothDevice.getName().substring(4), new BluetoothClassicIdentifier(bluetoothDevice));
                                } catch (Exception e) {
                                    Bluetooth21Discoverer.this.listener.onDiscoveryError(new DQError(e.getMessage()));
                                }
                            }
                        } else {
                            Bluetooth21Discoverer.this.listener.onDiscoveryError(new DQError(2, "Bluetooth discoverer received an action it can't handle!"));
                        }
                    } catch (IllegalStateException e2) {
                        Bluetooth21Discoverer.this.listener.onDiscoveryError(new DQError(e2.getMessage()));
                    }
                } catch (Exception unused) {
                    Bluetooth21Discoverer.this.listener.onDiscoveryError(new DQError("Fatal exception"));
                }
            }
        };
        this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
    }

    @Override // com.dquid.sdk.core.Discoverer
    public void startDiscovering() {
        try {
            this.applicationContext = SharedObjects.MAIN_INSTANCE.getAppCtx();
            BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
            if (bluetoothAdapter == null) {
                this.listener.onDiscoveryError(new DQError(2, "Bluetooth"));
                return;
            }
            if (!bluetoothAdapter.isEnabled()) {
                this.listener.onDiscoveryError(new DQError(3, "Bluetooth not active"));
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            this.applicationContext.registerReceiver(this.mReceiver, intentFilter);
            if (this.mBluetoothAdapter.startDiscovery()) {
                return;
            }
            this.listener.onDiscoveryError(new DQError(Integer.MAX_VALUE, "Bluetooth discoverer can't start"));
        } catch (DQNullContextException unused) {
            this.listener.onDiscoveryError(new DQError(Integer.MAX_VALUE, "Bluetooth discoverer can't obtaing application context"));
        }
    }

    @Override // com.dquid.sdk.core.Discoverer
    public void stopDiscovering() {
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter != null && bluetoothAdapter.isDiscovering()) {
            this.mBluetoothAdapter.cancelDiscovery();
        }
    }

    @Override // com.dquid.sdk.core.Discoverer
    public DQConnectivityType getDQConnectivityType() {
        return this.connectivityType;
    }

    @Override // com.dquid.sdk.core.Discoverer
    public Integer getIdentifier() {
        return 2;
    }
}
