package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.mapview.MapContext;

/* JADX INFO: loaded from: classes4.dex */
public final class PointTileDataSource extends NativeBase {
    public static native PointTileDataSource create(MapContext mapContext, String str, PointTileSource pointTileSource);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void destroy();

    protected PointTileDataSource(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PointTileDataSource.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PointTileDataSource.disposeNativeHandle(j2);
            }
        });
    }
}
