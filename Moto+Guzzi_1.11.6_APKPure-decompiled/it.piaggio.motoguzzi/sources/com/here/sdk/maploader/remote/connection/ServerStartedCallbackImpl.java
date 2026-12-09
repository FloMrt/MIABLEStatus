package com.here.sdk.maploader.remote.connection;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class ServerStartedCallbackImpl extends NativeBase implements ServerStartedCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.remote.connection.ServerStartedCallback
    public native void onServerStarted(ExternalMapDataSourceErrorCode externalMapDataSourceErrorCode);

    protected ServerStartedCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.remote.connection.ServerStartedCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ServerStartedCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
