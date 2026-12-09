package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class ProcessKillerImpl extends NativeBase implements ProcessKiller {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.ProcessKiller
    public native void killProcess(int i);

    protected ProcessKillerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.ProcessKillerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ProcessKillerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
