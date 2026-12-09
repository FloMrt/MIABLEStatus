package com.here.sdk.location;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class AppConfigListenerImpl extends NativeBase implements AppConfigListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.location.AppConfigListener
    public native void onRequestPropertyReady(boolean z, AppConfigProperty appConfigProperty, String str);

    protected AppConfigListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.AppConfigListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                AppConfigListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
