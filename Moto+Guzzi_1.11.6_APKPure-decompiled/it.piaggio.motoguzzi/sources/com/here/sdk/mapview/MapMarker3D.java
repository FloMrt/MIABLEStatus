package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Metadata;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class MapMarker3D extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(GeoCoordinates geoCoordinates, MapImage mapImage, double d, RenderSize.Unit unit);

    private static native long make(GeoCoordinates geoCoordinates, MapMarker3DModel mapMarker3DModel);

    private static native long make(GeoCoordinates geoCoordinates, MapMarker3DModel mapMarker3DModel, double d);

    private static native long make(GeoCoordinates geoCoordinates, MapMarker3DModel mapMarker3DModel, double d, RenderSize.Unit unit);

    public native double getBearing();

    public native GeoCoordinates getCoordinates();

    public native Metadata getMetadata();

    public native double getOpacity();

    public native double getPitch();

    public native double getRoll();

    public native double getScale();

    public native List<MapMeasureRange> getVisibilityRanges();

    public native boolean isDepthCheckEnabled();

    public native boolean isRenderInternalsEnabled();

    public native void setBearing(double d);

    public native void setCoordinates(GeoCoordinates geoCoordinates);

    public native void setDepthCheckEnabled(boolean z);

    public native void setMetadata(Metadata metadata);

    public native void setOpacity(double d);

    public native void setPitch(double d);

    public native void setRenderInternalsEnabled(boolean z);

    public native void setRoll(double d);

    public native void setScale(double d);

    public native void setVisibilityRanges(List<MapMeasureRange> list);

    public MapMarker3D(GeoCoordinates geoCoordinates, MapMarker3DModel mapMarker3DModel) {
        this(make(geoCoordinates, mapMarker3DModel), (Object) null);
        cacheThisInstance();
    }

    public MapMarker3D(GeoCoordinates geoCoordinates, MapImage mapImage, double d, RenderSize.Unit unit) {
        this(make(geoCoordinates, mapImage, d, unit), (Object) null);
        cacheThisInstance();
    }

    public MapMarker3D(GeoCoordinates geoCoordinates, MapMarker3DModel mapMarker3DModel, double d) {
        this(make(geoCoordinates, mapMarker3DModel, d), (Object) null);
        cacheThisInstance();
    }

    public MapMarker3D(GeoCoordinates geoCoordinates, MapMarker3DModel mapMarker3DModel, double d, RenderSize.Unit unit) {
        this(make(geoCoordinates, mapMarker3DModel, d, unit), (Object) null);
        cacheThisInstance();
    }

    protected MapMarker3D(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapMarker3D.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapMarker3D.disposeNativeHandle(j2);
            }
        });
    }
}
