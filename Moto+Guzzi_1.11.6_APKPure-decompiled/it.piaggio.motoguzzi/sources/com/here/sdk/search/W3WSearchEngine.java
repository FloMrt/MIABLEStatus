package com.here.sdk.search;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;

/* JADX INFO: loaded from: classes4.dex */
public final class W3WSearchEngine extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    public native TaskHandle search(GeoCoordinates geoCoordinates, String str, W3WSearchCallback w3WSearchCallback);

    public native TaskHandle search(String str, W3WSearchCallback w3WSearchCallback);

    public W3WSearchEngine() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    public W3WSearchEngine(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected W3WSearchEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.W3WSearchEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                W3WSearchEngine.disposeNativeHandle(j2);
            }
        });
    }
}
