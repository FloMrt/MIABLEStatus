package com.here.sdk.traffic;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class TrafficIncidentLookupCallbackImpl extends NativeBase implements TrafficIncidentLookupCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.traffic.TrafficIncidentLookupCallback
    public native void onTrafficIncidentFetched(TrafficQueryError trafficQueryError, TrafficIncident trafficIncident);

    protected TrafficIncidentLookupCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.traffic.TrafficIncidentLookupCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficIncidentLookupCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
