package com.here.services.internal;

import com.here.services.Api;
import com.here.services.HereLocationApiClient;

/* JADX INFO: loaded from: classes4.dex */
public interface ServiceController {

    public interface ConnectionListener {
        void onServiceConnected(Api<? extends Api.Options> api);

        void onServiceConnectionFailed(Api<? extends Api.Options> api);

        void onServiceDisconnect(Api<? extends Api.Options> api);
    }

    public interface Provider<T> {
        T getController(HereLocationApiClient hereLocationApiClient);
    }

    void connect(ConnectionListener connectionListener);

    void disconnect();
}
