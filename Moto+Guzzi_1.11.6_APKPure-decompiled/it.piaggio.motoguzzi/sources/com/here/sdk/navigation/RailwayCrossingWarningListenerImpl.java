package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class RailwayCrossingWarningListenerImpl extends NativeBase implements RailwayCrossingWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.RailwayCrossingWarningListener
    public native void onRailwayCrossingWarningUpdated(RailwayCrossingWarning railwayCrossingWarning);

    protected RailwayCrossingWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.RailwayCrossingWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RailwayCrossingWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
