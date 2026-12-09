package com.here.sdk.maploader;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class DeletedRegionsCallbackImpl extends NativeBase implements DeletedRegionsCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.DeletedRegionsCallback
    public native void onCompleted(MapLoaderError mapLoaderError, List<RegionId> list);

    protected DeletedRegionsCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.DeletedRegionsCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DeletedRegionsCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
