package com.here.sdk.core.engine;

import android.content.Context;
import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class CAresInitialiserBridgeImpl extends NativeBase implements CAresInitialiserBridge {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.CAresInitialiserBridge
    public native void extractConnectivityManager(Context context);

    protected CAresInitialiserBridgeImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.CAresInitialiserBridgeImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CAresInitialiserBridgeImpl.disposeNativeHandle(j2);
            }
        });
    }
}
