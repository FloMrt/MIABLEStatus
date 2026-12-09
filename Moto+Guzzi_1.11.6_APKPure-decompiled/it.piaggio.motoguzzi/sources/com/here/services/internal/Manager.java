package com.here.services.internal;

/* JADX INFO: loaded from: classes4.dex */
public interface Manager {

    public interface ConnectionListener {
        void onConnected();

        void onConnectionFailed();

        void onDisconnected();
    }

    void connect(ConnectionListener connectionListener);

    void disconnect();
}
