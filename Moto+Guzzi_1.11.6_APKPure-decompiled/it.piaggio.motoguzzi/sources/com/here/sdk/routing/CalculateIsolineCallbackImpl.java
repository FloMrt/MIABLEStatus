package com.here.sdk.routing;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class CalculateIsolineCallbackImpl extends NativeBase implements CalculateIsolineCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.routing.CalculateIsolineCallback
    public native void onIsolineCalculated(RoutingError routingError, List<Isoline> list);

    protected CalculateIsolineCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.CalculateIsolineCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CalculateIsolineCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
