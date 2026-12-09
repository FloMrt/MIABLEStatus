package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class LowSpeedZoneWarningListenerImpl extends NativeBase implements LowSpeedZoneWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.LowSpeedZoneWarningListener
    public native void onLowSpeedZoneWarningUpdated(LowSpeedZoneWarning lowSpeedZoneWarning);

    protected LowSpeedZoneWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.LowSpeedZoneWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LowSpeedZoneWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
