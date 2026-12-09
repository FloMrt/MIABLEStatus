package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class DeviceIdStorageImpl extends NativeBase implements DeviceIdStorage {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.DeviceIdStorage
    public native String retrieve();

    @Override // com.here.sdk.core.engine.DeviceIdStorage
    public native void store(String str);

    protected DeviceIdStorageImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.DeviceIdStorageImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DeviceIdStorageImpl.disposeNativeHandle(j2);
            }
        });
    }
}
