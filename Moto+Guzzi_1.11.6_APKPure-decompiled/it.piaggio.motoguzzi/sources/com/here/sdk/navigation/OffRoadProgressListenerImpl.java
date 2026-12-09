package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class OffRoadProgressListenerImpl extends NativeBase implements OffRoadProgressListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.OffRoadProgressListener
    public native void onOffRoadProgressUpdated(OffRoadProgress offRoadProgress);

    protected OffRoadProgressListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.OffRoadProgressListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                OffRoadProgressListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
