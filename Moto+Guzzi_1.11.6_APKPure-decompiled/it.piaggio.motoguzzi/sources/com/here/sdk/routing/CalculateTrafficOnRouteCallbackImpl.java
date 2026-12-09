package com.here.sdk.routing;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class CalculateTrafficOnRouteCallbackImpl extends NativeBase implements CalculateTrafficOnRouteCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.routing.CalculateTrafficOnRouteCallback
    public native void onTrafficOnRouteCalculated(RoutingError routingError, TrafficOnRoute trafficOnRoute);

    protected CalculateTrafficOnRouteCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.CalculateTrafficOnRouteCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CalculateTrafficOnRouteCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
