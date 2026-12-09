package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class BorderCrossingWarningListenerImpl extends NativeBase implements BorderCrossingWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.BorderCrossingWarningListener
    public native void onBorderCrossingWarningUpdated(BorderCrossingWarning borderCrossingWarning);

    protected BorderCrossingWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.BorderCrossingWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                BorderCrossingWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
