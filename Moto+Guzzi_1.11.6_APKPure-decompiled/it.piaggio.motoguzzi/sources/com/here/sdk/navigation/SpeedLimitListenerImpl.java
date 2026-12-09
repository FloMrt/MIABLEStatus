package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class SpeedLimitListenerImpl extends NativeBase implements SpeedLimitListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.SpeedLimitListener
    public native void onSpeedLimitUpdated(SpeedLimit speedLimit);

    protected SpeedLimitListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.SpeedLimitListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SpeedLimitListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
