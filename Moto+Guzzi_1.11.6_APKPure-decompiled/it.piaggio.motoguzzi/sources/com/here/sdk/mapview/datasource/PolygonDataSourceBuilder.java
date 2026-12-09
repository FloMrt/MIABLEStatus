package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.mapview.MapContext;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class PolygonDataSourceBuilder extends NativeBase {
    private native void cacheThisInstance();

    private static native long create(MapContext mapContext);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native PolygonDataSource build();

    public native PolygonDataSourceBuilder withName(String str);

    public native PolygonDataSourceBuilder withPolygon(PolygonData polygonData);

    public native PolygonDataSourceBuilder withPolygons(List<PolygonData> list);

    public PolygonDataSourceBuilder(MapContext mapContext) {
        this(create(mapContext), null);
        cacheThisInstance();
    }

    protected PolygonDataSourceBuilder(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PolygonDataSourceBuilder.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PolygonDataSourceBuilder.disposeNativeHandle(j2);
            }
        });
    }
}
