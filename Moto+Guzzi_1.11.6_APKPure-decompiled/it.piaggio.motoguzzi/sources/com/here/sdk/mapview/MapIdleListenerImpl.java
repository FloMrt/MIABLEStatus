package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class MapIdleListenerImpl extends NativeBase implements MapIdleListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.mapview.MapIdleListener
    public native void onMapBusy();

    @Override // com.here.sdk.mapview.MapIdleListener
    public native void onMapIdle();

    protected MapIdleListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapIdleListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapIdleListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
