package com.here.sdk.routing;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;

/* JADX INFO: loaded from: classes4.dex */
public final class IsolineRoutingEngine extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine, RoutingConnectionSettings routingConnectionSettings) throws InstantiationErrorException;

    private static native long make(RoutingConnectionSettings routingConnectionSettings) throws InstantiationErrorException;

    public native TaskHandle calculateIsoline(Waypoint waypoint, IsolineOptions isolineOptions, CalculateIsolineCallback calculateIsolineCallback);

    public native RoutingError setCustomOption(String str, String str2);

    public IsolineRoutingEngine() throws InstantiationErrorException {
        this(make(), (Object) null);
        cacheThisInstance();
    }

    public IsolineRoutingEngine(RoutingConnectionSettings routingConnectionSettings) throws InstantiationErrorException {
        this(make(routingConnectionSettings), (Object) null);
        cacheThisInstance();
    }

    public IsolineRoutingEngine(SDKNativeEngine sDKNativeEngine, RoutingConnectionSettings routingConnectionSettings) throws InstantiationErrorException {
        this(make(sDKNativeEngine, routingConnectionSettings), (Object) null);
        cacheThisInstance();
    }

    public IsolineRoutingEngine(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), (Object) null);
        cacheThisInstance();
    }

    protected IsolineRoutingEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.routing.IsolineRoutingEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                IsolineRoutingEngine.disposeNativeHandle(j2);
            }
        });
    }
}
