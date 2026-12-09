package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.Color;
import com.here.sdk.core.GeoPolygon;
import com.here.sdk.core.Metadata;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MapPolygon extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(GeoPolygon geoPolygon, Color color);

    private static native long make(GeoPolygon geoPolygon, Color color, Color color2, double d);

    public native int getDrawOrder();

    public native Color getFillColor();

    public native GeoPolygon getGeometry();

    public native Metadata getMetadata();

    public native Color getOutlineColor();

    public native double getOutlineWidth();

    public native List<MapMeasureRange> getVisibilityRanges();

    public native void setDrawOrder(int i);

    public native void setFillColor(Color color);

    public native void setGeometry(GeoPolygon geoPolygon);

    public native void setMetadata(Metadata metadata);

    public native void setOutlineColor(Color color);

    public native void setOutlineWidth(double d);

    public native void setVisibilityRanges(List<MapMeasureRange> list);

    public MapPolygon(GeoPolygon geoPolygon, Color color) {
        this(make(geoPolygon, color), (Object) null);
        cacheThisInstance();
    }

    public MapPolygon(GeoPolygon geoPolygon, Color color, Color color2, double d) {
        this(make(geoPolygon, color, color2, d), (Object) null);
        cacheThisInstance();
    }

    protected MapPolygon(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapPolygon.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapPolygon.disposeNativeHandle(j2);
            }
        });
    }
}
