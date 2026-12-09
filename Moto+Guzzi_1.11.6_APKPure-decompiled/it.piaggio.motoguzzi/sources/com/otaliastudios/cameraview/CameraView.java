package com.otaliastudios.cameraview;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.location.Location;
import android.media.MediaActionSound;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.internal.AnalyticsEvents;
import com.otaliastudios.cameraview.controls.Audio;
import com.otaliastudios.cameraview.controls.AudioCodec;
import com.otaliastudios.cameraview.controls.Control;
import com.otaliastudios.cameraview.controls.ControlParser;
import com.otaliastudios.cameraview.controls.Engine;
import com.otaliastudios.cameraview.controls.Facing;
import com.otaliastudios.cameraview.controls.Flash;
import com.otaliastudios.cameraview.controls.Grid;
import com.otaliastudios.cameraview.controls.Hdr;
import com.otaliastudios.cameraview.controls.Mode;
import com.otaliastudios.cameraview.controls.PictureFormat;
import com.otaliastudios.cameraview.controls.Preview;
import com.otaliastudios.cameraview.controls.VideoCodec;
import com.otaliastudios.cameraview.controls.WhiteBalance;
import com.otaliastudios.cameraview.engine.Camera1Engine;
import com.otaliastudios.cameraview.engine.Camera2Engine;
import com.otaliastudios.cameraview.engine.CameraEngine;
import com.otaliastudios.cameraview.engine.offset.Reference;
import com.otaliastudios.cameraview.engine.orchestrator.CameraState;
import com.otaliastudios.cameraview.filter.Filter;
import com.otaliastudios.cameraview.filter.FilterParser;
import com.otaliastudios.cameraview.filter.NoFilter;
import com.otaliastudios.cameraview.filter.OneParameterFilter;
import com.otaliastudios.cameraview.filter.TwoParameterFilter;
import com.otaliastudios.cameraview.frame.Frame;
import com.otaliastudios.cameraview.frame.FrameProcessor;
import com.otaliastudios.cameraview.gesture.Gesture;
import com.otaliastudios.cameraview.gesture.GestureAction;
import com.otaliastudios.cameraview.gesture.GestureFinder;
import com.otaliastudios.cameraview.gesture.GestureParser;
import com.otaliastudios.cameraview.gesture.PinchGestureFinder;
import com.otaliastudios.cameraview.gesture.ScrollGestureFinder;
import com.otaliastudios.cameraview.gesture.TapGestureFinder;
import com.otaliastudios.cameraview.internal.CropHelper;
import com.otaliastudios.cameraview.internal.GridLinesLayout;
import com.otaliastudios.cameraview.internal.OrientationHelper;
import com.otaliastudios.cameraview.markers.AutoFocusMarker;
import com.otaliastudios.cameraview.markers.AutoFocusTrigger;
import com.otaliastudios.cameraview.markers.MarkerLayout;
import com.otaliastudios.cameraview.markers.MarkerParser;
import com.otaliastudios.cameraview.metering.MeteringRegions;
import com.otaliastudios.cameraview.overlay.OverlayLayout;
import com.otaliastudios.cameraview.preview.CameraPreview;
import com.otaliastudios.cameraview.preview.FilterCameraPreview;
import com.otaliastudios.cameraview.preview.GlCameraPreview;
import com.otaliastudios.cameraview.preview.SurfaceCameraPreview;
import com.otaliastudios.cameraview.preview.TextureCameraPreview;
import com.otaliastudios.cameraview.size.AspectRatio;
import com.otaliastudios.cameraview.size.Size;
import com.otaliastudios.cameraview.size.SizeSelector;
import com.otaliastudios.cameraview.size.SizeSelectorParser;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.File;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class CameraView extends FrameLayout implements LifecycleObserver {
    static final long DEFAULT_AUTOFOCUS_RESET_DELAY_MILLIS = 3000;
    static final int DEFAULT_FRAME_PROCESSING_EXECUTORS = 1;
    static final int DEFAULT_FRAME_PROCESSING_POOL_SIZE = 2;
    static final boolean DEFAULT_PICTURE_METERING = true;
    static final boolean DEFAULT_PICTURE_SNAPSHOT_METERING = false;
    static final boolean DEFAULT_PLAY_SOUNDS = true;
    static final boolean DEFAULT_REQUEST_PERMISSIONS = true;
    static final boolean DEFAULT_USE_DEVICE_ORIENTATION = true;
    public static final int PERMISSION_REQUEST_CODE = 16;
    private int mActiveGestures;
    private AutoFocusMarker mAutoFocusMarker;
    CameraCallbacks mCameraCallbacks;
    private CameraEngine mCameraEngine;
    private CameraPreview mCameraPreview;
    private Engine mEngine;
    private boolean mExperimental;
    private Executor mFrameProcessingExecutor;
    private int mFrameProcessingExecutors;
    List<FrameProcessor> mFrameProcessors;
    private HashMap<Gesture, GestureAction> mGestureMap;
    GridLinesLayout mGridLinesLayout;
    private boolean mInEditor;
    private boolean mKeepScreenOn;
    private Size mLastPreviewStreamSize;
    private Lifecycle mLifecycle;
    List<CameraListener> mListeners;
    MarkerLayout mMarkerLayout;
    private OrientationHelper mOrientationHelper;
    OverlayLayout mOverlayLayout;
    private Filter mPendingFilter;
    PinchGestureFinder mPinchGestureFinder;
    private boolean mPlaySounds;
    private Preview mPreview;
    private boolean mRequestPermissions;
    ScrollGestureFinder mScrollGestureFinder;
    private MediaActionSound mSound;
    TapGestureFinder mTapGestureFinder;
    private Handler mUiHandler;
    private boolean mUseDeviceOrientation;
    private static final String TAG = "CameraView";
    private static final CameraLogger LOG = CameraLogger.create(TAG);

    public CameraView(Context context) {
        super(context, null);
        this.mGestureMap = new HashMap<>(4);
        this.mListeners = new CopyOnWriteArrayList();
        this.mFrameProcessors = new CopyOnWriteArrayList();
        initialize(context, null);
    }

    public CameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mGestureMap = new HashMap<>(4);
        this.mListeners = new CopyOnWriteArrayList();
        this.mFrameProcessors = new CopyOnWriteArrayList();
        initialize(context, attributeSet);
    }

    private void initialize(Context context, AttributeSet attributeSet) {
        boolean zIsInEditMode = isInEditMode();
        this.mInEditor = zIsInEditMode;
        if (zIsInEditMode) {
            return;
        }
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CameraView, 0, 0);
        ControlParser controlParser = new ControlParser(context, typedArrayObtainStyledAttributes);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CameraView_cameraPlaySounds, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CameraView_cameraUseDeviceOrientation, true);
        this.mExperimental = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CameraView_cameraExperimental, false);
        this.mRequestPermissions = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CameraView_cameraRequestPermissions, true);
        this.mPreview = controlParser.getPreview();
        this.mEngine = controlParser.getEngine();
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.CameraView_cameraGridColor, GridLinesLayout.DEFAULT_COLOR);
        long j = (long) typedArrayObtainStyledAttributes.getFloat(R.styleable.CameraView_cameraVideoMaxSize, 0.0f);
        int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraVideoMaxDuration, 0);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraVideoBitRate, 0);
        int integer3 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraAudioBitRate, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.CameraView_cameraPreviewFrameRate, 0.0f);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CameraView_cameraPreviewFrameRateExact, false);
        long integer4 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraAutoFocusResetDelay, 3000);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CameraView_cameraPictureMetering, true);
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CameraView_cameraPictureSnapshotMetering, false);
        int integer5 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraSnapshotMaxWidth, 0);
        int integer6 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraSnapshotMaxHeight, 0);
        int integer7 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraFrameProcessingMaxWidth, 0);
        int integer8 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraFrameProcessingMaxHeight, 0);
        int integer9 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraFrameProcessingFormat, 0);
        int integer10 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraFrameProcessingPoolSize, 2);
        int integer11 = typedArrayObtainStyledAttributes.getInteger(R.styleable.CameraView_cameraFrameProcessingExecutors, 1);
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CameraView_cameraDrawHardwareOverlays, false);
        SizeSelectorParser sizeSelectorParser = new SizeSelectorParser(typedArrayObtainStyledAttributes);
        GestureParser gestureParser = new GestureParser(typedArrayObtainStyledAttributes);
        MarkerParser markerParser = new MarkerParser(typedArrayObtainStyledAttributes);
        FilterParser filterParser = new FilterParser(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        this.mCameraCallbacks = new CameraCallbacks();
        this.mUiHandler = new Handler(Looper.getMainLooper());
        this.mPinchGestureFinder = new PinchGestureFinder(this.mCameraCallbacks);
        this.mTapGestureFinder = new TapGestureFinder(this.mCameraCallbacks);
        this.mScrollGestureFinder = new ScrollGestureFinder(this.mCameraCallbacks);
        this.mGridLinesLayout = new GridLinesLayout(context);
        this.mOverlayLayout = new OverlayLayout(context);
        this.mMarkerLayout = new MarkerLayout(context);
        addView(this.mGridLinesLayout);
        addView(this.mMarkerLayout);
        addView(this.mOverlayLayout);
        doInstantiateEngine();
        setPlaySounds(z);
        setUseDeviceOrientation(z2);
        setGrid(controlParser.getGrid());
        setGridColor(color);
        setDrawHardwareOverlays(z6);
        setFacing(controlParser.getFacing());
        setFlash(controlParser.getFlash());
        setMode(controlParser.getMode());
        setWhiteBalance(controlParser.getWhiteBalance());
        setHdr(controlParser.getHdr());
        setAudio(controlParser.getAudio());
        setAudioBitRate(integer3);
        setAudioCodec(controlParser.getAudioCodec());
        setPictureSize(sizeSelectorParser.getPictureSizeSelector());
        setPictureMetering(z4);
        setPictureSnapshotMetering(z5);
        setPictureFormat(controlParser.getPictureFormat());
        setVideoSize(sizeSelectorParser.getVideoSizeSelector());
        setVideoCodec(controlParser.getVideoCodec());
        setVideoMaxSize(j);
        setVideoMaxDuration(integer);
        setVideoBitRate(integer2);
        setAutoFocusResetDelay(integer4);
        setPreviewFrameRateExact(z3);
        setPreviewFrameRate(f);
        setSnapshotMaxWidth(integer5);
        setSnapshotMaxHeight(integer6);
        setFrameProcessingMaxWidth(integer7);
        setFrameProcessingMaxHeight(integer8);
        setFrameProcessingFormat(integer9);
        setFrameProcessingPoolSize(integer10);
        setFrameProcessingExecutors(integer11);
        mapGesture(Gesture.TAP, gestureParser.getTapAction());
        mapGesture(Gesture.LONG_TAP, gestureParser.getLongTapAction());
        mapGesture(Gesture.PINCH, gestureParser.getPinchAction());
        mapGesture(Gesture.SCROLL_HORIZONTAL, gestureParser.getHorizontalScrollAction());
        mapGesture(Gesture.SCROLL_VERTICAL, gestureParser.getVerticalScrollAction());
        setAutoFocusMarker(markerParser.getAutoFocusMarker());
        setFilter(filterParser.getFilter());
        this.mOrientationHelper = new OrientationHelper(context, this.mCameraCallbacks);
    }

    private void doInstantiateEngine() {
        CameraLogger cameraLogger = LOG;
        cameraLogger.w("doInstantiateEngine:", "instantiating. engine:", this.mEngine);
        CameraEngine cameraEngineInstantiateCameraEngine = instantiateCameraEngine(this.mEngine, this.mCameraCallbacks);
        this.mCameraEngine = cameraEngineInstantiateCameraEngine;
        cameraLogger.w("doInstantiateEngine:", "instantiated. engine:", cameraEngineInstantiateCameraEngine.getClass().getSimpleName());
        this.mCameraEngine.setOverlay(this.mOverlayLayout);
    }

    void doInstantiatePreview() {
        CameraLogger cameraLogger = LOG;
        cameraLogger.w("doInstantiateEngine:", "instantiating. preview:", this.mPreview);
        CameraPreview cameraPreviewInstantiatePreview = instantiatePreview(this.mPreview, getContext(), this);
        this.mCameraPreview = cameraPreviewInstantiatePreview;
        cameraLogger.w("doInstantiateEngine:", "instantiated. preview:", cameraPreviewInstantiatePreview.getClass().getSimpleName());
        this.mCameraEngine.setPreview(this.mCameraPreview);
        Filter filter = this.mPendingFilter;
        if (filter != null) {
            setFilter(filter);
            this.mPendingFilter = null;
        }
    }

    protected CameraEngine instantiateCameraEngine(Engine engine, CameraEngine.Callback callback) {
        if (this.mExperimental && engine == Engine.CAMERA2) {
            return new Camera2Engine(callback);
        }
        this.mEngine = Engine.CAMERA1;
        return new Camera1Engine(callback);
    }

    protected CameraPreview instantiatePreview(Preview preview, Context context, ViewGroup viewGroup) {
        int i = AnonymousClass7.$SwitchMap$com$otaliastudios$cameraview$controls$Preview[preview.ordinal()];
        if (i == 1) {
            return new SurfaceCameraPreview(context, viewGroup);
        }
        if (i == 2 && isHardwareAccelerated()) {
            return new TextureCameraPreview(context, viewGroup);
        }
        this.mPreview = Preview.GL_SURFACE;
        return new GlCameraPreview(context, viewGroup);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.mInEditor && this.mCameraPreview == null) {
            doInstantiatePreview();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.mLastPreviewStreamSize = null;
        super.onDetachedFromWindow();
    }

    private String ms(int i) {
        if (i == Integer.MIN_VALUE) {
            return "AT_MOST";
        }
        if (i == 0) {
            return "UNSPECIFIED";
        }
        if (i != 1073741824) {
            return null;
        }
        return "EXACTLY";
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.mInEditor) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
            return;
        }
        Size previewStreamSize = this.mCameraEngine.getPreviewStreamSize(Reference.VIEW);
        this.mLastPreviewStreamSize = previewStreamSize;
        if (previewStreamSize == null) {
            LOG.w("onMeasure:", "surface is not ready. Calling default behavior.");
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float width = this.mLastPreviewStreamSize.getWidth();
        float height = this.mLastPreviewStreamSize.getHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (this.mCameraPreview.supportsCropping()) {
            if (mode == Integer.MIN_VALUE && layoutParams.width == -1) {
                mode = 1073741824;
            }
            if (mode2 == Integer.MIN_VALUE && layoutParams.height == -1) {
                mode2 = 1073741824;
            }
        } else {
            if (mode == 1073741824) {
                mode = Integer.MIN_VALUE;
            }
            if (mode2 == 1073741824) {
                mode2 = Integer.MIN_VALUE;
            }
        }
        CameraLogger cameraLogger = LOG;
        cameraLogger.i("onMeasure:", "requested dimensions are (" + size + "[" + ms(mode) + "]x" + size2 + "[" + ms(mode2) + "])");
        StringBuilder sb = new StringBuilder(Constants.INITIALIZER);
        sb.append(width);
        sb.append("x");
        sb.append(height);
        sb.append(Constants.CLOSER);
        cameraLogger.i("onMeasure:", "previewSize is", sb.toString());
        if (mode == 1073741824 && mode2 == 1073741824) {
            cameraLogger.i("onMeasure:", "both are MATCH_PARENT or fixed value. We adapt.", "This means CROP_CENTER.", Constants.INITIALIZER + size + "x" + size2 + Constants.CLOSER);
            super.onMeasure(i, i2);
            return;
        }
        if (mode == 0 && mode2 == 0) {
            cameraLogger.i("onMeasure:", "both are completely free.", "We respect that and extend to the whole preview size.", Constants.INITIALIZER + width + "x" + height + Constants.CLOSER);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) width, 1073741824), View.MeasureSpec.makeMeasureSpec((int) height, 1073741824));
            return;
        }
        float f = height / width;
        if (mode == 0 || mode2 == 0) {
            if (mode == 0) {
                size = Math.round(size2 / f);
            } else {
                size2 = Math.round(size * f);
            }
            cameraLogger.i("onMeasure:", "one dimension was free, we adapted it to fit the ratio.", Constants.INITIALIZER + size + "x" + size2 + Constants.CLOSER);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            return;
        }
        if (mode == 1073741824 || mode2 == 1073741824) {
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(Math.round(size2 / f), size);
            } else {
                size2 = Math.min(Math.round(size * f), size2);
            }
            cameraLogger.i("onMeasure:", "one dimension was EXACTLY, another AT_MOST.", "We have TRIED to fit the aspect ratio, but it's not guaranteed.", Constants.INITIALIZER + size + "x" + size2 + Constants.CLOSER);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            return;
        }
        float f2 = size2;
        float f3 = size;
        if (f2 / f3 >= f) {
            size2 = Math.round(f3 * f);
        } else {
            size = Math.round(f2 / f);
        }
        cameraLogger.i("onMeasure:", "both dimension were AT_MOST.", "We fit the preview aspect ratio.", Constants.INITIALIZER + size + "x" + size2 + Constants.CLOSER);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    public boolean mapGesture(Gesture gesture, GestureAction gestureAction) {
        GestureAction gestureAction2 = GestureAction.NONE;
        if (gesture.isAssignableTo(gestureAction)) {
            this.mGestureMap.put(gesture, gestureAction);
            int i = AnonymousClass7.$SwitchMap$com$otaliastudios$cameraview$gesture$Gesture[gesture.ordinal()];
            if (i == 1) {
                this.mPinchGestureFinder.setActive(this.mGestureMap.get(Gesture.PINCH) != gestureAction2);
            } else if (i == 2 || i == 3) {
                this.mTapGestureFinder.setActive((this.mGestureMap.get(Gesture.TAP) == gestureAction2 && this.mGestureMap.get(Gesture.LONG_TAP) == gestureAction2) ? false : true);
            } else if (i == 4 || i == 5) {
                this.mScrollGestureFinder.setActive((this.mGestureMap.get(Gesture.SCROLL_HORIZONTAL) == gestureAction2 && this.mGestureMap.get(Gesture.SCROLL_VERTICAL) == gestureAction2) ? false : true);
            }
            this.mActiveGestures = 0;
            Iterator<GestureAction> it2 = this.mGestureMap.values().iterator();
            while (it2.hasNext()) {
                this.mActiveGestures += it2.next() == GestureAction.NONE ? 0 : 1;
            }
            return true;
        }
        mapGesture(gesture, gestureAction2);
        return false;
    }

    public void clearGesture(Gesture gesture) {
        mapGesture(gesture, GestureAction.NONE);
    }

    public GestureAction getGestureAction(Gesture gesture) {
        return this.mGestureMap.get(gesture);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.mActiveGestures > 0;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isOpened()) {
            return true;
        }
        CameraOptions cameraOptions = this.mCameraEngine.getCameraOptions();
        if (cameraOptions == null) {
            throw new IllegalStateException("Options should not be null here.");
        }
        if (this.mPinchGestureFinder.onTouchEvent(motionEvent)) {
            LOG.i("onTouchEvent", "pinch!");
            onGesture(this.mPinchGestureFinder, cameraOptions);
        } else if (this.mScrollGestureFinder.onTouchEvent(motionEvent)) {
            LOG.i("onTouchEvent", "scroll!");
            onGesture(this.mScrollGestureFinder, cameraOptions);
        } else if (this.mTapGestureFinder.onTouchEvent(motionEvent)) {
            LOG.i("onTouchEvent", "tap!");
            onGesture(this.mTapGestureFinder, cameraOptions);
        }
        return true;
    }

    private void onGesture(GestureFinder gestureFinder, CameraOptions cameraOptions) {
        Gesture gesture = gestureFinder.getGesture();
        GestureAction gestureAction = this.mGestureMap.get(gesture);
        PointF[] points = gestureFinder.getPoints();
        switch (AnonymousClass7.$SwitchMap$com$otaliastudios$cameraview$gesture$GestureAction[gestureAction.ordinal()]) {
            case 1:
                takePictureSnapshot();
                break;
            case 2:
                takePicture();
                break;
            case 3:
                this.mCameraEngine.startAutoFocus(gesture, MeteringRegions.fromPoint(new Size(getWidth(), getHeight()), points[0]), points[0]);
                break;
            case 4:
                float zoomValue = this.mCameraEngine.getZoomValue();
                float fComputeValue = gestureFinder.computeValue(zoomValue, 0.0f, 1.0f);
                if (fComputeValue != zoomValue) {
                    this.mCameraEngine.setZoom(fComputeValue, points, true);
                }
                break;
            case 5:
                float exposureCorrectionValue = this.mCameraEngine.getExposureCorrectionValue();
                float exposureCorrectionMinValue = cameraOptions.getExposureCorrectionMinValue();
                float exposureCorrectionMaxValue = cameraOptions.getExposureCorrectionMaxValue();
                float fComputeValue2 = gestureFinder.computeValue(exposureCorrectionValue, exposureCorrectionMinValue, exposureCorrectionMaxValue);
                if (fComputeValue2 != exposureCorrectionValue) {
                    this.mCameraEngine.setExposureCorrection(fComputeValue2, new float[]{exposureCorrectionMinValue, exposureCorrectionMaxValue}, points, true);
                }
                break;
            case 6:
                if (getFilter() instanceof OneParameterFilter) {
                    OneParameterFilter oneParameterFilter = (OneParameterFilter) getFilter();
                    float parameter1 = oneParameterFilter.getParameter1();
                    float fComputeValue3 = gestureFinder.computeValue(parameter1, 0.0f, 1.0f);
                    if (fComputeValue3 != parameter1) {
                        oneParameterFilter.setParameter1(fComputeValue3);
                    }
                }
                break;
            case 7:
                if (getFilter() instanceof TwoParameterFilter) {
                    TwoParameterFilter twoParameterFilter = (TwoParameterFilter) getFilter();
                    float parameter2 = twoParameterFilter.getParameter2();
                    float fComputeValue4 = gestureFinder.computeValue(parameter2, 0.0f, 1.0f);
                    if (fComputeValue4 != parameter2) {
                        twoParameterFilter.setParameter2(fComputeValue4);
                    }
                }
                break;
        }
    }

    public void setRequestPermissions(boolean z) {
        this.mRequestPermissions = z;
    }

    public boolean isOpened() {
        return this.mCameraEngine.getState().isAtLeast(CameraState.ENGINE) && this.mCameraEngine.getTargetState().isAtLeast(CameraState.ENGINE);
    }

    private boolean isClosed() {
        return this.mCameraEngine.getState() == CameraState.OFF && !this.mCameraEngine.isChangingState();
    }

    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner == null) {
            clearLifecycleObserver();
            return;
        }
        clearLifecycleObserver();
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        this.mLifecycle = lifecycle;
        lifecycle.addObserver(this);
    }

    private void clearLifecycleObserver() {
        Lifecycle lifecycle = this.mLifecycle;
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
            this.mLifecycle = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void open() {
        if (this.mInEditor) {
            return;
        }
        CameraPreview cameraPreview = this.mCameraPreview;
        if (cameraPreview != null) {
            cameraPreview.onResume();
        }
        if (checkPermissions(getAudio())) {
            this.mOrientationHelper.enable();
            this.mCameraEngine.getAngles().setDisplayOffset(this.mOrientationHelper.getLastDisplayOffset());
            this.mCameraEngine.start();
        }
    }

    protected boolean checkPermissions(Audio audio) {
        checkPermissionsManifestOrThrow(audio);
        Context context = getContext();
        boolean z = audio == Audio.ON || audio == Audio.MONO || audio == Audio.STEREO;
        boolean z2 = context.checkSelfPermission("android.permission.CAMERA") != 0;
        boolean z3 = z && context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0;
        if (!z2 && !z3) {
            return true;
        }
        if (this.mRequestPermissions) {
            requestPermissions(z2, z3);
        }
        return false;
    }

    private void checkPermissionsManifestOrThrow(Audio audio) {
        if (audio == Audio.ON || audio == Audio.MONO || audio == Audio.STEREO) {
            try {
                for (String str : getContext().getPackageManager().getPackageInfo(getContext().getPackageName(), 4096).requestedPermissions) {
                    if (str.equals("android.permission.RECORD_AUDIO")) {
                        return;
                    }
                }
                throw new IllegalStateException(LOG.e("Permission error: when audio is enabled (Audio.ON) the RECORD_AUDIO permission should be added to the app manifest file."));
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void close() {
        if (this.mInEditor) {
            return;
        }
        this.mOrientationHelper.disable();
        this.mCameraEngine.stop(false);
        CameraPreview cameraPreview = this.mCameraPreview;
        if (cameraPreview != null) {
            cameraPreview.onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void destroy() {
        if (this.mInEditor) {
            return;
        }
        clearCameraListeners();
        clearFrameProcessors();
        this.mCameraEngine.destroy(true);
        CameraPreview cameraPreview = this.mCameraPreview;
        if (cameraPreview != null) {
            cameraPreview.onDestroy();
        }
    }

    public void setExperimental(boolean z) {
        this.mExperimental = z;
    }

    public void set(Control control) {
        if (control instanceof Audio) {
            setAudio((Audio) control);
            return;
        }
        if (control instanceof Facing) {
            setFacing((Facing) control);
            return;
        }
        if (control instanceof Flash) {
            setFlash((Flash) control);
            return;
        }
        if (control instanceof Grid) {
            setGrid((Grid) control);
            return;
        }
        if (control instanceof Hdr) {
            setHdr((Hdr) control);
            return;
        }
        if (control instanceof Mode) {
            setMode((Mode) control);
            return;
        }
        if (control instanceof WhiteBalance) {
            setWhiteBalance((WhiteBalance) control);
            return;
        }
        if (control instanceof VideoCodec) {
            setVideoCodec((VideoCodec) control);
            return;
        }
        if (control instanceof AudioCodec) {
            setAudioCodec((AudioCodec) control);
            return;
        }
        if (control instanceof Preview) {
            setPreview((Preview) control);
        } else if (control instanceof Engine) {
            setEngine((Engine) control);
        } else if (control instanceof PictureFormat) {
            setPictureFormat((PictureFormat) control);
        }
    }

    public <T extends Control> T get(Class<T> cls) {
        if (cls == Audio.class) {
            return getAudio();
        }
        if (cls == Facing.class) {
            return getFacing();
        }
        if (cls == Flash.class) {
            return getFlash();
        }
        if (cls == Grid.class) {
            return getGrid();
        }
        if (cls == Hdr.class) {
            return getHdr();
        }
        if (cls == Mode.class) {
            return getMode();
        }
        if (cls == WhiteBalance.class) {
            return getWhiteBalance();
        }
        if (cls == VideoCodec.class) {
            return getVideoCodec();
        }
        if (cls == AudioCodec.class) {
            return getAudioCodec();
        }
        if (cls == Preview.class) {
            return getPreview();
        }
        if (cls == Engine.class) {
            return getEngine();
        }
        if (cls == PictureFormat.class) {
            return getPictureFormat();
        }
        throw new IllegalArgumentException("Unknown control class: " + cls);
    }

    public void setPreview(Preview preview) {
        CameraPreview cameraPreview;
        if (preview != this.mPreview) {
            this.mPreview = preview;
            if (getWindowToken() == null && (cameraPreview = this.mCameraPreview) != null) {
                cameraPreview.onDestroy();
                this.mCameraPreview = null;
            }
        }
    }

    public Preview getPreview() {
        return this.mPreview;
    }

    public void setEngine(Engine engine) {
        if (isClosed()) {
            this.mEngine = engine;
            CameraEngine cameraEngine = this.mCameraEngine;
            doInstantiateEngine();
            CameraPreview cameraPreview = this.mCameraPreview;
            if (cameraPreview != null) {
                this.mCameraEngine.setPreview(cameraPreview);
            }
            setFacing(cameraEngine.getFacing());
            setFlash(cameraEngine.getFlash());
            setMode(cameraEngine.getMode());
            setWhiteBalance(cameraEngine.getWhiteBalance());
            setHdr(cameraEngine.getHdr());
            setAudio(cameraEngine.getAudio());
            setAudioBitRate(cameraEngine.getAudioBitRate());
            setAudioCodec(cameraEngine.getAudioCodec());
            setPictureSize(cameraEngine.getPictureSizeSelector());
            setPictureFormat(cameraEngine.getPictureFormat());
            setVideoSize(cameraEngine.getVideoSizeSelector());
            setVideoCodec(cameraEngine.getVideoCodec());
            setVideoMaxSize(cameraEngine.getVideoMaxSize());
            setVideoMaxDuration(cameraEngine.getVideoMaxDuration());
            setVideoBitRate(cameraEngine.getVideoBitRate());
            setAutoFocusResetDelay(cameraEngine.getAutoFocusResetDelay());
            setPreviewFrameRate(cameraEngine.getPreviewFrameRate());
            setPreviewFrameRateExact(cameraEngine.getPreviewFrameRateExact());
            setSnapshotMaxWidth(cameraEngine.getSnapshotMaxWidth());
            setSnapshotMaxHeight(cameraEngine.getSnapshotMaxHeight());
            setFrameProcessingMaxWidth(cameraEngine.getFrameProcessingMaxWidth());
            setFrameProcessingMaxHeight(cameraEngine.getFrameProcessingMaxHeight());
            setFrameProcessingFormat(0);
            setFrameProcessingPoolSize(cameraEngine.getFrameProcessingPoolSize());
            this.mCameraEngine.setHasFrameProcessors(!this.mFrameProcessors.isEmpty());
        }
    }

    public Engine getEngine() {
        return this.mEngine;
    }

    public CameraOptions getCameraOptions() {
        return this.mCameraEngine.getCameraOptions();
    }

    public void setExposureCorrection(float f) {
        CameraOptions cameraOptions = getCameraOptions();
        if (cameraOptions != null) {
            float exposureCorrectionMinValue = cameraOptions.getExposureCorrectionMinValue();
            float exposureCorrectionMaxValue = cameraOptions.getExposureCorrectionMaxValue();
            if (f < exposureCorrectionMinValue) {
                f = exposureCorrectionMinValue;
            }
            if (f > exposureCorrectionMaxValue) {
                f = exposureCorrectionMaxValue;
            }
            this.mCameraEngine.setExposureCorrection(f, new float[]{exposureCorrectionMinValue, exposureCorrectionMaxValue}, null, false);
        }
    }

    public float getExposureCorrection() {
        return this.mCameraEngine.getExposureCorrectionValue();
    }

    public void setZoom(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.mCameraEngine.setZoom(f, null, false);
    }

    public float getZoom() {
        return this.mCameraEngine.getZoomValue();
    }

    public void setGrid(Grid grid) {
        this.mGridLinesLayout.setGridMode(grid);
    }

    public Grid getGrid() {
        return this.mGridLinesLayout.getGridMode();
    }

    public void setGridColor(int i) {
        this.mGridLinesLayout.setGridColor(i);
    }

    public int getGridColor() {
        return this.mGridLinesLayout.getGridColor();
    }

    public void setHdr(Hdr hdr) {
        this.mCameraEngine.setHdr(hdr);
    }

    public Hdr getHdr() {
        return this.mCameraEngine.getHdr();
    }

    public void setLocation(double d, double d2) {
        Location location = new Location(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN);
        location.setTime(System.currentTimeMillis());
        location.setAltitude(0.0d);
        location.setLatitude(d);
        location.setLongitude(d2);
        this.mCameraEngine.setLocation(location);
    }

    public void setLocation(Location location) {
        this.mCameraEngine.setLocation(location);
    }

    public Location getLocation() {
        return this.mCameraEngine.getLocation();
    }

    public void setWhiteBalance(WhiteBalance whiteBalance) {
        this.mCameraEngine.setWhiteBalance(whiteBalance);
    }

    public WhiteBalance getWhiteBalance() {
        return this.mCameraEngine.getWhiteBalance();
    }

    public void setFacing(Facing facing) {
        this.mCameraEngine.setFacing(facing);
    }

    public Facing getFacing() {
        return this.mCameraEngine.getFacing();
    }

    /* JADX INFO: renamed from: com.otaliastudios.cameraview.CameraView$7, reason: invalid class name */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$otaliastudios$cameraview$controls$Facing;
        static final /* synthetic */ int[] $SwitchMap$com$otaliastudios$cameraview$controls$Preview;
        static final /* synthetic */ int[] $SwitchMap$com$otaliastudios$cameraview$gesture$Gesture;
        static final /* synthetic */ int[] $SwitchMap$com$otaliastudios$cameraview$gesture$GestureAction;

        static {
            int[] iArr = new int[Facing.values().length];
            $SwitchMap$com$otaliastudios$cameraview$controls$Facing = iArr;
            try {
                iArr[Facing.BACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$controls$Facing[Facing.FRONT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[GestureAction.values().length];
            $SwitchMap$com$otaliastudios$cameraview$gesture$GestureAction = iArr2;
            try {
                iArr2[GestureAction.TAKE_PICTURE_SNAPSHOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$GestureAction[GestureAction.TAKE_PICTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$GestureAction[GestureAction.AUTO_FOCUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$GestureAction[GestureAction.ZOOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$GestureAction[GestureAction.EXPOSURE_CORRECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$GestureAction[GestureAction.FILTER_CONTROL_1.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$GestureAction[GestureAction.FILTER_CONTROL_2.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr3 = new int[Gesture.values().length];
            $SwitchMap$com$otaliastudios$cameraview$gesture$Gesture = iArr3;
            try {
                iArr3[Gesture.PINCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$Gesture[Gesture.TAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$Gesture[Gesture.LONG_TAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$Gesture[Gesture.SCROLL_HORIZONTAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$gesture$Gesture[Gesture.SCROLL_VERTICAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            int[] iArr4 = new int[Preview.values().length];
            $SwitchMap$com$otaliastudios$cameraview$controls$Preview = iArr4;
            try {
                iArr4[Preview.SURFACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$controls$Preview[Preview.TEXTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$controls$Preview[Preview.GL_SURFACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public Facing toggleFacing() {
        int i = AnonymousClass7.$SwitchMap$com$otaliastudios$cameraview$controls$Facing[this.mCameraEngine.getFacing().ordinal()];
        if (i == 1) {
            setFacing(Facing.FRONT);
        } else if (i == 2) {
            setFacing(Facing.BACK);
        }
        return this.mCameraEngine.getFacing();
    }

    public void setFlash(Flash flash) {
        this.mCameraEngine.setFlash(flash);
    }

    public Flash getFlash() {
        return this.mCameraEngine.getFlash();
    }

    public void setAudio(Audio audio) {
        if (audio == getAudio() || isClosed()) {
            this.mCameraEngine.setAudio(audio);
        } else if (checkPermissions(audio)) {
            this.mCameraEngine.setAudio(audio);
        } else {
            close();
        }
    }

    public Audio getAudio() {
        return this.mCameraEngine.getAudio();
    }

    public void setAutoFocusMarker(AutoFocusMarker autoFocusMarker) {
        this.mAutoFocusMarker = autoFocusMarker;
        this.mMarkerLayout.onMarker(1, autoFocusMarker);
    }

    public void setAutoFocusResetDelay(long j) {
        this.mCameraEngine.setAutoFocusResetDelay(j);
    }

    public long getAutoFocusResetDelay() {
        return this.mCameraEngine.getAutoFocusResetDelay();
    }

    public void startAutoFocus(float f, float f2) {
        if (f < 0.0f || f > getWidth()) {
            throw new IllegalArgumentException("x should be >= 0 and <= getWidth()");
        }
        if (f2 < 0.0f || f2 > getHeight()) {
            throw new IllegalArgumentException("y should be >= 0 and <= getHeight()");
        }
        Size size = new Size(getWidth(), getHeight());
        PointF pointF = new PointF(f, f2);
        this.mCameraEngine.startAutoFocus(null, MeteringRegions.fromPoint(size, pointF), pointF);
    }

    public void startAutoFocus(RectF rectF) {
        if (!new RectF(0.0f, 0.0f, getWidth(), getHeight()).contains(rectF)) {
            throw new IllegalArgumentException("Region is out of view bounds! " + rectF);
        }
        this.mCameraEngine.startAutoFocus(null, MeteringRegions.fromArea(new Size(getWidth(), getHeight()), rectF), new PointF(rectF.centerX(), rectF.centerY()));
    }

    public void setPreviewStreamSize(SizeSelector sizeSelector) {
        this.mCameraEngine.setPreviewStreamSizeSelector(sizeSelector);
    }

    public void setMode(Mode mode) {
        this.mCameraEngine.setMode(mode);
    }

    public Mode getMode() {
        return this.mCameraEngine.getMode();
    }

    public void setPictureSize(SizeSelector sizeSelector) {
        this.mCameraEngine.setPictureSizeSelector(sizeSelector);
    }

    public void setPictureMetering(boolean z) {
        this.mCameraEngine.setPictureMetering(z);
    }

    public boolean getPictureMetering() {
        return this.mCameraEngine.getPictureMetering();
    }

    public void setPictureSnapshotMetering(boolean z) {
        this.mCameraEngine.setPictureSnapshotMetering(z);
    }

    public boolean getPictureSnapshotMetering() {
        return this.mCameraEngine.getPictureSnapshotMetering();
    }

    public void setPictureFormat(PictureFormat pictureFormat) {
        this.mCameraEngine.setPictureFormat(pictureFormat);
    }

    public PictureFormat getPictureFormat() {
        return this.mCameraEngine.getPictureFormat();
    }

    public void setVideoSize(SizeSelector sizeSelector) {
        this.mCameraEngine.setVideoSizeSelector(sizeSelector);
    }

    public void setVideoBitRate(int i) {
        this.mCameraEngine.setVideoBitRate(i);
    }

    public int getVideoBitRate() {
        return this.mCameraEngine.getVideoBitRate();
    }

    public void setPreviewFrameRateExact(boolean z) {
        this.mCameraEngine.setPreviewFrameRateExact(z);
    }

    public boolean getPreviewFrameRateExact() {
        return this.mCameraEngine.getPreviewFrameRateExact();
    }

    public void setPreviewFrameRate(float f) {
        this.mCameraEngine.setPreviewFrameRate(f);
    }

    public float getPreviewFrameRate() {
        return this.mCameraEngine.getPreviewFrameRate();
    }

    public void setAudioBitRate(int i) {
        this.mCameraEngine.setAudioBitRate(i);
    }

    public int getAudioBitRate() {
        return this.mCameraEngine.getAudioBitRate();
    }

    public void setAudioCodec(AudioCodec audioCodec) {
        this.mCameraEngine.setAudioCodec(audioCodec);
    }

    public AudioCodec getAudioCodec() {
        return this.mCameraEngine.getAudioCodec();
    }

    public void addCameraListener(CameraListener cameraListener) {
        this.mListeners.add(cameraListener);
    }

    public void removeCameraListener(CameraListener cameraListener) {
        this.mListeners.remove(cameraListener);
    }

    public void clearCameraListeners() {
        this.mListeners.clear();
    }

    public void takePicture() {
        this.mCameraEngine.takePicture(new PictureResult.Stub());
    }

    public void takePictureSnapshot() {
        this.mCameraEngine.takePictureSnapshot(new PictureResult.Stub());
    }

    public void takeVideo(File file) {
        takeVideo(file, (FileDescriptor) null);
    }

    public void takeVideo(FileDescriptor fileDescriptor) {
        takeVideo((File) null, fileDescriptor);
    }

    private void takeVideo(File file, FileDescriptor fileDescriptor) {
        VideoResult.Stub stub = new VideoResult.Stub();
        if (file != null) {
            this.mCameraEngine.takeVideo(stub, file, null);
        } else if (fileDescriptor != null) {
            this.mCameraEngine.takeVideo(stub, null, fileDescriptor);
        } else {
            throw new IllegalStateException("file and fileDescriptor are both null.");
        }
        this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.1
            @Override // java.lang.Runnable
            public void run() {
                CameraView cameraView = CameraView.this;
                cameraView.mKeepScreenOn = cameraView.getKeepScreenOn();
                if (CameraView.this.mKeepScreenOn) {
                    return;
                }
                CameraView.this.setKeepScreenOn(true);
            }
        });
    }

    public void takeVideoSnapshot(File file) {
        this.mCameraEngine.takeVideoSnapshot(new VideoResult.Stub(), file);
        this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.2
            @Override // java.lang.Runnable
            public void run() {
                CameraView cameraView = CameraView.this;
                cameraView.mKeepScreenOn = cameraView.getKeepScreenOn();
                if (CameraView.this.mKeepScreenOn) {
                    return;
                }
                CameraView.this.setKeepScreenOn(true);
            }
        });
    }

    public void takeVideo(File file, int i) {
        takeVideo(file, null, i);
    }

    public void takeVideo(FileDescriptor fileDescriptor, int i) {
        takeVideo(null, fileDescriptor, i);
    }

    private void takeVideo(File file, FileDescriptor fileDescriptor, int i) {
        final int videoMaxDuration = getVideoMaxDuration();
        addCameraListener(new CameraListener() { // from class: com.otaliastudios.cameraview.CameraView.3
            @Override // com.otaliastudios.cameraview.CameraListener
            public void onVideoTaken(VideoResult videoResult) {
                CameraView.this.setVideoMaxDuration(videoMaxDuration);
                CameraView.this.removeCameraListener(this);
            }

            @Override // com.otaliastudios.cameraview.CameraListener
            public void onCameraError(CameraException cameraException) {
                super.onCameraError(cameraException);
                if (cameraException.getReason() == 5) {
                    CameraView.this.setVideoMaxDuration(videoMaxDuration);
                    CameraView.this.removeCameraListener(this);
                }
            }
        });
        setVideoMaxDuration(i);
        takeVideo(file, fileDescriptor);
    }

    public void takeVideoSnapshot(File file, int i) {
        final int videoMaxDuration = getVideoMaxDuration();
        addCameraListener(new CameraListener() { // from class: com.otaliastudios.cameraview.CameraView.4
            @Override // com.otaliastudios.cameraview.CameraListener
            public void onVideoTaken(VideoResult videoResult) {
                CameraView.this.setVideoMaxDuration(videoMaxDuration);
                CameraView.this.removeCameraListener(this);
            }

            @Override // com.otaliastudios.cameraview.CameraListener
            public void onCameraError(CameraException cameraException) {
                super.onCameraError(cameraException);
                if (cameraException.getReason() == 5) {
                    CameraView.this.setVideoMaxDuration(videoMaxDuration);
                    CameraView.this.removeCameraListener(this);
                }
            }
        });
        setVideoMaxDuration(i);
        takeVideoSnapshot(file);
    }

    public void stopVideo() {
        this.mCameraEngine.stopVideo();
        this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.5
            @Override // java.lang.Runnable
            public void run() {
                if (CameraView.this.getKeepScreenOn() != CameraView.this.mKeepScreenOn) {
                    CameraView cameraView = CameraView.this;
                    cameraView.setKeepScreenOn(cameraView.mKeepScreenOn);
                }
            }
        });
    }

    public void setSnapshotMaxWidth(int i) {
        this.mCameraEngine.setSnapshotMaxWidth(i);
    }

    public void setSnapshotMaxHeight(int i) {
        this.mCameraEngine.setSnapshotMaxHeight(i);
    }

    public int getSnapshotMaxWidth() {
        return this.mCameraEngine.getSnapshotMaxWidth();
    }

    public int getSnapshotMaxHeight() {
        return this.mCameraEngine.getSnapshotMaxHeight();
    }

    public Size getSnapshotSize() {
        Size size = null;
        if (getWidth() != 0 && getHeight() != 0) {
            Size uncroppedSnapshotSize = this.mCameraEngine.getUncroppedSnapshotSize(Reference.VIEW);
            if (uncroppedSnapshotSize == null) {
                return null;
            }
            Rect rectComputeCrop = CropHelper.computeCrop(uncroppedSnapshotSize, AspectRatio.of(getWidth(), getHeight()));
            size = new Size(rectComputeCrop.width(), rectComputeCrop.height());
            if (this.mCameraEngine.getAngles().flip(Reference.VIEW, Reference.OUTPUT)) {
                return size.flip();
            }
        }
        return size;
    }

    public Size getPictureSize() {
        return this.mCameraEngine.getPictureSize(Reference.OUTPUT);
    }

    public Size getVideoSize() {
        return this.mCameraEngine.getVideoSize(Reference.OUTPUT);
    }

    private void requestPermissions(boolean z, boolean z2) {
        Activity activity = null;
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add("android.permission.CAMERA");
        }
        if (z2) {
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        if (activity != null) {
            activity.requestPermissions((String[]) arrayList.toArray(new String[0]), 16);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playSound(int i) {
        if (this.mPlaySounds) {
            if (this.mSound == null) {
                this.mSound = new MediaActionSound();
            }
            this.mSound.play(i);
        }
    }

    public void setPlaySounds(boolean z) {
        this.mPlaySounds = z;
        this.mCameraEngine.setPlaySounds(z);
    }

    public boolean getPlaySounds() {
        return this.mPlaySounds;
    }

    public void setUseDeviceOrientation(boolean z) {
        this.mUseDeviceOrientation = z;
    }

    public boolean getUseDeviceOrientation() {
        return this.mUseDeviceOrientation;
    }

    public void setVideoCodec(VideoCodec videoCodec) {
        this.mCameraEngine.setVideoCodec(videoCodec);
    }

    public VideoCodec getVideoCodec() {
        return this.mCameraEngine.getVideoCodec();
    }

    public void setVideoMaxSize(long j) {
        this.mCameraEngine.setVideoMaxSize(j);
    }

    public long getVideoMaxSize() {
        return this.mCameraEngine.getVideoMaxSize();
    }

    public void setVideoMaxDuration(int i) {
        this.mCameraEngine.setVideoMaxDuration(i);
    }

    public int getVideoMaxDuration() {
        return this.mCameraEngine.getVideoMaxDuration();
    }

    public boolean isTakingVideo() {
        return this.mCameraEngine.isTakingVideo();
    }

    public boolean isTakingPicture() {
        return this.mCameraEngine.isTakingPicture();
    }

    public void setDrawHardwareOverlays(boolean z) {
        this.mOverlayLayout.setHardwareCanvasEnabled(z);
    }

    public boolean getDrawHardwareOverlays() {
        return this.mOverlayLayout.getHardwareCanvasEnabled();
    }

    class CameraCallbacks implements CameraEngine.Callback, OrientationHelper.Callback, GestureFinder.Controller {
        private final CameraLogger LOG;
        private final String TAG;

        CameraCallbacks() {
            String simpleName = CameraCallbacks.class.getSimpleName();
            this.TAG = simpleName;
            this.LOG = CameraLogger.create(simpleName);
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback, com.otaliastudios.cameraview.gesture.GestureFinder.Controller
        public Context getContext() {
            return CameraView.this.getContext();
        }

        @Override // com.otaliastudios.cameraview.gesture.GestureFinder.Controller
        public int getWidth() {
            return CameraView.this.getWidth();
        }

        @Override // com.otaliastudios.cameraview.gesture.GestureFinder.Controller
        public int getHeight() {
            return CameraView.this.getHeight();
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnCameraOpened(final CameraOptions cameraOptions) {
            this.LOG.i("dispatchOnCameraOpened", cameraOptions);
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onCameraOpened(cameraOptions);
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnCameraClosed() {
            this.LOG.i("dispatchOnCameraClosed");
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onCameraClosed();
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void onCameraPreviewStreamSizeChanged() {
            Size previewStreamSize = CameraView.this.mCameraEngine.getPreviewStreamSize(Reference.VIEW);
            if (previewStreamSize != null) {
                if (previewStreamSize.equals(CameraView.this.mLastPreviewStreamSize)) {
                    this.LOG.i("onCameraPreviewStreamSizeChanged:", "swallowing because the preview size has not changed.", previewStreamSize);
                    return;
                } else {
                    this.LOG.i("onCameraPreviewStreamSizeChanged: posting a requestLayout call.", "Preview stream size:", previewStreamSize);
                    CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.3
                        @Override // java.lang.Runnable
                        public void run() {
                            CameraView.this.requestLayout();
                        }
                    });
                    return;
                }
            }
            throw new RuntimeException("Preview stream size should not be null here.");
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnPictureShutter(boolean z) {
            if (z && CameraView.this.mPlaySounds) {
                CameraView.this.playSound(0);
            }
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.4
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onPictureShutter();
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnPictureTaken(final PictureResult.Stub stub) {
            this.LOG.i("dispatchOnPictureTaken", stub);
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.5
                @Override // java.lang.Runnable
                public void run() {
                    PictureResult pictureResult = new PictureResult(stub);
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onPictureTaken(pictureResult);
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnVideoTaken(final VideoResult.Stub stub) {
            this.LOG.i("dispatchOnVideoTaken", stub);
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.6
                @Override // java.lang.Runnable
                public void run() {
                    VideoResult videoResult = new VideoResult(stub);
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onVideoTaken(videoResult);
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnFocusStart(final Gesture gesture, final PointF pointF) {
            this.LOG.i("dispatchOnFocusStart", gesture, pointF);
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.7
                @Override // java.lang.Runnable
                public void run() {
                    CameraView.this.mMarkerLayout.onEvent(1, new PointF[]{pointF});
                    if (CameraView.this.mAutoFocusMarker != null) {
                        CameraView.this.mAutoFocusMarker.onAutoFocusStart(gesture != null ? AutoFocusTrigger.GESTURE : AutoFocusTrigger.METHOD, pointF);
                    }
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onAutoFocusStart(pointF);
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnFocusEnd(final Gesture gesture, final boolean z, final PointF pointF) {
            this.LOG.i("dispatchOnFocusEnd", gesture, Boolean.valueOf(z), pointF);
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.8
                @Override // java.lang.Runnable
                public void run() {
                    if (z && CameraView.this.mPlaySounds) {
                        CameraView.this.playSound(1);
                    }
                    if (CameraView.this.mAutoFocusMarker != null) {
                        CameraView.this.mAutoFocusMarker.onAutoFocusEnd(gesture != null ? AutoFocusTrigger.GESTURE : AutoFocusTrigger.METHOD, z, pointF);
                    }
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onAutoFocusEnd(z, pointF);
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.internal.OrientationHelper.Callback
        public void onDeviceOrientationChanged(int i) {
            this.LOG.i("onDeviceOrientationChanged", Integer.valueOf(i));
            int lastDisplayOffset = CameraView.this.mOrientationHelper.getLastDisplayOffset();
            if (!CameraView.this.mUseDeviceOrientation) {
                CameraView.this.mCameraEngine.getAngles().setDeviceOrientation((360 - lastDisplayOffset) % 360);
            } else {
                CameraView.this.mCameraEngine.getAngles().setDeviceOrientation(i);
            }
            final int i2 = (i + lastDisplayOffset) % 360;
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.9
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onOrientationChanged(i2);
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.internal.OrientationHelper.Callback
        public void onDisplayOffsetChanged() {
            if (CameraView.this.isOpened()) {
                this.LOG.w("onDisplayOffsetChanged", "restarting the camera.");
                CameraView.this.close();
                CameraView.this.open();
            }
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnZoomChanged(final float f, final PointF[] pointFArr) {
            this.LOG.i("dispatchOnZoomChanged", Float.valueOf(f));
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.10
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onZoomChanged(f, new float[]{0.0f, 1.0f}, pointFArr);
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnExposureCorrectionChanged(final float f, final float[] fArr, final PointF[] pointFArr) {
            this.LOG.i("dispatchOnExposureCorrectionChanged", Float.valueOf(f));
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.11
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onExposureCorrectionChanged(f, fArr, pointFArr);
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchFrame(final Frame frame) {
            this.LOG.v("dispatchFrame:", Long.valueOf(frame.getTime()), "processors:", Integer.valueOf(CameraView.this.mFrameProcessors.size()));
            if (!CameraView.this.mFrameProcessors.isEmpty()) {
                CameraView.this.mFrameProcessingExecutor.execute(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.12
                    @Override // java.lang.Runnable
                    public void run() {
                        CameraCallbacks.this.LOG.v("dispatchFrame: executing. Passing", Long.valueOf(frame.getTime()), "to processors.");
                        Iterator<FrameProcessor> it2 = CameraView.this.mFrameProcessors.iterator();
                        while (it2.hasNext()) {
                            try {
                                it2.next().process(frame);
                            } catch (Exception e) {
                                CameraCallbacks.this.LOG.w("Frame processor crashed:", e);
                            }
                        }
                        frame.release();
                    }
                });
            } else {
                frame.release();
            }
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchError(final CameraException cameraException) {
            this.LOG.i("dispatchError", cameraException);
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.13
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onCameraError(cameraException);
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnVideoRecordingStart() {
            this.LOG.i("dispatchOnVideoRecordingStart");
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.14
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onVideoRecordingStart();
                    }
                }
            });
        }

        @Override // com.otaliastudios.cameraview.engine.CameraEngine.Callback
        public void dispatchOnVideoRecordingEnd() {
            this.LOG.i("dispatchOnVideoRecordingEnd");
            CameraView.this.mUiHandler.post(new Runnable() { // from class: com.otaliastudios.cameraview.CameraView.CameraCallbacks.15
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<CameraListener> it2 = CameraView.this.mListeners.iterator();
                    while (it2.hasNext()) {
                        it2.next().onVideoRecordingEnd();
                    }
                }
            });
        }
    }

    public void addFrameProcessor(FrameProcessor frameProcessor) {
        if (frameProcessor != null) {
            this.mFrameProcessors.add(frameProcessor);
            if (this.mFrameProcessors.size() == 1) {
                this.mCameraEngine.setHasFrameProcessors(true);
            }
        }
    }

    public void removeFrameProcessor(FrameProcessor frameProcessor) {
        if (frameProcessor != null) {
            this.mFrameProcessors.remove(frameProcessor);
            if (this.mFrameProcessors.size() == 0) {
                this.mCameraEngine.setHasFrameProcessors(false);
            }
        }
    }

    public void clearFrameProcessors() {
        boolean z = this.mFrameProcessors.size() > 0;
        this.mFrameProcessors.clear();
        if (z) {
            this.mCameraEngine.setHasFrameProcessors(false);
        }
    }

    public void setFrameProcessingMaxWidth(int i) {
        this.mCameraEngine.setFrameProcessingMaxWidth(i);
    }

    public void setFrameProcessingMaxHeight(int i) {
        this.mCameraEngine.setFrameProcessingMaxHeight(i);
    }

    public int getFrameProcessingMaxWidth() {
        return this.mCameraEngine.getFrameProcessingMaxWidth();
    }

    public int getFrameProcessingMaxHeight() {
        return this.mCameraEngine.getFrameProcessingMaxHeight();
    }

    public void setFrameProcessingFormat(int i) {
        this.mCameraEngine.setFrameProcessingFormat(i);
    }

    public int getFrameProcessingFormat() {
        return this.mCameraEngine.getFrameProcessingFormat();
    }

    public void setFrameProcessingPoolSize(int i) {
        this.mCameraEngine.setFrameProcessingPoolSize(i);
    }

    public int getFrameProcessingPoolSize() {
        return this.mCameraEngine.getFrameProcessingPoolSize();
    }

    public void setFrameProcessingExecutors(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("Need at least 1 executor, got " + i);
        }
        this.mFrameProcessingExecutors = i;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i, i, 4L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.otaliastudios.cameraview.CameraView.6
            private final AtomicInteger mCount = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "FrameExecutor #" + this.mCount.getAndIncrement());
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.mFrameProcessingExecutor = threadPoolExecutor;
    }

    public int getFrameProcessingExecutors() {
        return this.mFrameProcessingExecutors;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        if (!this.mInEditor && this.mOverlayLayout.isOverlay(attributeSet)) {
            return this.mOverlayLayout.generateLayoutParams(attributeSet);
        }
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!this.mInEditor && this.mOverlayLayout.isOverlay(layoutParams)) {
            this.mOverlayLayout.addView(view, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!this.mInEditor && layoutParams != null && this.mOverlayLayout.isOverlay(layoutParams)) {
            this.mOverlayLayout.removeView(view);
        } else {
            super.removeView(view);
        }
    }

    public void setFilter(Filter filter) {
        Object obj = this.mCameraPreview;
        if (obj == null) {
            this.mPendingFilter = filter;
            return;
        }
        boolean z = obj instanceof FilterCameraPreview;
        if (!(filter instanceof NoFilter) && !z) {
            throw new RuntimeException("Filters are only supported by the GL_SURFACE preview. Current preview:" + this.mPreview);
        }
        if (z) {
            ((FilterCameraPreview) obj).setFilter(filter);
        }
    }

    public Filter getFilter() {
        Object obj = this.mCameraPreview;
        if (obj == null) {
            return this.mPendingFilter;
        }
        if (obj instanceof FilterCameraPreview) {
            return ((FilterCameraPreview) obj).getCurrentFilter();
        }
        throw new RuntimeException("Filters are only supported by the GL_SURFACE preview. Current:" + this.mPreview);
    }
}
