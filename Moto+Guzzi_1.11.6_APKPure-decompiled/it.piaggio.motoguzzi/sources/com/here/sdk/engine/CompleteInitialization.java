package com.here.sdk.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class CompleteInitialization extends NativeBase {
    public static native void completed();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    protected CompleteInitialization(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.engine.CompleteInitialization.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CompleteInitialization.disposeNativeHandle(j2);
            }
        });
    }
}
