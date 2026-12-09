package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class ConnectivityStatusListenerImpl extends NativeBase implements ConnectivityStatusListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.ConnectivityStatusListener
    public native void onConnectivityStatusChange(ConnectivityStatus connectivityStatus);

    protected ConnectivityStatusListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.ConnectivityStatusListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ConnectivityStatusListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
