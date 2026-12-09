package com.here.sdk.core;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class PolylineSimplificationCallbackImpl extends NativeBase implements PolylineSimplificationCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.PolylineSimplificationCallback
    public native void onPolylineSimplified(PolylineSimplificationError polylineSimplificationError, List<GeoCoordinates> list);

    protected PolylineSimplificationCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.PolylineSimplificationCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PolylineSimplificationCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
