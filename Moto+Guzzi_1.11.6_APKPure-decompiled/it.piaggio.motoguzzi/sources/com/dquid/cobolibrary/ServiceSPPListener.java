package com.dquid.cobolibrary;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ServiceSPPListener implements BluetoothProfile.ServiceListener {
    private static final int[] states = {3, 0, 2, 1};
    ISppConnectedListener listener;

    public interface ISppConnectedListener {
        void onDeviceFounded(BluetoothDevice bluetoothDevice);

        void onNothingFounded();
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public void onServiceDisconnected(int i) {
    }

    public ServiceSPPListener(ISppConnectedListener iSppConnectedListener) {
        this.listener = iSppConnectedListener;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
        BluetoothDevice next;
        Iterator<BluetoothDevice> it2 = bluetoothProfile.getDevicesMatchingConnectionStates(states).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            Log.i("myTag", next.getName());
            if ("BT-ROUTER".equals(next.getName()) && next.getBondState() == 12 && bluetoothProfile.getConnectionState(next) == 2) {
                break;
            }
        }
        if (next == null) {
            this.listener.onNothingFounded();
        } else {
            this.listener.onDeviceFounded(next);
        }
    }
}
