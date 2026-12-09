package com.here.sdk.maploader;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class MapUpdaterConstructionCallbackImpl extends NativeBase implements MapUpdaterConstructionCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.MapUpdaterConstructionCallback
    public native void onMapUpdaterConstructe(MapUpdater mapUpdater);

    protected MapUpdaterConstructionCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.MapUpdaterConstructionCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapUpdaterConstructionCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
