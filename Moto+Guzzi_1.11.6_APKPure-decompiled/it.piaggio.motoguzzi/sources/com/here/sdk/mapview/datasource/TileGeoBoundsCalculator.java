package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.core.GeoBox;

/* JADX INFO: loaded from: classes4.dex */
public final class TileGeoBoundsCalculator extends NativeBase {
    private native void cacheThisInstance();

    private static native long create(TilingScheme tilingScheme);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native GeoBox boundsOf(TileKey tileKey);

    public TileGeoBoundsCalculator(TilingScheme tilingScheme) {
        this(create(tilingScheme), null);
        cacheThisInstance();
    }

    protected TileGeoBoundsCalculator(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.TileGeoBoundsCalculator.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                TileGeoBoundsCalculator.disposeNativeHandle(j2);
            }
        });
    }
}
