package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class SpeedWarningListenerImpl extends NativeBase implements SpeedWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.SpeedWarningListener
    public native void onSpeedWarningStatusChanged(SpeedWarningStatus speedWarningStatus);

    protected SpeedWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.SpeedWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SpeedWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
