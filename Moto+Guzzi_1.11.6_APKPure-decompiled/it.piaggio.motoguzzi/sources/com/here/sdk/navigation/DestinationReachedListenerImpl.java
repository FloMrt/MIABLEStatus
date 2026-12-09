package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class DestinationReachedListenerImpl extends NativeBase implements DestinationReachedListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.DestinationReachedListener
    public native void onDestinationReached();

    protected DestinationReachedListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.DestinationReachedListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DestinationReachedListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
