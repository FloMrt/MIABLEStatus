package com.here.sdk.gestures;

import com.here.NativeBase;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class InternalGestureDetector extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    native Gestures getGestures();

    native void processTouchEvent(Map<Long, TouchPoint> map, long j, TouchPhase touchPhase);

    native void setPixelScale(float f);

    protected InternalGestureDetector(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.gestures.InternalGestureDetector.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                InternalGestureDetector.disposeNativeHandle(j2);
            }
        });
    }
}
