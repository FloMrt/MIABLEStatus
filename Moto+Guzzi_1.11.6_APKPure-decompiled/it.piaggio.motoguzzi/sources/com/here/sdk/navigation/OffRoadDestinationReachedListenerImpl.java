package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class OffRoadDestinationReachedListenerImpl extends NativeBase implements OffRoadDestinationReachedListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.OffRoadDestinationReachedListener
    public native void onOffRoadDestinationReached();

    protected OffRoadDestinationReachedListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.OffRoadDestinationReachedListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                OffRoadDestinationReachedListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
