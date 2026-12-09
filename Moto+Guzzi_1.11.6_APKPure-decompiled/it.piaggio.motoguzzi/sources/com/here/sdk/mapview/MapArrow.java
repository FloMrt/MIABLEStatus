package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.Color;
import com.here.sdk.core.GeoPolyline;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class MapArrow extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(GeoPolyline geoPolyline, double d, Color color);

    private static native long make(GeoPolyline geoPolyline, double d, Color color, double d2, Color color2);

    public native Map<MapMeasure, Double> getMeasureDependentTailWidth();

    public native List<MapMeasureRange> getVisibilityRanges();

    public native void setMeasureDependentTailWidth(Map<MapMeasure, Double> map);

    public native void setVisibilityRanges(List<MapMeasureRange> list);

    public MapArrow(GeoPolyline geoPolyline, double d, Color color) {
        this(make(geoPolyline, d, color), null);
        cacheThisInstance();
    }

    MapArrow(GeoPolyline geoPolyline, double d, Color color, double d2, Color color2) {
        this(make(geoPolyline, d, color, d2, color2), null);
        cacheThisInstance();
    }

    protected MapArrow(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapArrow.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapArrow.disposeNativeHandle(j2);
            }
        });
    }
}
