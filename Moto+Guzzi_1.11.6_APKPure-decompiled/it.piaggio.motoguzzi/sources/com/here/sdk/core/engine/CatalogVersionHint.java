package com.here.sdk.core.engine;

import com.here.NativeBase;
import com.here.sdk.core.SDKLibraryLoader;

/* JADX INFO: loaded from: classes4.dex */
public final class CatalogVersionHint extends NativeBase {
    static final SDKLibraryLoader LIBRARY_LOADER = new SDKLibraryLoader("SDK");

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native CatalogVersionHint latest(boolean z);

    public static native CatalogVersionHint specific(long j);

    protected CatalogVersionHint(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.CatalogVersionHint.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                CatalogVersionHint.disposeNativeHandle(j2);
            }
        });
    }
}
