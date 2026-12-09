package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.routing.RoadTexts;

/* JADX INFO: loaded from: classes4.dex */
class RoadTextsListenerImpl extends NativeBase implements RoadTextsListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.RoadTextsListener
    public native void onRoadTextsUpdated(RoadTexts roadTexts);

    protected RoadTextsListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.RoadTextsListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RoadTextsListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
