package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class JunctionViewLaneAssistanceListenerImpl extends NativeBase implements JunctionViewLaneAssistanceListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.JunctionViewLaneAssistanceListener
    public native void onLaneAssistanceUpdated(JunctionViewLaneAssistance junctionViewLaneAssistance);

    protected JunctionViewLaneAssistanceListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.JunctionViewLaneAssistanceListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                JunctionViewLaneAssistanceListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
