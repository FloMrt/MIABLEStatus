package com.here.sdk.core.engine;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes4.dex */
class AndroidCAresInitialiserBridge implements CAresInitialiserBridge {
    private static final String TAG = "AndroidOptionalModulesInitializer";

    private static native void initCAresWithConnectivityManager(ConnectivityManager connectivityManager);

    AndroidCAresInitialiserBridge() {
    }

    @Override // com.here.sdk.core.engine.CAresInitialiserBridge
    public void extractConnectivityManager(Context context) {
        initCAresWithConnectivityManager((ConnectivityManager) context.getSystemService("connectivity"));
    }
}
