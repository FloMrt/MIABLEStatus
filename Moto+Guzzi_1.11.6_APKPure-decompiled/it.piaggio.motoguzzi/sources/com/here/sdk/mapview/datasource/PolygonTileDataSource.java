package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.mapview.MapContext;

/* JADX INFO: loaded from: classes4.dex */
public final class PolygonTileDataSource extends NativeBase {
    public static native PolygonTileDataSource create(MapContext mapContext, String str, PolygonTileSource polygonTileSource);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void destroy();

    protected PolygonTileDataSource(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PolygonTileDataSource.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PolygonTileDataSource.disposeNativeHandle(j2);
            }
        });
    }
}
