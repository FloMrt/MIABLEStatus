package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class ManeuverViewLaneAssistanceListenerImpl extends NativeBase implements ManeuverViewLaneAssistanceListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.ManeuverViewLaneAssistanceListener
    public native void onLaneAssistanceUpdated(ManeuverViewLaneAssistance maneuverViewLaneAssistance);

    protected ManeuverViewLaneAssistanceListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.ManeuverViewLaneAssistanceListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ManeuverViewLaneAssistanceListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
