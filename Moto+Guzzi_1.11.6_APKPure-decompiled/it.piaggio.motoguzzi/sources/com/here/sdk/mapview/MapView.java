package com.here.sdk.mapview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.here.sdk.core.Anchor2D;
import com.here.sdk.core.Color;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.Point2D;
import com.here.sdk.core.Rectangle2D;
import com.here.sdk.core.Size2D;
import com.here.sdk.core.engine.SDKLogger;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.gestures.GestureDetector;
import com.here.sdk.gestures.Gestures;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MapView extends FrameLayout implements MapViewBase {
    private static final String BUNDLE_KEY_MAP_VIEW_ID = "com.here.sdk.bundle_key_map_view_id";
    private static boolean EXTRA_LOGGING_ENABLED = false;
    private static final String LOG_TAG = "MapView";
    private static final long NO_MAP_VIEW_ID = -1;
    private boolean mForceRedrawOnChange;
    private boolean mForceTextureViewInvalidateOnUpdate;
    private GestureDetector mGestureDetector;
    private MapScene.LoadSceneCallback mInitialLoadSceneCallback;
    private MapScheme mInitialScheme;
    private final MapViewOptions mInitializationOptions;
    private boolean mIsPaused;
    private MapEventsListener mMapEventListener;
    private long mMapViewId;
    private MapViewInternalHsdk mMapViewInternal;
    private long mNativeSurface;
    private RenderSurfaceHandler mSurfaceHandler;
    private SurfaceView mSurfaceView;
    private TextureView mTextureView;
    private ViewPinsManager mViewPinsManager;
    private static Map<Long, MapViewInternalHsdk> sStoredInstances = new HashMap();
    private static long sNextId = 0;
    static final Color DEFAULT_BACKGROUND_COLOR = Color.valueOf(-2894893);

    @FunctionalInterface
    public interface OnReadyListener {
        void onMapViewReady();
    }

    @FunctionalInterface
    public interface TakeScreenshotCallback {
        void onScreenshotTaken(Bitmap bitmap);
    }

    public interface ViewPin {
        Anchor2D getAnchorPoint();

        GeoCoordinates getGeoCoordinates();

        void setAnchorPoint(Anchor2D anchor2D);

        void setGeoCoordinates(GeoCoordinates geoCoordinates);

        void unpin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    class RenderSurfaceHandler implements SurfaceHolder.Callback2, TextureView.SurfaceTextureListener {
        private Runnable mRedrawFinishedCallback;
        private Surface mSurface;

        private RenderSurfaceHandler() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.info(MapView.LOG_TAG, "#**L surfaceCreated()");
            }
            initNativeSurface(surfaceHolder.getSurface());
            MapView.this.onViewSizeChanged(surfaceHolder.getSurfaceFrame().width(), surfaceHolder.getSurfaceFrame().height());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.info(MapView.LOG_TAG, "#**L surfaceChanged(): new size " + i2 + "x" + i3);
            }
            MapView.this.onViewSizeChanged(i2, i3);
            MapView.this.forceRedraw();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.info(MapView.LOG_TAG, "#**L surfaceDestroyed()");
            }
            Runnable runnable = this.mRedrawFinishedCallback;
            if (runnable != null) {
                runnable.run();
                this.mRedrawFinishedCallback = null;
            }
            MapView.this.mMapEventListener.onRenderTargetDetached();
            MapView.this.destroyNativeSurface();
        }

        @Override // android.view.SurfaceHolder.Callback2
        public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.error(MapView.LOG_TAG, "#**L surfaceRedrawNeeded() - not supported");
            }
        }

        @Override // android.view.SurfaceHolder.Callback2
        public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, final Runnable runnable) {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.info(MapView.LOG_TAG, "#**L surfaceRedrawNeededAsync()");
            }
            if (MapView.this.mMapViewInternal != null && !MapView.this.mIsPaused) {
                final Runnable runnable2 = this.mRedrawFinishedCallback;
                this.mRedrawFinishedCallback = new Runnable() { // from class: com.here.sdk.mapview.MapView$RenderSurfaceHandler$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MapView.RenderSurfaceHandler.lambda$surfaceRedrawNeededAsync$0(runnable2, runnable);
                    }
                };
                MapView.this.mMapViewInternal.redraw(new MapViewInternalHsdk.RedrawCallback() { // from class: com.here.sdk.mapview.MapView$RenderSurfaceHandler$$ExternalSyntheticLambda1
                    @Override // com.here.sdk.mapview.MapViewInternalHsdk.RedrawCallback
                    public final void onRedrawCompleted() {
                        this.f$0.m844x694abdef();
                    }
                });
            } else if (runnable != null) {
                if (!MapView.this.mIsPaused) {
                    if (MapView.EXTRA_LOGGING_ENABLED) {
                        SDKLogger.info(MapView.LOG_TAG, "#**L surfaceRedrawNeededAsync - invalid MapView");
                    }
                } else {
                    SDKLogger.error(MapView.LOG_TAG, "#**L surfaceRedrawNeededAsync called on a paused MapView");
                }
                runnable.run();
            }
        }

        static /* synthetic */ void lambda$surfaceRedrawNeededAsync$0(Runnable runnable, Runnable runnable2) {
            if (runnable != null) {
                runnable.run();
            }
            if (runnable2 != null) {
                runnable2.run();
            }
        }

        /* JADX INFO: renamed from: lambda$surfaceRedrawNeededAsync$1$com-here-sdk-mapview-MapView$RenderSurfaceHandler, reason: not valid java name */
        /* synthetic */ void m844x694abdef() {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.info(MapView.LOG_TAG, "#**L redraw completed");
            }
            Runnable runnable = this.mRedrawFinishedCallback;
            if (runnable != null) {
                runnable.run();
                this.mRedrawFinishedCallback = null;
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.info(MapView.LOG_TAG, "#**L onSurfaceTextureAvailable(): size " + i + "x" + i2);
            }
            initNativeSurface(new Surface(surfaceTexture));
            MapView.this.onViewSizeChanged(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.info(MapView.LOG_TAG, "#**L onSurfaceTextureSizeChanged(): new size " + i + "x" + i2);
            }
            MapView.this.onViewSizeChanged(i, i2);
            MapView.this.forceRedraw();
            MapView.this.bruteForceRedrawIfEnabled();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.info(MapView.LOG_TAG, "#**L onSurfaceTextureDestroyed()");
            }
            MapView.this.mMapEventListener.onRenderTargetDetached();
            MapView.this.destroyNativeSurface();
            this.mSurface.release();
            this.mSurface = null;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            if (!MapView.this.mForceTextureViewInvalidateOnUpdate || MapView.this.mTextureView == null) {
                return;
            }
            MapView.this.mTextureView.invalidate();
        }

        public void reset() {
            Runnable runnable = this.mRedrawFinishedCallback;
            if (runnable != null) {
                runnable.run();
                this.mRedrawFinishedCallback = null;
            }
        }

        private void initNativeSurface(Surface surface) {
            this.mSurface = surface;
            MapView.this.mNativeSurface = NativeSurface.getNativeSurface(surface);
            MapView.this.mMapViewInternal.setRenderTargetUpdatedListener(MapView.this.mMapEventListener);
            MapView.this.mMapViewInternal.attachHarpToWindowRenderTarget(MapView.this.mNativeSurface);
            SDKLogger.info(MapView.LOG_TAG, String.format("NativeSurface 0x%x created and attached", Long.valueOf(MapView.this.mNativeSurface)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class MapEventsListener implements RenderTargetUpdatedListener {
        private int mHeight;
        private OnReadyListener mReadyListener;
        private final WeakReference<MapView> mWeakMapView;
        private int mWidth;
        private boolean mIsSceneLoaded = false;
        private boolean mHasRenderTarget = false;

        @Override // com.here.sdk.mapview.RenderTargetUpdatedListener
        public void onRenderTargetAttached() {
        }

        MapEventsListener(WeakReference<MapView> weakReference) {
            this.mWeakMapView = weakReference;
        }

        void setOnReadyListener(OnReadyListener onReadyListener) {
            this.mReadyListener = onReadyListener;
            if (this.mIsSceneLoaded && this.mHasRenderTarget && onReadyListener != null) {
                onReadyListener.onMapViewReady();
            }
        }

        void setViewSize(int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
        }

        @Override // com.here.sdk.mapview.RenderTargetUpdatedListener
        public void onRenderTargetUpdated() {
            MapView mapView = this.mWeakMapView.get();
            if (mapView != null) {
                mapView.mViewPinsManager.setup(new GeoConverter(mapView), this.mWidth, this.mHeight);
            }
            if (this.mHasRenderTarget) {
                return;
            }
            this.mHasRenderTarget = true;
            handleReadyStateChanged();
        }

        void onRenderTargetDetached() {
            if (MapView.EXTRA_LOGGING_ENABLED) {
                SDKLogger.info(MapView.LOG_TAG, "#**L onRenderTargetDetached()");
            }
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
                if (MapView.EXTRA_LOGGING_ENABLED) {
                    SDKLogger.info(MapView.LOG_TAG, "#**L onMapViewReady()");
                }
                MapView mapView = this.mWeakMapView.get();
                if (mapView != null) {
                    mapView.mViewPinsManager.updatePositions();
                }
                OnReadyListener onReadyListener = this.mReadyListener;
                if (onReadyListener != null) {
                    onReadyListener.onMapViewReady();
                }
            }
        }
    }

    public MapView(Context context, MapViewOptions mapViewOptions) {
        this(null, mapViewOptions, context, null, 0);
    }

    public MapView(Context context) {
        this(context, null, 0);
    }

    public MapView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MapView(Context context, AttributeSet attributeSet, int i) {
        this(null, null, context, attributeSet, i);
    }

    public MapView(SDKNativeEngine sDKNativeEngine, Context context, AttributeSet attributeSet, int i) {
        this(sDKNativeEngine, null, context, attributeSet, i);
    }

    public MapView(SDKNativeEngine sDKNativeEngine, MapViewOptions mapViewOptions, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mNativeSurface = 0L;
        this.mMapViewId = -1L;
        this.mIsPaused = false;
        MapViewOptions mapViewOptions2 = new MapViewOptions();
        this.mInitializationOptions = mapViewOptions2;
        this.mForceRedrawOnChange = false;
        this.mForceTextureViewInvalidateOnUpdate = false;
        if (SDKNativeEngine.getSharedInstance() == null) {
            throw new IllegalStateException("Before creating a MapView instance please make sure that SDKNativeEngine.makeSharedInstance() was called.");
        }
        EXTRA_LOGGING_ENABLED = MapLogConfig.extraLoggingEnabled();
        mapViewOptions = mapViewOptions == null ? AttributeUtils.getOptions(context, attributeSet) : mapViewOptions;
        if (mapViewOptions != null) {
            mapViewOptions2.projection = mapViewOptions.projection;
            if (mapViewOptions.initialBackgroundColor != null) {
                Color color = mapViewOptions.initialBackgroundColor;
                mapViewOptions2.initialBackgroundColor = Color.valueOf(color.red(), color.green(), color.blue());
            } else {
                mapViewOptions2.initialBackgroundColor = DEFAULT_BACKGROUND_COLOR;
            }
            mapViewOptions2.renderMode = mapViewOptions.renderMode;
        } else {
            mapViewOptions2.projection = MapProjection.GLOBE;
            mapViewOptions2.initialBackgroundColor = DEFAULT_BACKGROUND_COLOR;
        }
        activateNetworkObservation(context.getApplicationContext());
        createSurface();
        MapScheme mapScheme = AttributeUtils.getMapScheme(context, attributeSet);
        this.mInitialScheme = mapScheme;
        if (mapScheme != null) {
            this.mInitialLoadSceneCallback = AttributeUtils.getCallback(context, attributeSet);
        }
    }

    void setInitialBackgroundColor(Color color) {
        this.mInitializationOptions.initialBackgroundColor = Color.valueOf(color.red(), color.green(), color.blue());
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        SurfaceView surfaceView = this.mSurfaceView;
        if (surfaceView != null) {
            surfaceView.setVisibility(i);
        }
    }

    public static void setPrimaryLanguage(LanguageCode languageCode) {
        MapContextProvider.LanguageOptions languageOptions = MapContextProvider.getLanguageOptions();
        languageOptions.primary = languageCode;
        MapContextProvider.setLanguageOptions(languageOptions);
    }

    public static void setSecondaryLanguage(LanguageCode languageCode) {
        MapContextProvider.LanguageOptions languageOptions = MapContextProvider.getLanguageOptions();
        languageOptions.secondary = languageCode;
        MapContextProvider.setLanguageOptions(languageOptions);
    }

    public static LanguageCode getPrimaryLanguage() {
        return MapContextProvider.getLanguageOptions().primary;
    }

    public static LanguageCode getSecondaryLanguage() {
        return MapContextProvider.getLanguageOptions().secondary;
    }

    public static void setShadowQuality(ShadowQuality shadowQuality) {
        MapContextProvider.setShadowQuality(shadowQuality);
    }

    public static ShadowQuality getShadowQuality() {
        return MapContextProvider.getShadowQuality();
    }

    public void onCreate(Bundle bundle) {
        onCreate(bundle, "");
    }

    public void onCreate(Bundle bundle, String str) {
        if (EXTRA_LOGGING_ENABLED) {
            SDKLogger.info(LOG_TAG, "#**L onCreate(): id='" + str + Constants.QUOTES);
        }
        long j = -1;
        if (bundle != null) {
            j = bundle.getLong(BUNDLE_KEY_MAP_VIEW_ID + str, -1L);
        }
        if (sStoredInstances.containsKey(Long.valueOf(j))) {
            this.mMapViewInternal = sStoredInstances.remove(Long.valueOf(j));
        }
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk == null || mapViewInternalHsdk.isDestroyed()) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            this.mMapViewInternal = new MapViewInternalHsdk(this.mInitializationOptions, displayMetrics.density, DisplayMetricsUtils.extractDpi(displayMetrics), Double.valueOf(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)));
        }
        long j2 = this.mNativeSurface;
        if (j2 != 0) {
            this.mMapViewInternal.attachHarpToWindowRenderTarget(j2);
            forceRedraw();
        }
        this.mMapViewInternal.getCamera().addListener(this.mViewPinsManager);
        this.mMapEventListener = new MapEventsListener(new WeakReference(this));
        final WeakReference weakReference = new WeakReference(this.mMapEventListener);
        this.mMapViewInternal.notifyOnSceneConfigurationSet(new MapViewInternalHsdk.SetValidSceneConfigurationCallback() { // from class: com.here.sdk.mapview.MapView$$ExternalSyntheticLambda0
            @Override // com.here.sdk.mapview.MapViewInternalHsdk.SetValidSceneConfigurationCallback
            public final void onSceneConfigurationSet(boolean z) {
                MapView.lambda$onCreate$0(weakReference, z);
            }
        });
        this.mGestureDetector = new GestureDetector(this.mMapViewInternal.getInternalGestureDetector());
        if (this.mInitialScheme != null) {
            getMapScene().loadScene(this.mInitialScheme, this.mInitialLoadSceneCallback);
            this.mInitialScheme = null;
        }
    }

    static /* synthetic */ void lambda$onCreate$0(WeakReference weakReference, boolean z) {
        MapEventsListener mapEventsListener = (MapEventsListener) weakReference.get();
        if (mapEventsListener != null) {
            mapEventsListener.onMapSceneConfigurationSet();
        }
    }

    public void setOnReadyListener(OnReadyListener onReadyListener) {
        checkMapViewInternalInitialized();
        this.mMapEventListener.setOnReadyListener(onReadyListener);
    }

    public void onResume() {
        if (EXTRA_LOGGING_ENABLED) {
            SDKLogger.info(LOG_TAG, "#**L onResume()");
        }
        this.mMapViewInternal.resume();
        this.mIsPaused = false;
        bruteForceRedrawIfEnabled();
        long j = this.mMapViewId;
        if (j == -1 || !sStoredInstances.containsKey(Long.valueOf(j))) {
            return;
        }
        sStoredInstances.remove(Long.valueOf(this.mMapViewId));
        this.mMapViewId = -1L;
    }

    public void onPause() {
        if (EXTRA_LOGGING_ENABLED) {
            SDKLogger.info(LOG_TAG, "#**L onPause()");
        }
        this.mMapViewInternal.pause();
        this.mIsPaused = true;
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public boolean isValid() {
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk == null) {
            return false;
        }
        return mapViewInternalHsdk.isValid();
    }

    public void onDestroy() {
        if (EXTRA_LOGGING_ENABLED) {
            SDKLogger.info(LOG_TAG, "#**L onDestroy()");
        }
        this.mMapViewInternal.getCamera().removeListener(this.mViewPinsManager);
        this.mMapEventListener.setOnReadyListener(null);
        SDKLogger.info(LOG_TAG, "#**L onDestroy() - release surface");
        destroyNativeSurface();
        if (!sStoredInstances.containsValue(this.mMapViewInternal)) {
            SDKLogger.info(LOG_TAG, "#**L onDestroy() - destroy mapview internal");
            this.mMapViewInternal.destroy();
        }
        SurfaceView surfaceView = this.mSurfaceView;
        if (surfaceView != null) {
            surfaceView.getHolder().removeCallback(this.mSurfaceHandler);
        }
        this.mSurfaceHandler.reset();
        removeAllViews();
        long liveInstanceCount = MapViewInternalHsdk.getLiveInstanceCount();
        boolean z = sStoredInstances.containsValue(this.mMapViewInternal) && liveInstanceCount == 1;
        if (liveInstanceCount == 0 || z) {
            NetworkChangesObserver.stopObserving(getContext().getApplicationContext());
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle, "");
    }

    public void onSaveInstanceState(Bundle bundle, String str) {
        if (EXTRA_LOGGING_ENABLED) {
            SDKLogger.info(LOG_TAG, "#**L onSaveInstanceState(): id='" + str + Constants.QUOTES);
        }
        if (this.mMapViewInternal != null) {
            sStoredInstances.put(Long.valueOf(sNextId), this.mMapViewInternal);
            long j = sNextId;
            this.mMapViewId = j;
            sNextId = j + 1;
            bundle.putLong(BUNDLE_KEY_MAP_VIEW_ID + str, this.mMapViewId);
        }
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public void pick(MapScene.MapPickFilter mapPickFilter, Rectangle2D rectangle2D, MapViewBase.MapPickCallback mapPickCallback) {
        this.mMapViewInternal.pick(mapPickFilter, rectangle2D, mapPickCallback);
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

    public ViewPin pinView(View view, GeoCoordinates geoCoordinates) {
        return this.mViewPinsManager.pinView(view, geoCoordinates);
    }

    public void unpinView(View view) {
        this.mViewPinsManager.unpinView(view);
    }

    public List<ViewPin> getViewPins() {
        return new ArrayList(this.mViewPinsManager.getViewPins());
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
        return this.mMapViewInternal.getFrameRate();
    }

    @Override // com.here.sdk.mapview.MapViewBase
    public void setFrameRate(int i) {
        this.mMapViewInternal.setFrameRate(i);
    }

    public void takeScreenshot(final TakeScreenshotCallback takeScreenshotCallback) {
        checkMapViewInternalInitialized();
        this.mMapViewInternal.takeScreenshot(new MapViewInternalHsdk.TakeScreenshotCallback() { // from class: com.here.sdk.mapview.MapView$$ExternalSyntheticLambda1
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

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.mGestureDetector.processMotionEvent(motionEvent);
        return true;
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

    void createSurface() {
        if (EXTRA_LOGGING_ENABLED) {
            SDKLogger.info(LOG_TAG, "#**L createSurface()");
        }
        this.mViewPinsManager = new ViewPinsManager(getContext());
        this.mSurfaceHandler = new RenderSurfaceHandler();
        if (this.mInitializationOptions.renderMode == MapRenderMode.TEXTURE) {
            TextureView textureView = new TextureView(getContext());
            this.mTextureView = textureView;
            textureView.setSurfaceTextureListener(this.mSurfaceHandler);
            addView(this.mTextureView);
        } else if (this.mInitializationOptions.renderMode == MapRenderMode.SURFACE) {
            SurfaceView surfaceView = new SurfaceView(getContext());
            this.mSurfaceView = surfaceView;
            surfaceView.getHolder().addCallback(this.mSurfaceHandler);
            this.mSurfaceView.setWillNotDraw(false);
            addView(this.mSurfaceView);
        }
        addView(this.mViewPinsManager);
    }

    void destroySurface() {
        if (EXTRA_LOGGING_ENABLED) {
            SDKLogger.info(LOG_TAG, "#**L destroySurface()");
        }
        removeAllViews();
        destroyNativeSurface();
    }

    SurfaceView getSurfaceView() {
        return this.mSurfaceView;
    }

    Surface getSurface() {
        RenderSurfaceHandler renderSurfaceHandler = this.mSurfaceHandler;
        if (renderSurfaceHandler != null) {
            return renderSurfaceHandler.mSurface;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onViewSizeChanged(int i, int i2) {
        this.mMapEventListener.setViewSize(i, i2);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.mMapViewInternal.setDisplayMetrics(displayMetrics.density, DisplayMetricsUtils.extractDpi(displayMetrics), Double.valueOf(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)));
        this.mMapViewInternal.updateWatermark(new Size2D(i, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroyNativeSurface() {
        SDKLogger.info(LOG_TAG, String.format("destroying native surface 0x%x", Long.valueOf(this.mNativeSurface)));
        if (this.mNativeSurface != 0) {
            this.mMapViewInternal.setRenderTargetUpdatedListener(null);
            this.mViewPinsManager.setup(null, 0, 0);
            this.mMapViewInternal.detachHarpFromRenderTarget();
            NativeSurface.releaseNativeSurface(this.mNativeSurface);
            SDKLogger.info(LOG_TAG, String.format("NativeSurface 0x%x is destroyed", Long.valueOf(this.mNativeSurface)));
            this.mNativeSurface = 0L;
        }
    }

    private void checkMapViewInternalInitialized() {
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk == null || mapViewInternalHsdk.isDestroyed()) {
            throw new IllegalStateException("Please call MapView.onCreate() before calling any other MapView methods.");
        }
    }

    private void setContinuousRendering(boolean z) {
        this.mMapViewInternal.setContinuousRendering(z);
    }

    private boolean isContinuousRendering() {
        return this.mMapViewInternal.isContinuousRendering();
    }

    void enableForceRedrawOnChange() {
        this.mForceRedrawOnChange = true;
    }

    void enableForceTextureViewInvalidateOnUpdate() {
        this.mForceTextureViewInvalidateOnUpdate = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bruteForceRedrawIfEnabled() {
        if (this.mForceRedrawOnChange) {
            postDelayed(new Runnable() { // from class: com.here.sdk.mapview.MapView$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.forceRedraw();
                }
            }, 10L);
            postDelayed(new Runnable() { // from class: com.here.sdk.mapview.MapView$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.forceRedraw();
                }
            }, 60L);
            postDelayed(new Runnable() { // from class: com.here.sdk.mapview.MapView$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.forceRedraw();
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void forceRedraw() {
        MapViewInternalHsdk mapViewInternalHsdk = this.mMapViewInternal;
        if (mapViewInternalHsdk != null) {
            mapViewInternalHsdk.redraw(null);
        }
    }

    private static void activateNetworkObservation(final Context context) {
        NetworkChangesObserver.startObserving(context, new NetworkChangesObserver.Listener() { // from class: com.here.sdk.mapview.MapView.1
            @Override // com.here.sdk.mapview.NetworkChangesObserver.Listener
            public void onDisconnected() {
            }

            @Override // com.here.sdk.mapview.NetworkChangesObserver.Listener
            public void onConnected() {
                new Handler(context.getMainLooper()).post(new Runnable() { // from class: com.here.sdk.mapview.MapView$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MapViewInternalHsdk.invalidateViews();
                    }
                });
            }
        });
    }
}
