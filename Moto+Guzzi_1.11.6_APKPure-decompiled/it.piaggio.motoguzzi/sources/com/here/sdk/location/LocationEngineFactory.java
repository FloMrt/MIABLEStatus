package com.here.sdk.location;

import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;

/* JADX INFO: loaded from: classes4.dex */
final class LocationEngineFactory extends NativeBase {

    @FunctionalInterface
    public interface Factory {
        LocationEngineBase apply(SDKNativeEngine sDKNativeEngine);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native void setup(Factory factory);

    static class FactoryImpl extends NativeBase implements Factory {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.location.LocationEngineFactory.Factory
        public native LocationEngineBase apply(SDKNativeEngine sDKNativeEngine);

        protected FactoryImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.LocationEngineFactory.FactoryImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    FactoryImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    protected LocationEngineFactory(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.LocationEngineFactory.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LocationEngineFactory.disposeNativeHandle(j2);
            }
        });
    }
}
