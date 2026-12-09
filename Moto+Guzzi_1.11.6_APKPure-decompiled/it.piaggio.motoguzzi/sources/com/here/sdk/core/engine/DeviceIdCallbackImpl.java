package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class DeviceIdCallbackImpl extends NativeBase implements DeviceIdCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.DeviceIdCallback
    public native void onDeviceIdCallbackCompleted(String str);

    protected DeviceIdCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.DeviceIdCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DeviceIdCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
