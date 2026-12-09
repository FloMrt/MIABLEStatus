package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.mapview.MapContext;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class LineDataSourceBuilder extends NativeBase {
    private native void cacheThisInstance();

    private static native long create(MapContext mapContext);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native LineDataSource build();

    public native LineDataSourceBuilder withName(String str);

    public native LineDataSourceBuilder withPolyline(LineData lineData);

    public native LineDataSourceBuilder withPolylines(List<LineData> list);

    public LineDataSourceBuilder(MapContext mapContext) {
        this(create(mapContext), null);
        cacheThisInstance();
    }

    protected LineDataSourceBuilder(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.LineDataSourceBuilder.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                LineDataSourceBuilder.disposeNativeHandle(j2);
            }
        });
    }
}
