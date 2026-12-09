package com.here.sdk.electronichorizon;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.navigation.MapMatchedLocation;
import com.here.sdk.routing.Route;
import com.here.sdk.transport.TransportMode;

/* JADX INFO: loaded from: classes4.dex */
public final class ElectronicHorizon extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(SDKNativeEngine sDKNativeEngine, ElectronicHorizonOptions electronicHorizonOptions, TransportMode transportMode, Route route) throws InstantiationErrorException;

    public native void addElectronicHorizonListener(ElectronicHorizonListener electronicHorizonListener);

    public native void addElectronicHorizonPositionListener(ElectronicHorizonPositionListener electronicHorizonPositionListener);

    public native void removeElectronicHorizonListener(ElectronicHorizonListener electronicHorizonListener);

    public native void removeElectronicHorizonPositionListener(ElectronicHorizonPositionListener electronicHorizonPositionListener);

    public native void update(MapMatchedLocation mapMatchedLocation);

    public ElectronicHorizon(SDKNativeEngine sDKNativeEngine, ElectronicHorizonOptions electronicHorizonOptions, TransportMode transportMode, Route route) throws InstantiationErrorException {
        this(make(sDKNativeEngine, electronicHorizonOptions, transportMode, route), null);
        cacheThisInstance();
    }

    protected ElectronicHorizon(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.electronichorizon.ElectronicHorizon.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ElectronicHorizon.disposeNativeHandle(j2);
            }
        });
    }
}
