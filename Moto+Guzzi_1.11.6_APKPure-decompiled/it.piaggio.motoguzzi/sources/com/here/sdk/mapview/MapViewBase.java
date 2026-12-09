package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.Anchor2D;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Point2D;
import com.here.sdk.core.Rectangle2D;
import com.here.sdk.core.Size2D;
import com.here.sdk.gestures.Gestures;

/* JADX INFO: loaded from: classes4.dex */
public interface MapViewBase {

    @FunctionalInterface
    public interface MapPickCallback {
        void onPickMap(MapPickResult mapPickResult);
    }

    void addLifecycleListener(MapViewLifecycleListener mapViewLifecycleListener);

    Point2D geoToViewCoordinates(GeoCoordinates geoCoordinates);

    MapCamera getCamera();

    int getFrameRate();

    Gestures getGestures();

    HereMap getHereMap();

    MapContext getMapContext();

    MapScene getMapScene();

    double getPixelScale();

    Size2D getViewportSize();

    Size2D getWatermarkSize();

    boolean isValid();

    void pick(MapScene.MapPickFilter mapPickFilter, Rectangle2D rectangle2D, MapPickCallback mapPickCallback);

    void removeLifecycleListener(MapViewLifecycleListener mapViewLifecycleListener);

    void setFrameRate(int i);

    void setWatermarkLocation(Anchor2D anchor2D, Point2D point2D);

    GeoCoordinates viewToGeoCoordinates(Point2D point2D);

    public static class MapPickCallbackImpl extends NativeBase implements MapPickCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.MapViewBase.MapPickCallback
        public native void onPickMap(MapPickResult mapPickResult);

        protected MapPickCallbackImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapViewBase.MapPickCallbackImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    MapPickCallbackImpl.disposeNativeHandle(j2);
                }
            });
        }
    }
}
