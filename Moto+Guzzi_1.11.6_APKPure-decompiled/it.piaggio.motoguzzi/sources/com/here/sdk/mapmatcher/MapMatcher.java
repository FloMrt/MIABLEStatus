package com.here.sdk.mapmatcher;

import com.here.NativeBase;
import com.here.sdk.core.Location;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.navigation.MapMatchedLocation;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMatcher extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine, boolean z) throws InstantiationErrorException;

    public native MapMatchedLocation match(Location location);

    public MapMatcher() throws InstantiationErrorException {
        this(make(), (Object) null);
        cacheThisInstance();
    }

    public MapMatcher(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), (Object) null);
        cacheThisInstance();
    }

    public MapMatcher(SDKNativeEngine sDKNativeEngine, boolean z) throws InstantiationErrorException {
        this(make(sDKNativeEngine, z), (Object) null);
        cacheThisInstance();
    }

    protected MapMatcher(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapmatcher.MapMatcher.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapMatcher.disposeNativeHandle(j2);
            }
        });
    }
}
