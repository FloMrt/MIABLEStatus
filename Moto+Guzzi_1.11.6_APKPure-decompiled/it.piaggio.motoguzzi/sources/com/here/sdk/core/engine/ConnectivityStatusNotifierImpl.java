package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class ConnectivityStatusNotifierImpl extends NativeBase implements ConnectivityStatusNotifier {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.ConnectivityStatusNotifier
    public native void start();

    @Override // com.here.sdk.core.engine.ConnectivityStatusNotifier
    public native void subscribe(ConnectivityStatusListener connectivityStatusListener);

    protected ConnectivityStatusNotifierImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.ConnectivityStatusNotifierImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ConnectivityStatusNotifierImpl.disposeNativeHandle(j2);
            }
        });
    }
}
