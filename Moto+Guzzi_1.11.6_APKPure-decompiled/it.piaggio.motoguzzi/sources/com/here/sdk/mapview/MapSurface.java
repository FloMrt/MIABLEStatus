package com.here.sdk.mapview;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.DisplayMetrics;
import android.view.Surface;
import com.here.sdk.core.Anchor2D;
import com.here.sdk.core.Color;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Point2D;
import com.here.sdk.core.Rectangle2D;
import com.here.sdk.core.Size2D;
import com.here.sdk.core.engine.SDKLogger;
import com.here.sdk.gestures.Gestures;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class MapSurface implements MapViewBase {
    private static final boolean EXTRA_LOGGING_ENABLED = MapLogConfig.extraLoggingEnabled();
    private static final String LOG_TAG = "MapSurface";
    private final MapViewOptions mInitializationOptions;
    private MapEventsListener mMapEventListener;
    private MapViewInternalHsdk mMapViewInternal;
    private long mNativeSurface;
    private RenderListenerProxy mRenderListenerProxy;

    public interface RenderListener {
        void onFramePrepared();

        void onRenderTargetReleased();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class MapEventsListener implements RenderTargetUpdatedListener {
        private boolean mHasRenderTarget;
        private boolean mIsSceneLoaded;
        private MapView.OnReadyListener mReadyListener;

        @Override // com.here.sdk.mapview.RenderTargetUpdatedListener
        public void onRenderTargetAttached() {
        }

        private MapEventsListener() {
            this.mIsSceneLoaded = false;
            this.mHasRenderTarget = false;
        }

        void setOnReadyListener(MapView.OnReadyListener onReadyListener) {
            this.mReadyListener = onReadyListener;
            if (this.mIsSceneLoaded && this.mHasRenderTarget && onReadyListener != null) {
                onReadyListener.onMapViewReady();
            }
        }

        @Override // com.here.sdk.mapview.RenderTargetUpdatedListener
        public void onRenderTargetUpdated() {
            if (this.mHasRenderTarget) {
                return;
            }
            this.mHasRenderTarget = true;
            handleReadyStateChanged();
        }

        void onRenderTargetDetached() {
            this.mHasRenderTarget = false;
        }

        public void onMapSceneConfigurationSet() {
            if (this.mIsSceneLoaded) {
                return;
            }
            this.mIsSceneLoaded = true;
            handleReadyStateChanged();
        }

        private void handleReadyStateChanged() {
            if (this.mIsSceneLoaded && this.mHasRenderTarget) {
                if (MapSurface.EXTRA_LOGGING_ENABLED) {
                    SDKLogger.info(MapSurface.LOG_TAG, "#**L onMapSurfaceReady()");
                }
                MapView.OnReadyListener onReadyListener = this.mReadyListener;
                if (onReadyListener != null) {
                    onReadyListener.onMapViewReady();
                }
            }
        }

        public void reset() {
            this.mIsSceneLoaded = false;
            this.mHasRenderTarget = false;
            this.mReadyListener = null;
        }
    }

    private static class RenderListenerProxy implements HereMap.RenderListener {
        RenderListener mListener;

        RenderListenerProxy(RenderListener renderListener) {
            this.mListener = renderListener;
        }

        void setListener(RenderListener renderListener) {
            this.mListener = renderListener;
        }

        @Override // com.here.sdk.mapview.HereMap.RenderListener
        public void onFramePrepared() {
            this.mListener.onFramePrepared();
        }

        @Override // com.here.sdk.mapview.HereMap.RenderListener
        public void onRenderTargetReleased() {
            this.mListener.onRenderTargetReleased();
        }
    }

    public MapSurface() {
        this(null, null);
    }

    public MapSurface(MapViewOptions mapViewOptions) {
        this(null, mapViewOptions);
    }

    public MapSurface(Context context) {
        this(context, null);
    }

    public MapSurface(Context context, MapViewOptions mapViewOptions) {
        this.mNativeSurface = 0L;
        MapViewOptions mapViewOptions2 = new MapViewOptions();
        this.mInitializationOptions = mapViewOptions2;
        if (mapViewOptions != null) {
            mapViewOptions2.projection = mapViewOptions.projection;
            if (mapViewOptions.initialBackgroundColor != null) {
                Color color = mapViewOptions.initialBackgroundColor;
                mapViewOptions2.initialBackgroundColor = Color.valueOf(color.red(), color.green(), color.blue());
            }
        } else {
            mapViewOptions2.projection = MapProjection.GLOBE;
            mapViewOptions2.initialBackgroundColor = MapView.DEFAULT_BACKGROUND_COLOR;
        }
        this.mMapEventListener = new MapEventsListener();
        if (context != null) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            this.mMapViewInternal = new MapViewInternalHsdk(mapViewOptions2, displayMetrics.density, DisplayMetricsUtils.extractDpi(displayMetrics), Double.valueOf(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)));
            final WeakReference weakReference = new WeakReference(this.mMapEventListener);
            this.mMapViewInternal.notifyOnSceneConfigurationSet(new MapViewInternalHsdk.SetValidSceneConfigurationCallback() { // from class: com.here.sdk.mapview.MapSurface$$ExternalSyntheticLambda2
                @Override // com.here.sdk.mapview.MapViewInternalHsdk.SetValidSceneConfigurationCallback
                public final void onSceneConfigurationSet(boolean z) {
                    MapSurface.lambda$new$0(weakReference, z);
                }
            });
        }
    }

    static /* synthetic */ void lambda$new$0(WeakReference weakReference, boolean z) {
        MapEventsListener mapEventsListener = (MapEventsListener) weakReference.get();
        if (mapEventsListener != null) {
            mapEventsListener.onMapSceneConfigurationSet();
        }
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public boolean isValid() {
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk == null) {
            return false;
        }
        return mapViewInternalHsdk.isValid();
    }

    public void destroy() {
        destroySurface();
        this.mMapEventListener.reset();
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk != null) {
            mapViewInternalHsdk.destroy();
            this.mMapViewInternal = null;
        }
    }

    public void setOnReadyListener(MapView.OnReadyListener onReadyListener) {
        this.mMapEventListener.setOnReadyListener(onReadyListener);
    }

    public void setSurface(Context context, Surface surface, int i, int i2) {
        setSurface(context, surface, i, i2, null);
    }

    public void attachSurface(Context context, Surface surface, int i, int i2) {
        attachSurface(context, surface, i, i2, null);
    }

    @Deprecated
    public void setSurface(Context context, Surface surface, int i, int i2, RenderListener renderListener) {
        if (this.mMapViewInternal == null) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            this.mMapViewInternal = new MapViewInternalHsdk(this.mInitializationOptions, displayMetrics.density, DisplayMetricsUtils.extractDpi(displayMetrics), Double.valueOf(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)));
            final WeakReference weakReference = new WeakReference(this.mMapEventListener);
            this.mMapViewInternal.notifyOnSceneConfigurationSet(new MapViewInternalHsdk.SetValidSceneConfigurationCallback() { // from class: com.here.sdk.mapview.MapSurface$$ExternalSyntheticLambda0
                @Override // com.here.sdk.mapview.MapViewInternalHsdk.SetValidSceneConfigurationCallback
                public final void onSceneConfigurationSet(boolean z) {
                    MapSurface.lambda$setSurface$1(weakReference, z);
                }
            });
        }
        if (this.mNativeSurface != 0) {
            destroySurface();
        }
        if (surface != null) {
            this.mNativeSurface = NativeSurface.getNativeSurface(surface);
            this.mMapViewInternal.setRenderTargetUpdatedListener(this.mMapEventListener);
            if (renderListener != null) {
                this.mRenderListenerProxy = new RenderListenerProxy(renderListener);
                this.mMapViewInternal.getHereMap().setRenderListener(this.mRenderListenerProxy);
            }
            this.mMapViewInternal.attachHarpToWindowRenderTarget(this.mNativeSurface);
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            this.mMapViewInternal.setDisplayMetrics(displayMetrics2.density, DisplayMetricsUtils.extractDpi(displayMetrics2), Double.valueOf(Math.max(displayMetrics2.widthPixels, displayMetrics2.heightPixels)));
            this.mMapViewInternal.updateWatermark(new Size2D(i, i2));
            this.mMapViewInternal.redraw(null);
        }
    }

    static /* synthetic */ void lambda$setSurface$1(WeakReference weakReference, boolean z) {
        MapEventsListener mapEventsListener = (MapEventsListener) weakReference.get();
        if (mapEventsListener != null) {
            mapEventsListener.onMapSceneConfigurationSet();
        }
    }

    public void attachSurface(Context context, Surface surface, int i, int i2, RenderListener renderListener) {
        if (this.mNativeSurface != 0) {
            destroySurface();
        }
        if (surface == null) {
            SDKLogger.info(LOG_TAG, "Surface argument is null, previously attached surface is destroyed.");
            return;
        }
        long nativeSurface = NativeSurface.getNativeSurface(surface);
        this.mNativeSurface = nativeSurface;
        if (nativeSurface == 0) {
            throw new NullPointerException("Failed to initialise the surface.");
        }
        if (this.mMapViewInternal == null) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            this.mMapViewInternal = new MapViewInternalHsdk(this.mInitializationOptions, displayMetrics.density, DisplayMetricsUtils.extractDpi(displayMetrics), Double.valueOf(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)));
            final WeakReference weakReference = new WeakReference(this.mMapEventListener);
            this.mMapViewInternal.notifyOnSceneConfigurationSet(new MapViewInternalHsdk.SetValidSceneConfigurationCallback() { // from class: com.here.sdk.mapview.MapSurface$$ExternalSyntheticLambda4
                @Override // com.here.sdk.mapview.MapViewInternalHsdk.SetValidSceneConfigurationCallback
                public final void onSceneConfigurationSet(boolean z) {
                    MapSurface.lambda$attachSurface$2(weakReference, z);
                }
            });
        }
        this.mMapViewInternal.setRenderTargetUpdatedListener(this.mMapEventListener);
        if (renderListener != null) {
            this.mRenderListenerProxy = new RenderListenerProxy(renderListener);
            this.mMapViewInternal.getHereMap().setRenderListener(this.mRenderListenerProxy);
        }
        this.mMapViewInternal.attachHarpToWindowRenderTarget(this.mNativeSurface);
        DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
        this.mMapViewInternal.setDisplayMetrics(displayMetrics2.density, DisplayMetricsUtils.extractDpi(displayMetrics2), Double.valueOf(Math.max(displayMetrics2.widthPixels, displayMetrics2.heightPixels)));
        this.mMapViewInternal.updateWatermark(new Size2D(i, i2));
        this.mMapViewInternal.redraw(null);
    }

    static /* synthetic */ void lambda$attachSurface$2(WeakReference weakReference, boolean z) {
        MapEventsListener mapEventsListener = (MapEventsListener) weakReference.get();
        if (mapEventsListener != null) {
            mapEventsListener.onMapSceneConfigurationSet();
        }
    }

    public void destroySurface() {
        if (this.mNativeSurface != 0) {
            this.mMapViewInternal.setRenderTargetUpdatedListener(null);
            this.mMapEventListener.onRenderTargetDetached();
            this.mMapViewInternal.detachHarpFromRenderTarget();
            NativeSurface.releaseNativeSurface(this.mNativeSurface);
            this.mNativeSurface = 0L;
            RenderListenerProxy renderListenerProxy = this.mRenderListenerProxy;
            if (renderListenerProxy != null) {
                renderListenerProxy.setListener(null);
                this.mRenderListenerProxy = null;
                this.mMapViewInternal.getHereMap().setRenderListener(this.mRenderListenerProxy);
            }
        }
    }

    public void redraw(final Runnable runnable) {
        boolean z = EXTRA_LOGGING_ENABLED;
        if (z) {
            SDKLogger.info(LOG_TAG, "#**L redraw");
        }
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk != null) {
            mapViewInternalHsdk.redraw(new MapViewInternalHsdk.RedrawCallback() { // from class: com.here.sdk.mapview.MapSurface$$ExternalSyntheticLambda3
                @Override // com.here.sdk.mapview.MapViewInternalHsdk.RedrawCallback
                public final void onRedrawCompleted() {
                    MapSurface.lambda$redraw$3(runnable);
                }
            });
        } else if (runnable != null) {
            if (z) {
                SDKLogger.info(LOG_TAG, "#**L redraw - invalid MapSurface");
            }
            runnable.run();
        }
    }

    static /* synthetic */ void lambda$redraw$3(Runnable runnable) {
        if (EXTRA_LOGGING_ENABLED) {
            SDKLogger.info(LOG_TAG, "#**L redraw completed");
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public void pick(MapScene.MapPickFilter mapPickFilter, Rectangle2D rectangle2D, MapViewBase.MapPickCallback mapPickCallback) {
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk == null) {
            mapPickCallback.onPickMap(null);
        } else {
            mapViewInternalHsdk.pick(mapPickFilter, rectangle2D, mapPickCallback);
        }
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public Point2D geoToViewCoordinates(GeoCoordinates geoCoordinates) {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.geoToViewCoordinates(geoCoordinates);
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public void addLifecycleListener(MapViewLifecycleListener mapViewLifecycleListener) {
        checkMapViewInternalInitialized();
        this.mMapViewInternal.addLifecycleListener(mapViewLifecycleListener);
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public void removeLifecycleListener(MapViewLifecycleListener mapViewLifecycleListener) {
        checkMapViewInternalInitialized();
        this.mMapViewInternal.removeLifecycleListener(mapViewLifecycleListener);
    }

    public void onResume() {
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk != null) {
            mapViewInternalHsdk.resume();
        }
    }

    public void onPause() {
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk != null) {
            mapViewInternalHsdk.pause();
        }
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public GeoCoordinates viewToGeoCoordinates(Point2D point2D) {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.viewToGeoCoordinates(point2D);
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public Gestures getGestures() {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.getGestures();
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public double getPixelScale() {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.getPixelScale();
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public Size2D getViewportSize() {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.getViewportSize();
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public int getFrameRate() {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.getFrameRate();
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public void setFrameRate(int i) {
        checkMapViewInternalInitialized();
        this.mMapViewInternal.setFrameRate(i);
    }

    public void takeScreenshot(final MapView.TakeScreenshotCallback takeScreenshotCallback) {
        this.mMapViewInternal.takeScreenshot(new MapViewInternalHsdk.TakeScreenshotCallback() { // from class: com.here.sdk.mapview.MapSurface$$ExternalSyntheticLambda1
            @Override // com.here.sdk.mapview.MapViewInternalHsdk.TakeScreenshotCallback
            public final void onScreenshotTaken(byte[] bArr) {
                takeScreenshotCallback.onScreenshotTaken(bArr != null ? BitmapFactory.decodeByteArray(bArr, 0, bArr.length) : null);
            }
        });
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public void setWatermarkLocation(Anchor2D anchor2D, Point2D point2D) {
        checkMapViewInternalInitialized();
        this.mMapViewInternal.setWatermarkLocation(anchor2D, point2D);
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public Size2D getWatermarkSize() {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.getWatermarkSize();
    }

    public static void setShadowQuality(ShadowQuality shadowQuality) {
        MapContextProvider.setShadowQuality(shadowQuality);
    }

    public static ShadowQuality getShadowQuality() {
        return MapContextProvider.getShadowQuality();
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public MapCamera getCamera() {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.getCamera();
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public MapScene getMapScene() {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.getMapScene();
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public MapContext getMapContext() {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.getMapContext();
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public HereMap getHereMap() {
        checkMapViewInternalInitialized();
        return this.mMapViewInternal.getHereMap();
    }

    private void checkMapViewInternalInitialized() {
        if (this.mMapViewInternal == null) {
            throw new IllegalStateException("Please make sure to call MapSurface methods only after calling attachSurface() and before calling destroy().");
        }
    }
}
