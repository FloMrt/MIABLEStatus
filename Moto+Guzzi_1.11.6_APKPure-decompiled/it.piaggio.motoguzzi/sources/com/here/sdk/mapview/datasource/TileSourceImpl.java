package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class TileSourceImpl extends NativeBase implements TileSource {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.mapview.datasource.TileSource
    public native void addListener(TileSource.Listener listener);

    @Override // com.here.sdk.mapview.datasource.TileSource
    public native TileSource.DataVersion getDataVersion(TileKey tileKey);

    @Override // com.here.sdk.mapview.datasource.TileSource
    public native List<Integer> getStorageLevels();

    @Override // com.here.sdk.mapview.datasource.TileSource
    public native TilingScheme getTilingScheme();

    @Override // com.here.sdk.mapview.datasource.TileSource
    public native void removeListener(TileSource.Listener listener);

    protected TileSourceImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.TileSourceImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TileSourceImpl.disposeNativeHandle(j2);
            }
        });
    }
}
