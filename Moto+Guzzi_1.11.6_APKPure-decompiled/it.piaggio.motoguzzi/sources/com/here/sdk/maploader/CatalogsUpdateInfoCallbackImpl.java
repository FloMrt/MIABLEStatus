package com.here.sdk.maploader;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class CatalogsUpdateInfoCallbackImpl extends NativeBase implements CatalogsUpdateInfoCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.maploader.CatalogsUpdateInfoCallback
    public native void apply(MapLoaderError mapLoaderError, List<CatalogUpdateInfo> list);

    protected CatalogsUpdateInfoCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.maploader.CatalogsUpdateInfoCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CatalogsUpdateInfoCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
