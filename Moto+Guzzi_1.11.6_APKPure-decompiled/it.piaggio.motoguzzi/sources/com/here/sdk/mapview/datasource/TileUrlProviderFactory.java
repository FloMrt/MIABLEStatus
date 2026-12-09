package com.here.sdk.mapview.datasource;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class TileUrlProviderFactory extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native TileUrlProviderCallback fromXyzUrlTemplate(String str);

    protected TileUrlProviderFactory(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.TileUrlProviderFactory.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TileUrlProviderFactory.disposeNativeHandle(j2);
            }
        });
    }
}
