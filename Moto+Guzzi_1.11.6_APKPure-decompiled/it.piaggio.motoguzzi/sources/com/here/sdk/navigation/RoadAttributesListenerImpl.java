package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class RoadAttributesListenerImpl extends NativeBase implements RoadAttributesListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.RoadAttributesListener
    public native void onRoadAttributesUpdated(RoadAttributes roadAttributes);

    protected RoadAttributesListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.RoadAttributesListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RoadAttributesListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
