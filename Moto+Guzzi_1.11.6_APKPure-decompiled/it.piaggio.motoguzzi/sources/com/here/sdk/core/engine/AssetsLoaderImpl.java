package com.here.sdk.core.engine;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class AssetsLoaderImpl extends NativeBase implements AssetsLoader {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.core.engine.AssetsLoader
    public native boolean checkAssetAvailability(String str);

    @Override // com.here.sdk.core.engine.AssetsLoader
    public native String getAssetsPath();

    @Override // com.here.sdk.core.engine.AssetsLoader
    public native List<String> getSubfolderNames(String str);

    @Override // com.here.sdk.core.engine.AssetsLoader
    public native String loadAsset(String str);

    @Override // com.here.sdk.core.engine.AssetsLoader
    public native byte[] loadAssetBlob(String str);

    protected AssetsLoaderImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.AssetsLoaderImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                AssetsLoaderImpl.disposeNativeHandle(j2);
            }
        });
    }
}
