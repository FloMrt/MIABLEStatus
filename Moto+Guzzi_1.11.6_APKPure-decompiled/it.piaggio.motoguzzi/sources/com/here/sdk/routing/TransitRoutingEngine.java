package com.here.sdk.routing;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;

/* JADX INFO: loaded from: classes4.dex */
public final class TransitRoutingEngine extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    public native TaskHandle calculateRoute(TransitWaypoint transitWaypoint, TransitWaypoint transitWaypoint2, TransitRouteOptions transitRouteOptions, CalculateRouteCallback calculateRouteCallback);

    public native void dispose();

    native String getLocalJsonResponse();

    native boolean isTestEnv();

    native void setLocalJsonResponse(String str);

    native void setTestEnv(boolean z);

    public TransitRoutingEngine() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    public TransitRoutingEngine(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected TransitRoutingEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.TransitRoutingEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TransitRoutingEngine.disposeNativeHandle(j2);
            }
        });
    }
}
