package com.here.sdk.maploader.remote.connection;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class ConfigureConnectionCallbackImpl extends NativeBase implements ConfigureConnectionCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.remote.connection.ConfigureConnectionCallback
    public native void onConfigureConnectionCompleted(ExternalMapDataSourceErrorCode externalMapDataSourceErrorCode);

    protected ConfigureConnectionCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.remote.connection.ConfigureConnectionCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ConfigureConnectionCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
