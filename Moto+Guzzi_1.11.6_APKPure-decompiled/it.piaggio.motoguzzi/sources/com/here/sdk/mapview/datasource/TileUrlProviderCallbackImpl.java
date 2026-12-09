package com.here.sdk.mapview.datasource;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class TileUrlProviderCallbackImpl extends NativeBase implements TileUrlProviderCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.mapview.datasource.TileUrlProviderCallback
    public native String onTileUrlRequest(int i, int i2, int i3);

    protected TileUrlProviderCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.TileUrlProviderCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TileUrlProviderCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
