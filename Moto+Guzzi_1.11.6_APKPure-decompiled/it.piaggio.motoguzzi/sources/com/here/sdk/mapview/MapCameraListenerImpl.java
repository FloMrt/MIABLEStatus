package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class MapCameraListenerImpl extends NativeBase implements MapCameraListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.mapview.MapCameraListener
    public native void onMapCameraUpdated(MapCamera.State state);

    protected MapCameraListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapCameraListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapCameraListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
