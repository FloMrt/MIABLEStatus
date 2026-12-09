package com.here.sdk.trafficbroadcast;

import com.here.NativeBase;
import com.here.sdk.core.Location;
import com.here.sdk.core.LocationListener;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.traffic.TrafficDataProvider;

/* JADX INFO: loaded from: classes4.dex */
public final class TrafficBroadcast extends NativeBase implements LocationListener {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(SDKNativeEngine sDKNativeEngine, TrafficBroadcastParameters trafficBroadcastParameters) throws InstantiationErrorException;

    private static native long make(TrafficBroadcastParameters trafficBroadcastParameters) throws InstantiationErrorException;

    public native void activate();

    public native void deactivate();

    public native TrafficDataProvider getTrafficDataProvider();

    @Override // com.here.sdk.core.LocationListener
    public native void onLocationUpdated(Location location);

    public native void onTMCDataUpdated(TMCData tMCData);

    public native void onTMCServiceProviderInfoUpdated(TMCServiceProviderInfo tMCServiceProviderInfo);

    public TrafficBroadcast(TrafficBroadcastParameters trafficBroadcastParameters) throws InstantiationErrorException {
        this(make(trafficBroadcastParameters), (Object) null);
        cacheThisInstance();
    }

    public TrafficBroadcast(SDKNativeEngine sDKNativeEngine, TrafficBroadcastParameters trafficBroadcastParameters) throws InstantiationErrorException {
        this(make(sDKNativeEngine, trafficBroadcastParameters), (Object) null);
        cacheThisInstance();
    }

    protected TrafficBroadcast(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.trafficbroadcast.TrafficBroadcast.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TrafficBroadcast.disposeNativeHandle(j2);
            }
        });
    }
}
