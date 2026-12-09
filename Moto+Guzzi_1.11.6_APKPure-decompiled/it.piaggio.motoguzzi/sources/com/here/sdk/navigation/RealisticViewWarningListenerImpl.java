package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class RealisticViewWarningListenerImpl extends NativeBase implements RealisticViewWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.RealisticViewWarningListener
    public native void onRealisticViewWarningUpdated(RealisticViewWarning realisticViewWarning);

    protected RealisticViewWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.RealisticViewWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RealisticViewWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
