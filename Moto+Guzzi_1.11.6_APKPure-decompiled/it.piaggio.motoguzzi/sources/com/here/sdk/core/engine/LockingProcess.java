package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class LockingProcess extends NativeBase {
    public static native void destroyLockingProcess(SDKOptions sDKOptions, long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native Integer getLockingProcessId(SDKOptions sDKOptions);

    protected LockingProcess(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.LockingProcess.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LockingProcess.disposeNativeHandle(j2);
            }
        });
    }
}
