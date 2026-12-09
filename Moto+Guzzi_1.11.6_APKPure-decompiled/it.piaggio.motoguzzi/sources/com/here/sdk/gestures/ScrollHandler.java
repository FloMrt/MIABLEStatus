package com.here.sdk.gestures;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class ScrollHandler extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void onScroll(float f, float f2);

    protected ScrollHandler(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.gestures.ScrollHandler.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ScrollHandler.disposeNativeHandle(j2);
            }
        });
    }
}
