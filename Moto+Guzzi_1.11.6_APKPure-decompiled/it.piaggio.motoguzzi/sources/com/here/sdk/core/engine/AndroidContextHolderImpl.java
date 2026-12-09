package com.here.sdk.core.engine;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class AndroidContextHolderImpl extends NativeBase implements AndroidContextHolder {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    protected AndroidContextHolderImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.AndroidContextHolderImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                AndroidContextHolderImpl.disposeNativeHandle(j2);
            }
        });
    }
}
