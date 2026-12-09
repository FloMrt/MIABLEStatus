package com.here.sdk.traffic;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class TrafficFlowBaseImpl extends NativeBase implements TrafficFlowBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.traffic.TrafficFlowBase
    public native double getFreeFlowSpeedInMetersPerSecond();

    @Override // com.here.sdk.traffic.TrafficFlowBase
    public native double getJamFactor();

    protected TrafficFlowBaseImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.traffic.TrafficFlowBaseImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficFlowBaseImpl.disposeNativeHandle(j2);
            }
        });
    }
}
