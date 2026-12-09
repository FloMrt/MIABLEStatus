package com.here.sdk.mapview;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import com.here.sdk.core.engine.SDKLogger;

/* JADX INFO: loaded from: classes4.dex */
class NetworkChangesObserver {
    private static final String TAG = "NetworkChangesObserver";
    private static NetworkChangeBroadcastReceiver sBroadcastReceiver;
    private static NetworkChangeCallback sNetworkChangeCallback;

    interface Listener {
        void onConnected();

        void onDisconnected();
    }

    private NetworkChangesObserver() {
    }

    static void startObserving(Context context, Listener listener) {
        if (sBroadcastReceiver == null && sNetworkChangeCallback == null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                NetworkChangeCallback networkChangeCallback = new NetworkChangeCallback(listener, connectivityManager);
                sNetworkChangeCallback = networkChangeCallback;
                connectivityManager.registerDefaultNetworkCallback(networkChangeCallback);
            } else {
                sBroadcastReceiver = new NetworkChangeBroadcastReceiver(listener);
                context.registerReceiver(sBroadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
        }
    }

    static void stopObserving(Context context) {
        if (sBroadcastReceiver == null && sNetworkChangeCallback == null) {
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(sNetworkChangeCallback);
            } catch (IllegalArgumentException unused) {
                SDKLogger.warn(TAG, "Tried to unregister network receiver which has not been registered.");
            }
            sNetworkChangeCallback = null;
        } else {
            try {
                context.unregisterReceiver(sBroadcastReceiver);
            } catch (IllegalArgumentException unused2) {
                SDKLogger.warn(TAG, "Tried to unregister broadcast receiver which has not been registered.");
            }
            sBroadcastReceiver = null;
        }
    }
}
