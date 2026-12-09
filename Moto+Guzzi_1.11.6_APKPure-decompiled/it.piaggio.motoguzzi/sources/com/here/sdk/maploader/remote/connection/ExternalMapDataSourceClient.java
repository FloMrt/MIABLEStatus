package com.here.sdk.maploader.remote.connection;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;

/* JADX INFO: loaded from: classes4.dex */
public final class ExternalMapDataSourceClient extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    public native TaskHandle configureRemoteConnectionAsync(String str, SDKNativeEngine sDKNativeEngine, SslClientCredentialsOptions sslClientCredentialsOptions, ConfigureConnectionCallback configureConnectionCallback);

    public ExternalMapDataSourceClient() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    protected ExternalMapDataSourceClient(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.remote.connection.ExternalMapDataSourceClient.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ExternalMapDataSourceClient.disposeNativeHandle(j2);
            }
        });
    }
}
