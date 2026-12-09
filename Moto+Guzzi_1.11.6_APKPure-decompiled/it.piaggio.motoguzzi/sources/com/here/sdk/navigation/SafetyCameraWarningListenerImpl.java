package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class SafetyCameraWarningListenerImpl extends NativeBase implements SafetyCameraWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.SafetyCameraWarningListener
    public native void onSafetyCameraWarningUpdated(SafetyCameraWarning safetyCameraWarning);

    protected SafetyCameraWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.SafetyCameraWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SafetyCameraWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
