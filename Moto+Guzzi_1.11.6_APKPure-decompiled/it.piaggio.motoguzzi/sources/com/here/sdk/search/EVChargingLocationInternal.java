package com.here.sdk.search;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class EVChargingLocationInternal extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native String getId();

    protected EVChargingLocationInternal(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.EVChargingLocationInternal.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                EVChargingLocationInternal.disposeNativeHandle(j2);
            }
        });
    }
}
