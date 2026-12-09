package com.here.sdk.gestures;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class Gestures extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void disableDefaultAction(GestureType gestureType);

    public native void enableDefaultAction(GestureType gestureType);

    public native DoubleTapListener getDoubleTapListener();

    public native FlingHandler getFlingHandler();

    public native LongPressListener getLongPressListener();

    public native PanListener getPanListener();

    public native PinchRotateListener getPinchRotateListener();

    public native ScaleHandler getScaleHandler();

    public native ScrollHandler getScrollHandler();

    public native TapListener getTapListener();

    public native TwoFingerPanListener getTwoFingerPanListener();

    public native TwoFingerTapListener getTwoFingerTapListener();

    public native void setDoubleTapListener(DoubleTapListener doubleTapListener);

    public native void setLongPressListener(LongPressListener longPressListener);

    public native void setPanListener(PanListener panListener);

    public native void setPinchRotateListener(PinchRotateListener pinchRotateListener);

    public native void setTapListener(TapListener tapListener);

    public native void setTwoFingerPanListener(TwoFingerPanListener twoFingerPanListener);

    public native void setTwoFingerTapListener(TwoFingerTapListener twoFingerTapListener);

    protected Gestures(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.gestures.Gestures.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Gestures.disposeNativeHandle(j2);
            }
        });
    }
}
