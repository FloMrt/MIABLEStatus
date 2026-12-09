package com.here.sdk.traffic;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class TrafficIncidentsQueryCallbackImpl extends NativeBase implements TrafficIncidentsQueryCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.traffic.TrafficIncidentsQueryCallback
    public native void onTrafficIncidentsFetched(TrafficQueryError trafficQueryError, List<TrafficIncident> list);

    protected TrafficIncidentsQueryCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.traffic.TrafficIncidentsQueryCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficIncidentsQueryCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
