package com.here.sdk.gestures;

import com.here.NativeBase;
import com.here.sdk.core.Point2D;

/* JADX INFO: loaded from: classes4.dex */
class LongPressListenerImpl extends NativeBase implements LongPressListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.gestures.LongPressListener
    public native void onLongPress(GestureState gestureState, Point2D point2D);

    protected LongPressListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.gestures.LongPressListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LongPressListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
