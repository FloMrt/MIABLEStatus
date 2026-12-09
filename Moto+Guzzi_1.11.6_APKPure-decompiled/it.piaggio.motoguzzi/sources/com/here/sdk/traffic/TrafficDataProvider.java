package com.here.sdk.traffic;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficDataProvider extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    protected TrafficDataProvider(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.traffic.TrafficDataProvider.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficDataProvider.disposeNativeHandle(j2);
            }
        });
    }
}
