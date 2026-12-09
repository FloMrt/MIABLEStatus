package com.here.sdk.mapview;

import com.here.NativeBase;
import com.here.sdk.core.Anchor2D;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Point2D;
import com.here.sdk.core.Rectangle2D;
import com.here.sdk.core.Size2D;
import com.here.sdk.gestures.Gestures;
import com.here.sdk.gestures.InternalGestureDetector;

/* JADX INFO: loaded from: classes4.dex */
final class MapViewInternalHsdk extends NativeBase implements MapViewBase {

    @FunctionalInterface
    public interface RedrawCallback {
        void onRedrawCompleted();
    }

    @FunctionalInterface
    public interface SetValidSceneConfigurationCallback {
        void onSceneConfigurationSet(boolean z);
    }

    @FunctionalInterface
    public interface TakeScreenshotCallback {
        void onScreenshotTaken(byte[] bArr);
    }

    private native void cacheThisInstance();

    private static native long create(MapViewOptions mapViewOptions, double d, double d2, Double d3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native long getLiveInstanceCount();

    public static native void invalidateViews();

    @Override // com.here.sdk.mapview.MapViewBase
    public native void addLifecycleListener(MapViewLifecycleListener mapViewLifecycleListener);

    public native void attachHarpToWindowRenderTarget(long j);

    public native void destroy();

    public native void detachHarpFromRenderTarget();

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

    public native InternalGestureDetector getInternalGestureDetector();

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

    public native boolean isContinuousRendering();

    public native boolean isDestroyed();

    @Override // com.here.sdk.mapview.MapViewBase
    public native boolean isValid();

    public native void notifyOnSceneConfigurationSet(SetValidSceneConfigurationCallback setValidSceneConfigurationCallback);

    public native void pause();

    @Override // com.here.sdk.mapview.MapViewBase
    public native void pick(MapScene.MapPickFilter mapPickFilter, Rectangle2D rectangle2D, MapViewBase.MapPickCallback mapPickCallback);

    public native void redraw(RedrawCallback redrawCallback);

    public native void reloadWatermark(String str);

    @Override // com.here.sdk.mapview.MapViewBase
    public native void removeLifecycleListener(MapViewLifecycleListener mapViewLifecycleListener);

    public native void resume();

    public native void setContinuousRendering(boolean z);

    public native void setDisplayMetrics(double d, double d2, Double d3);

    @Override // com.here.sdk.mapview.MapViewBase
    public native void setFrameRate(int i);

    public native void setRenderTargetUpdatedListener(RenderTargetUpdatedListener renderTargetUpdatedListener);

    @Override // com.here.sdk.mapview.MapViewBase
    public native void setWatermarkLocation(Anchor2D anchor2D, Point2D point2D);

    public native void takeScreenshot(TakeScreenshotCallback takeScreenshotCallback);

    public native void updateWatermark(Size2D size2D);

    @Override // com.here.sdk.mapview.MapViewBase
    public native GeoCoordinates viewToGeoCoordinates(Point2D point2D);

    static class RedrawCallbackImpl extends NativeBase implements RedrawCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.MapViewInternalHsdk.RedrawCallback
        public native void onRedrawCompleted();

        protected RedrawCallbackImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapViewInternalHsdk.RedrawCallbackImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    RedrawCallbackImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    static class TakeScreenshotCallbackImpl extends NativeBase implements TakeScreenshotCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.MapViewInternalHsdk.TakeScreenshotCallback
        public native void onScreenshotTaken(byte[] bArr);

        protected TakeScreenshotCallbackImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapViewInternalHsdk.TakeScreenshotCallbackImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    TakeScreenshotCallbackImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    static class SetValidSceneConfigurationCallbackImpl extends NativeBase implements SetValidSceneConfigurationCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.MapViewInternalHsdk.SetValidSceneConfigurationCallback
        public native void onSceneConfigurationSet(boolean z);

        protected SetValidSceneConfigurationCallbackImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapViewInternalHsdk.SetValidSceneConfigurationCallbackImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    SetValidSceneConfigurationCallbackImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    public MapViewInternalHsdk(MapViewOptions mapViewOptions, double d, double d2, Double d3) {
        this(create(mapViewOptions, d, d2, d3), null);
        cacheThisInstance();
    }

    protected MapViewInternalHsdk(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.MapViewInternalHsdk.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                MapViewInternalHsdk.disposeNativeHandle(j2);
            }
        });
    }
}
