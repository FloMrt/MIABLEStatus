package com.here.sdk.gestures;

import com.here.NativeBase;
import com.here.sdk.core.Point2D;

/* JADX INFO: loaded from: classes4.dex */
class TapListenerImpl extends NativeBase implements TapListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.gestures.TapListener
    public native void onTap(Point2D point2D);

    protected TapListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.gestures.TapListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TapListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
