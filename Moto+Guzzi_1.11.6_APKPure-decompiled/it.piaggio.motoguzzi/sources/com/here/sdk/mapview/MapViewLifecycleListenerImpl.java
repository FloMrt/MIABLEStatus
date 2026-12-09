package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class MapViewLifecycleListenerImpl extends NativeBase implements MapViewLifecycleListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.mapview.MapViewLifecycleListener
    public native void onAttach(MapViewBase mapViewBase);

    @Override // com.here.sdk.mapview.MapViewLifecycleListener
    public native void onDestroy();

    @Override // com.here.sdk.mapview.MapViewLifecycleListener
    public native void onDetach(MapViewBase mapViewBase);

    @Override // com.here.sdk.mapview.MapViewLifecycleListener
    public native void onPause();

    @Override // com.here.sdk.mapview.MapViewLifecycleListener
    public native void onResume();

    protected MapViewLifecycleListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapViewLifecycleListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapViewLifecycleListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
