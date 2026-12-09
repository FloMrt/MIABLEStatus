package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.Anchor2D;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Point2D;
import com.here.sdk.core.Rectangle2D;
import com.here.sdk.core.Size2D;
import com.here.sdk.gestures.Gestures;

/* JADX INFO: loaded from: classes4.dex */
class MapViewBaseImpl extends NativeBase implements MapViewBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.mapview.MapViewBase
    public native void addLifecycleListener(MapViewLifecycleListener mapViewLifecycleListener);

    @Override // com.here.sdk.mapview.MapViewBase
    public native Point2D geoToViewCoordinates(GeoCoordinates geoCoordinates);

    @Override // com.here.sdk.mapview.MapViewBase
    public native MapCamera getCamera();

    @Override // com.here.sdk.mapview.MapViewBase
    public native int getFrameRate();

    @Override // com.here.sdk.mapview.MapViewBase
    public native Gestures getGestures();

    @Override // com.here.sdk.mapview.MapViewBase
    public native HereMap getHereMap();

    @Override // com.here.sdk.mapview.MapViewBase
    public native MapContext getMapContext();

    @Override // com.here.sdk.mapview.MapViewBase
    public native MapScene getMapScene();

    @Override // com.here.sdk.mapview.MapViewBase
    public native double getPixelScale();

    @Override // com.here.sdk.mapview.MapViewBase
    public native Size2D getViewportSize();

    @Override // com.here.sdk.mapview.MapViewBase
    public native Size2D getWatermarkSize();

    @Override // com.here.sdk.mapview.MapViewBase
    public native boolean isValid();

    @Override // com.here.sdk.mapview.MapViewBase
    public native void pick(MapScene.MapPickFilter mapPickFilter, Rectangle2D rectangle2D, MapViewBase.MapPickCallback mapPickCallback);

    @Override // com.here.sdk.mapview.MapViewBase
    public native void removeLifecycleListener(MapViewLifecycleListener mapViewLifecycleListener);

    @Override // com.here.sdk.mapview.MapViewBase
    public native void setFrameRate(int i);

    @Override // com.here.sdk.mapview.MapViewBase
    public native void setWatermarkLocation(Anchor2D anchor2D, Point2D point2D);

    @Override // com.here.sdk.mapview.MapViewBase
    public native GeoCoordinates viewToGeoCoordinates(Point2D point2D);

    protected MapViewBaseImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapViewBaseImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapViewBaseImpl.disposeNativeHandle(j2);
            }
        });
    }
}
