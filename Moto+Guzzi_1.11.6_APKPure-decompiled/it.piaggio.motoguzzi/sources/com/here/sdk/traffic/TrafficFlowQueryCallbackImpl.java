package com.here.sdk.traffic;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class TrafficFlowQueryCallbackImpl extends NativeBase implements TrafficFlowQueryCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.traffic.TrafficFlowQueryCallback
    public native void onTrafficFlowFetched(TrafficQueryError trafficQueryError, List<TrafficFlow> list);

    protected TrafficFlowQueryCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.traffic.TrafficFlowQueryCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficFlowQueryCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
