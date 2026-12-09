package com.here.sdk.core.engine;

/* JADX INFO: loaded from: classes4.dex */
interface ConnectivityStatusNotifier {
    void start();

    void subscribe(ConnectivityStatusListener connectivityStatusListener);
}
