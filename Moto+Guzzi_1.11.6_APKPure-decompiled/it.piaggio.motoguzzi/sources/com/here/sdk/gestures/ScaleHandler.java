package com.here.sdk.gestures;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class ScaleHandler extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void onScale(float f, float f2, float f3);

    protected ScaleHandler(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.gestures.ScaleHandler.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ScaleHandler.disposeNativeHandle(j2);
            }
        });
    }
}
