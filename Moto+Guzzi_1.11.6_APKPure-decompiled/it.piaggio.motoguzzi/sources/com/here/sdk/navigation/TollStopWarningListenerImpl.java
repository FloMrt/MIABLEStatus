package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class TollStopWarningListenerImpl extends NativeBase implements TollStopWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.TollStopWarningListener
    public native void onTollStopWarning(TollStop tollStop);

    protected TollStopWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.TollStopWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TollStopWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
