package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class RoadSignWarningListenerImpl extends NativeBase implements RoadSignWarningListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.RoadSignWarningListener
    public native void onRoadSignWarningUpdated(RoadSignWarning roadSignWarning);

    protected RoadSignWarningListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.RoadSignWarningListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RoadSignWarningListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
