package com.here.sdk.navigation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class RouteDeviationListenerImpl extends NativeBase implements RouteDeviationListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.RouteDeviationListener
    public native void onRouteDeviation(RouteDeviation routeDeviation);

    protected RouteDeviationListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.RouteDeviationListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                RouteDeviationListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
