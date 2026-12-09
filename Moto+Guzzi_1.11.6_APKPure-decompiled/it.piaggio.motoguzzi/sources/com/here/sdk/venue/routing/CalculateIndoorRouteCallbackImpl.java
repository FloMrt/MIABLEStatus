package com.here.sdk.venue.routing;

import com.here.NativeBase;
import com.here.sdk.routing.Route;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class CalculateIndoorRouteCallbackImpl extends NativeBase implements CalculateIndoorRouteCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.venue.routing.CalculateIndoorRouteCallback
    public native void onIndoorRouteCalculated(IndoorRoutingError indoorRoutingError, List<Route> list);

    protected CalculateIndoorRouteCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.routing.CalculateIndoorRouteCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CalculateIndoorRouteCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
