package com.dquid.cobolibrary;

import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattServerCallback;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.ParcelUuid;
import android.util.Log;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class CoboBleService extends Service {
    public static final String ACTION_DATA_AVAILABLE = "com.dquid.cobolibrary.ACTION_DATA_AVAILABLE";
    public static final String ACTION_GATT_CONNECTED = "com.dquid.cobolibrary.ACTION_GATT_CONNECTED";
    public static final String ACTION_GATT_DISCONNECTED = "com.dquid.cobolibrary.ACTION_GATT_DISCONNECTED";
    public static final String ACTION_GATT_SERVICES_DISCOVERED = "com.dquid.cobolibrary.ACTION_GATT_SERVICES_DISCOVERED";
    public static final UUID CHARACTERISTIC_UPDATE_NOTIFICATION_DESCRIPTOR_UUID = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    public static final UUID COBO_ADVERTISER_UUID = UUID.fromString("24839AC4-8D7E-515C-AA42-267340CF2339");
    public static final String EXTRA_DATA = "com.dquid.cobolibrary.EXTRA_DATA";
    public static final String EXTRA_DEVICE = "com.dquid.cobolibrary.EXTRA_DEVICE";
    private static final int STATE_CONNECTED = 2;
    private static final int STATE_CONNECTING = 1;
    private static final int STATE_DISCONNECTED = 0;
    private static final String TAG = "CoboBleService";
    private BluetoothLeAdvertiser mAdvertiser;
    private BluetoothAdapter mBluetoothAdapter;
    private BluetoothManager mBluetoothManager;
    private BluetoothDevice mConnectedDevice;
    private BluetoothDevice mExpectedDevice;
    private BluetoothGattServer mGattServer;
    private Integer mConnectionState = 0;
    private final AdvertiseCallback mAdvertiseCallback = new AdvertiseCallback() { // from class: com.dquid.cobolibrary.CoboBleService.1
        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartSuccess(AdvertiseSettings advertiseSettings) {
            Log.d(CoboBleService.TAG, "Advertising started");
        }

        @Override // android.bluetooth.le.AdvertiseCallback
        public void onStartFailure(int i) {
            Log.e(CoboBleService.TAG, "Advertising failed with code " + i);
        }
    };
    private final BluetoothGattServerCallback mGattServerCallback = new BluetoothGattServerCallback() { // from class: com.dquid.cobolibrary.CoboBleService.2
        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onDescriptorReadRequest(BluetoothDevice bluetoothDevice, int i, int i2, BluetoothGattDescriptor bluetoothGattDescriptor) {
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onExecuteWrite(BluetoothDevice bluetoothDevice, int i, boolean z) {
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onMtuChanged(BluetoothDevice bluetoothDevice, int i) {
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onNotificationSent(BluetoothDevice bluetoothDevice, int i) {
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onConnectionStateChange(BluetoothDevice bluetoothDevice, int i, int i2) {
            if (bluetoothDevice == null || CoboBleService.this.mExpectedDevice == null || !bluetoothDevice.getName().equals(CoboBleService.this.mExpectedDevice.getName())) {
                return;
            }
            if (i != 0) {
                Log.e(CoboBleService.TAG, "Error while connecting: " + i);
            } else {
                if (i2 == 2) {
                    CoboBleService.this.mConnectionState = 2;
                    CoboBleService.this.mConnectedDevice = bluetoothDevice;
                    CoboBleService.this.broadcastUpdate(CoboBleService.ACTION_GATT_CONNECTED);
                    Log.i(CoboBleService.TAG, "Device connected to GATT server");
                    return;
                }
                if (i2 == 0) {
                    CoboBleService.this.mConnectionState = 0;
                    CoboBleService.this.mConnectedDevice = null;
                    Log.i(CoboBleService.TAG, "Disconnected from GATT server.");
                    CoboBleService.this.broadcastUpdate(CoboBleService.ACTION_GATT_DISCONNECTED);
                }
            }
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onServiceAdded(int i, BluetoothGattService bluetoothGattService) {
            Log.d(CoboBleService.TAG, "onServiceAdded");
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onCharacteristicReadRequest(BluetoothDevice bluetoothDevice, int i, int i2, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            CoboBleService.this.mGattServer.sendResponse(bluetoothDevice, i, 0, 0, bluetoothGattCharacteristic.getValue());
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onCharacteristicWriteRequest(BluetoothDevice bluetoothDevice, int i, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z, boolean z2, int i2, byte[] bArr) {
            if (z2) {
                CoboBleService.this.mGattServer.sendResponse(bluetoothDevice, i, 0, 0, null);
            }
            CoboBleService.this.broadcastUpdate("com.dquid.cobolibrary.ACTION_DATA_AVAILABLE", bArr);
        }

        @Override // android.bluetooth.BluetoothGattServerCallback
        public void onDescriptorWriteRequest(BluetoothDevice bluetoothDevice, int i, BluetoothGattDescriptor bluetoothGattDescriptor, boolean z, boolean z2, int i2, byte[] bArr) {
            if (z2) {
                CoboBleService.this.mGattServer.sendResponse(bluetoothDevice, i, 0, 0, null);
            }
        }
    };
    private final IBinder mBinder = new LocalBinder();

    public class LocalBinder extends Binder {
        public LocalBinder() {
        }

        CoboBleService getService() {
            return CoboBleService.this;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void broadcastUpdate(String str) {
        sendBroadcast(new Intent(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void broadcastUpdate(String str, byte[] bArr) {
        Intent intent = new Intent(str);
        intent.putExtra("com.dquid.cobolibrary.EXTRA_DATA", bArr);
        sendBroadcast(intent);
    }

    private boolean initializeBluetooth() {
        if (!getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            Log.e(TAG, "Bluetooth LE not supported.");
            return false;
        }
        if (this.mBluetoothManager == null) {
            BluetoothManager bluetoothManager = (BluetoothManager) getSystemService("bluetooth");
            this.mBluetoothManager = bluetoothManager;
            if (bluetoothManager == null) {
                Log.e(TAG, "Unable to initialize BluetoothManager.");
                return false;
            }
        }
        BluetoothAdapter adapter = this.mBluetoothManager.getAdapter();
        this.mBluetoothAdapter = adapter;
        if (adapter == null) {
            Log.e(TAG, "Unable to obtain a BluetoothAdapter.");
            return false;
        }
        if (!adapter.isEnabled()) {
            Log.e(TAG, "Bluetooth not enabled.");
            return false;
        }
        BluetoothGattServer bluetoothGattServerOpenGattServer = this.mBluetoothManager.openGattServer(this, this.mGattServerCallback);
        this.mGattServer = bluetoothGattServerOpenGattServer;
        if (bluetoothGattServerOpenGattServer == null) {
            Log.e(TAG, "Unable to obtain a BluetoothGattServer.");
            return false;
        }
        if (!this.mBluetoothAdapter.isMultipleAdvertisementSupported()) {
            Log.e(TAG, "No Le Adv");
            return false;
        }
        BluetoothLeAdvertiser bluetoothLeAdvertiser = this.mBluetoothAdapter.getBluetoothLeAdvertiser();
        this.mAdvertiser = bluetoothLeAdvertiser;
        if (bluetoothLeAdvertiser != null) {
            return true;
        }
        Log.e(TAG, "Unable to obtain a BluetoothLeAdvertiser.");
        return false;
    }

    public boolean startAdvertising(BluetoothGattService bluetoothGattService, BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (this.mBluetoothAdapter == null && !initializeBluetooth()) {
            return false;
        }
        this.mExpectedDevice = bluetoothDevice;
        this.mGattServer.addService(bluetoothGattService);
        this.mAdvertiser.startAdvertising(getAdvertiseSettings(), getAdvertiseData(bArr), this.mAdvertiseCallback);
        return true;
    }

    public void stopAdvertising() {
        this.mAdvertiser.stopAdvertising(this.mAdvertiseCallback);
    }

    private AdvertiseSettings getAdvertiseSettings() {
        return new AdvertiseSettings.Builder().setAdvertiseMode(2).setTxPowerLevel(3).setConnectable(true).build();
    }

    private AdvertiseData getAdvertiseData(byte[] bArr) {
        return new AdvertiseData.Builder().addServiceData(new ParcelUuid(COBO_ADVERTISER_UUID), bArr).build();
    }

    public boolean sendNotification(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        if (this.mConnectedDevice == null || bArr == null || bluetoothGattCharacteristic == null) {
            return false;
        }
        bluetoothGattCharacteristic.setValue(bArr);
        return this.mGattServer.notifyCharacteristicChanged(this.mConnectedDevice, bluetoothGattCharacteristic, true);
    }
}
