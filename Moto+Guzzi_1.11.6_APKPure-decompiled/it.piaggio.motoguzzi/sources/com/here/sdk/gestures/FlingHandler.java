package com.here.sdk.gestures;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class FlingHandler extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void onFling(float f, float f2);

    protected FlingHandler(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.gestures.FlingHandler.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                FlingHandler.disposeNativeHandle(j2);
            }
        });
    }
}
