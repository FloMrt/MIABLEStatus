package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.mapview.MapContext;

/* JADX INFO: loaded from: classes4.dex */
public final class LineTileDataSource extends NativeBase {
    public static native LineTileDataSource create(MapContext mapContext, String str, LineTileSource lineTileSource);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void destroy();

    protected LineTileDataSource(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.LineTileDataSource.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LineTileDataSource.disposeNativeHandle(j2);
            }
        });
    }
}
