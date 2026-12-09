package com.here.sdk.traffic;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficFlow extends NativeBase implements TrafficFlowBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native Double getConfidence();

    @Override // com.here.sdk.traffic.TrafficFlowBase
    public native double getFreeFlowSpeedInMetersPerSecond();

    @Override // com.here.sdk.traffic.TrafficFlowBase
    public native double getJamFactor();

    public native Short getJamTendency();

    public native JunctionsTraversability getJunctionsTraversability();

    public native TrafficLocation getLocation();

    public native Double getSpeedInMetersPerSecond();

    public native Double getSpeedUncappedInMetersPerSecond();

    public native Traversability getTraversability();

    protected TrafficFlow(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.traffic.TrafficFlow.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficFlow.disposeNativeHandle(j2);
            }
        });
    }
}
