package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import com.here.sdk.core.GeoPolygon;

/* JADX INFO: loaded from: classes4.dex */
public final class PolygonDataBuilder extends NativeBase {
    private static native long create();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native PolygonData build();

    public native PolygonDataBuilder withAttributes(DataAttributes dataAttributes);

    public native PolygonDataBuilder withGeometry(GeoPolygon geoPolygon);

    public PolygonDataBuilder() {
        this(create(), null);
    }

    protected PolygonDataBuilder(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.PolygonDataBuilder.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PolygonDataBuilder.disposeNativeHandle(j2);
            }
        });
    }
}
