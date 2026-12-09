package com.here.sdk.gestures;

import com.here.NativeBase;
import com.here.sdk.core.Angle;
import com.here.sdk.core.Point2D;

/* JADX INFO: loaded from: classes4.dex */
class PinchRotateListenerImpl extends NativeBase implements PinchRotateListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.gestures.PinchRotateListener
    public native void onPinchRotate(GestureState gestureState, Point2D point2D, Point2D point2D2, double d, Angle angle);

    protected PinchRotateListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.gestures.PinchRotateListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PinchRotateListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
