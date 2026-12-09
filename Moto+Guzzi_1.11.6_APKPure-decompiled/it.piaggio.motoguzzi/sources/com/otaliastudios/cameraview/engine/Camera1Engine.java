package com.otaliastudios.cameraview.engine;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.location.Location;
import android.view.SurfaceHolder;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.otaliastudios.cameraview.CameraException;
import com.otaliastudios.cameraview.CameraOptions;
import com.otaliastudios.cameraview.PictureResult;
import com.otaliastudios.cameraview.VideoResult;
import com.otaliastudios.cameraview.controls.Facing;
import com.otaliastudios.cameraview.controls.Flash;
import com.otaliastudios.cameraview.controls.Hdr;
import com.otaliastudios.cameraview.controls.Mode;
import com.otaliastudios.cameraview.controls.PictureFormat;
import com.otaliastudios.cameraview.controls.WhiteBalance;
import com.otaliastudios.cameraview.engine.mappers.Camera1Mapper;
import com.otaliastudios.cameraview.engine.metering.Camera1MeteringTransform;
import com.otaliastudios.cameraview.engine.offset.Axis;
import com.otaliastudios.cameraview.engine.offset.Reference;
import com.otaliastudios.cameraview.engine.options.Camera1Options;
import com.otaliastudios.cameraview.engine.orchestrator.CameraState;
import com.otaliastudios.cameraview.frame.ByteBufferFrameManager;
import com.otaliastudios.cameraview.frame.Frame;
import com.otaliastudios.cameraview.frame.FrameManager;
import com.otaliastudios.cameraview.gesture.Gesture;
import com.otaliastudios.cameraview.internal.CropHelper;
import com.otaliastudios.cameraview.metering.MeteringRegions;
import com.otaliastudios.cameraview.picture.Full1PictureRecorder;
import com.otaliastudios.cameraview.picture.Snapshot1PictureRecorder;
import com.otaliastudios.cameraview.picture.SnapshotGlPictureRecorder;
import com.otaliastudios.cameraview.preview.RendererCameraPreview;
import com.otaliastudios.cameraview.size.AspectRatio;
import com.otaliastudios.cameraview.size.Size;
import com.otaliastudios.cameraview.video.Full1VideoRecorder;
import com.otaliastudios.cameraview.video.SnapshotVideoRecorder;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlinx.coroutines.DebugKt;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: loaded from: classes4.dex */
public class Camera1Engine extends CameraBaseEngine implements Camera.PreviewCallback, Camera.ErrorCallback, ByteBufferFrameManager.BufferCallback {
    static final int AUTOFOCUS_END_DELAY_MILLIS = 2500;
    private static final String JOB_FOCUS_END = "focus end";
    private static final String JOB_FOCUS_RESET = "focus reset";
    private static final int PREVIEW_FORMAT = 17;
    private Camera mCamera;
    int mCameraId;
    private final Camera1Mapper mMapper;

    public Camera1Engine(CameraEngine.Callback callback) {
        super(callback);
        this.mMapper = Camera1Mapper.get();
    }

    @Override // android.hardware.Camera.ErrorCallback
    public void onError(int i, Camera camera) {
        RuntimeException runtimeException = new RuntimeException(LOG.e("Internal Camera1 error.", Integer.valueOf(i)));
        int i2 = 3;
        if (i != 1 && i != 2 && i != 100) {
            i2 = 0;
        }
        throw new CameraException(runtimeException, i2);
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine
    protected List<Size> getPreviewStreamAvailableSizes() {
        try {
            List<Camera.Size> supportedPreviewSizes = this.mCamera.getParameters().getSupportedPreviewSizes();
            ArrayList arrayList = new ArrayList(supportedPreviewSizes.size());
            for (Camera.Size size : supportedPreviewSizes) {
                Size size2 = new Size(size.width, size.height);
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
            LOG.i("getPreviewStreamAvailableSizes:", arrayList);
            return arrayList;
        } catch (Exception e) {
            LOG.e("getPreviewStreamAvailableSizes:", "Failed to compute preview size. Camera params is empty");
            throw new CameraException(e, 2);
        }
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine
    protected List<Size> getFrameProcessingAvailableSizes() {
        return Collections.singletonList(this.mPreviewStreamSize);
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine
    protected void onPreviewStreamSizeChanged() {
        restartPreview();
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    protected boolean collectCameraInfo(Facing facing) {
        int iMapFacing = this.mMapper.mapFacing(facing);
        LOG.i("collectCameraInfo", "Facing:", facing, "Internal:", Integer.valueOf(iMapFacing), "Cameras:", Integer.valueOf(Camera.getNumberOfCameras()));
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i = 0; i < numberOfCameras; i++) {
            Camera.getCameraInfo(i, cameraInfo);
            if (cameraInfo.facing == iMapFacing) {
                getAngles().setSensorOffset(facing, cameraInfo.orientation);
                this.mCameraId = i;
                return true;
            }
        }
        return false;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    protected Task<CameraOptions> onStartEngine() {
        try {
            Camera cameraOpen = Camera.open(this.mCameraId);
            this.mCamera = cameraOpen;
            if (cameraOpen == null) {
                LOG.e("onStartEngine:", "Failed to connect. Camera is null, maybe in use by another app or already released?");
                throw new CameraException(1);
            }
            cameraOpen.setErrorCallback(this);
            LOG.i("onStartEngine:", "Applying default parameters.");
            try {
                Camera.Parameters parameters = this.mCamera.getParameters();
                this.mCameraOptions = new Camera1Options(parameters, this.mCameraId, getAngles().flip(Reference.SENSOR, Reference.VIEW));
                applyAllParameters(parameters);
                this.mCamera.setParameters(parameters);
                try {
                    this.mCamera.setDisplayOrientation(getAngles().offset(Reference.SENSOR, Reference.VIEW, Axis.ABSOLUTE));
                    LOG.i("onStartEngine:", "Ended");
                    return Tasks.forResult(this.mCameraOptions);
                } catch (Exception unused) {
                    LOG.e("onStartEngine:", "Failed to connect. Can't set display orientation, maybe preview already exists?");
                    throw new CameraException(1);
                }
            } catch (Exception e) {
                LOG.e("onStartEngine:", "Failed to connect. Problem with camera params");
                throw new CameraException(e, 1);
            }
        } catch (Exception e2) {
            LOG.e("onStartEngine:", "Failed to connect. Maybe in use by another app?");
            throw new CameraException(e2, 1);
        }
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    protected Task<Void> onStartBind() {
        LOG.i("onStartBind:", "Started");
        try {
            if (this.mPreview.getOutputClass() == SurfaceHolder.class) {
                this.mCamera.setPreviewDisplay((SurfaceHolder) this.mPreview.getOutput());
            } else if (this.mPreview.getOutputClass() == SurfaceTexture.class) {
                this.mCamera.setPreviewTexture((SurfaceTexture) this.mPreview.getOutput());
            } else {
                throw new RuntimeException("Unknown CameraPreview output class.");
            }
            this.mCaptureSize = computeCaptureSize();
            this.mPreviewStreamSize = computePreviewStreamSize();
            LOG.i("onStartBind:", "Returning");
            return Tasks.forResult(null);
        } catch (IOException e) {
            LOG.e("onStartBind:", "Failed to bind.", e);
            throw new CameraException(e, 2);
        }
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    protected Task<Void> onStartPreview() {
        LOG.i("onStartPreview", "Dispatching onCameraPreviewStreamSizeChanged.");
        getCallback().onCameraPreviewStreamSizeChanged();
        Size previewStreamSize = getPreviewStreamSize(Reference.VIEW);
        if (previewStreamSize == null) {
            throw new IllegalStateException("previewStreamSize should not be null at this point.");
        }
        this.mPreview.setStreamSize(previewStreamSize.getWidth(), previewStreamSize.getHeight());
        this.mPreview.setDrawRotation(0);
        try {
            Camera.Parameters parameters = this.mCamera.getParameters();
            parameters.setPreviewFormat(17);
            parameters.setPreviewSize(this.mPreviewStreamSize.getWidth(), this.mPreviewStreamSize.getHeight());
            if (getMode() == Mode.PICTURE) {
                parameters.setPictureSize(this.mCaptureSize.getWidth(), this.mCaptureSize.getHeight());
            } else {
                Size sizeComputeCaptureSize = computeCaptureSize(Mode.PICTURE);
                parameters.setPictureSize(sizeComputeCaptureSize.getWidth(), sizeComputeCaptureSize.getHeight());
            }
            try {
                this.mCamera.setParameters(parameters);
                this.mCamera.setPreviewCallbackWithBuffer(null);
                this.mCamera.setPreviewCallbackWithBuffer(this);
                getFrameManager().setUp(17, this.mPreviewStreamSize, getAngles());
                LOG.i("onStartPreview", "Starting preview with startPreview().");
                try {
                    this.mCamera.startPreview();
                    LOG.i("onStartPreview", "Started preview.");
                    return Tasks.forResult(null);
                } catch (Exception e) {
                    LOG.e("onStartPreview", "Failed to start preview.", e);
                    throw new CameraException(e, 2);
                }
            } catch (Exception e2) {
                LOG.e("onStartPreview:", "Failed to set params for camera. Maybe incorrect parameter put in params?");
                throw new CameraException(e2, 2);
            }
        } catch (Exception e3) {
            LOG.e("onStartPreview:", "Failed to get params from camera. Maybe low level problem with camera or camera has already released?");
            throw new CameraException(e3, 2);
        }
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    protected Task<Void> onStopPreview() {
        LOG.i("onStopPreview:", "Started.");
        if (this.mVideoRecorder != null) {
            this.mVideoRecorder.stop(true);
            this.mVideoRecorder = null;
        }
        this.mPictureRecorder = null;
        getFrameManager().release();
        LOG.i("onStopPreview:", "Releasing preview buffers.");
        this.mCamera.setPreviewCallbackWithBuffer(null);
        try {
            LOG.i("onStopPreview:", "Stopping preview.");
            this.mCamera.stopPreview();
            LOG.i("onStopPreview:", "Stopped preview.");
        } catch (Exception e) {
            LOG.e("stopPreview", "Could not stop preview", e);
        }
        return Tasks.forResult(null);
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    protected Task<Void> onStopBind() {
        this.mPreviewStreamSize = null;
        this.mCaptureSize = null;
        try {
            if (this.mPreview.getOutputClass() == SurfaceHolder.class) {
                this.mCamera.setPreviewDisplay(null);
            } else if (this.mPreview.getOutputClass() == SurfaceTexture.class) {
                this.mCamera.setPreviewTexture(null);
            } else {
                throw new RuntimeException("Unknown CameraPreview output class.");
            }
        } catch (IOException e) {
            LOG.e("onStopBind", "Could not release surface", e);
        }
        return Tasks.forResult(null);
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    protected Task<Void> onStopEngine() {
        LOG.i("onStopEngine:", "About to clean up.");
        getOrchestrator().remove(JOB_FOCUS_RESET);
        getOrchestrator().remove(JOB_FOCUS_END);
        if (this.mCamera != null) {
            try {
                LOG.i("onStopEngine:", "Clean up.", "Releasing camera.");
                this.mCamera.release();
                LOG.i("onStopEngine:", "Clean up.", "Released camera.");
            } catch (Exception e) {
                LOG.w("onStopEngine:", "Clean up.", "Exception while releasing camera.", e);
            }
            this.mCamera = null;
            this.mCameraOptions = null;
        }
        this.mVideoRecorder = null;
        this.mCameraOptions = null;
        this.mCamera = null;
        LOG.w("onStopEngine:", "Clean up.", "Returning.");
        return Tasks.forResult(null);
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine
    protected void onTakePicture(PictureResult.Stub stub, boolean z) {
        LOG.i("onTakePicture:", "executing.");
        stub.rotation = getAngles().offset(Reference.SENSOR, Reference.OUTPUT, Axis.RELATIVE_TO_SENSOR);
        stub.size = getPictureSize(Reference.OUTPUT);
        this.mPictureRecorder = new Full1PictureRecorder(stub, this, this.mCamera);
        this.mPictureRecorder.take();
        LOG.i("onTakePicture:", "executed.");
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine
    protected void onTakePictureSnapshot(PictureResult.Stub stub, AspectRatio aspectRatio, boolean z) {
        Camera1Engine camera1Engine;
        LOG.i("onTakePictureSnapshot:", "executing.");
        stub.size = getUncroppedSnapshotSize(Reference.OUTPUT);
        if (this.mPreview instanceof RendererCameraPreview) {
            stub.rotation = getAngles().offset(Reference.VIEW, Reference.OUTPUT, Axis.ABSOLUTE);
            camera1Engine = this;
            camera1Engine.mPictureRecorder = new SnapshotGlPictureRecorder(stub, camera1Engine, (RendererCameraPreview) this.mPreview, aspectRatio, getOverlay());
        } else {
            camera1Engine = this;
            stub.rotation = camera1Engine.getAngles().offset(Reference.SENSOR, Reference.OUTPUT, Axis.RELATIVE_TO_SENSOR);
            camera1Engine.mPictureRecorder = new Snapshot1PictureRecorder(stub, camera1Engine, camera1Engine.mCamera, aspectRatio);
        }
        camera1Engine.mPictureRecorder.take();
        LOG.i("onTakePictureSnapshot:", "executed.");
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine
    protected void onTakeVideo(VideoResult.Stub stub) {
        stub.rotation = getAngles().offset(Reference.SENSOR, Reference.OUTPUT, Axis.RELATIVE_TO_SENSOR);
        stub.size = getAngles().flip(Reference.SENSOR, Reference.OUTPUT) ? this.mCaptureSize.flip() : this.mCaptureSize;
        try {
            this.mCamera.unlock();
            this.mVideoRecorder = new Full1VideoRecorder(this, this.mCamera, this.mCameraId);
            this.mVideoRecorder.start(stub);
        } catch (Exception e) {
            onVideoResult(null, e);
        }
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine
    protected void onTakeVideoSnapshot(VideoResult.Stub stub, AspectRatio aspectRatio) {
        if (!(this.mPreview instanceof RendererCameraPreview)) {
            throw new IllegalStateException("Video snapshots are only supported with GL_SURFACE.");
        }
        RendererCameraPreview rendererCameraPreview = (RendererCameraPreview) this.mPreview;
        Size uncroppedSnapshotSize = getUncroppedSnapshotSize(Reference.OUTPUT);
        if (uncroppedSnapshotSize == null) {
            throw new IllegalStateException("outputSize should not be null.");
        }
        Rect rectComputeCrop = CropHelper.computeCrop(uncroppedSnapshotSize, aspectRatio);
        stub.size = new Size(rectComputeCrop.width(), rectComputeCrop.height());
        stub.rotation = getAngles().offset(Reference.VIEW, Reference.OUTPUT, Axis.ABSOLUTE);
        stub.videoFrameRate = Math.round(this.mPreviewFrameRate);
        LOG.i("onTakeVideoSnapshot", "rotation:", Integer.valueOf(stub.rotation), "size:", stub.size);
        this.mVideoRecorder = new SnapshotVideoRecorder(this, rendererCameraPreview, getOverlay());
        this.mVideoRecorder.start(stub);
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine, com.otaliastudios.cameraview.video.VideoRecorder.VideoResultListener
    public void onVideoResult(VideoResult.Stub stub, Exception exc) {
        super.onVideoResult(stub, exc);
        if (stub == null) {
            this.mCamera.lock();
        }
    }

    private void applyAllParameters(Camera.Parameters parameters) {
        parameters.setRecordingHint(getMode() == Mode.VIDEO);
        applyDefaultFocus(parameters);
        applyFlash(parameters, Flash.OFF);
        applyLocation(parameters, null);
        applyWhiteBalance(parameters, WhiteBalance.AUTO);
        applyHdr(parameters, Hdr.OFF);
        applyZoom(parameters, 0.0f);
        applyExposureCorrection(parameters, 0.0f);
        applyPlaySounds(this.mPlaySounds);
        applyPreviewFrameRate(parameters, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyDefaultFocus(Camera.Parameters parameters) {
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (getMode() == Mode.VIDEO && supportedFocusModes.contains("continuous-video")) {
            parameters.setFocusMode("continuous-video");
            return;
        }
        if (supportedFocusModes.contains("continuous-picture")) {
            parameters.setFocusMode("continuous-picture");
        } else if (supportedFocusModes.contains("infinity")) {
            parameters.setFocusMode("infinity");
        } else if (supportedFocusModes.contains(FormatXml.APP_CATEGORIES_FIXED)) {
            parameters.setFocusMode(FormatXml.APP_CATEGORIES_FIXED);
        }
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setFlash(Flash flash) {
        final Flash flash2 = this.mFlash;
        this.mFlash = flash;
        this.mFlashTask = getOrchestrator().scheduleStateful("flash (" + flash + Constants.CLOSER, CameraState.ENGINE, new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.1
            @Override // java.lang.Runnable
            public void run() {
                Camera.Parameters parameters = Camera1Engine.this.mCamera.getParameters();
                if (Camera1Engine.this.applyFlash(parameters, flash2)) {
                    Camera1Engine.this.mCamera.setParameters(parameters);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean applyFlash(Camera.Parameters parameters, Flash flash) {
        if (this.mCameraOptions.supports(this.mFlash)) {
            parameters.setFlashMode(this.mMapper.mapFlash(this.mFlash));
            return true;
        }
        this.mFlash = flash;
        return false;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setLocation(Location location) {
        final Location location2 = this.mLocation;
        this.mLocation = location;
        this.mLocationTask = getOrchestrator().scheduleStateful("location", CameraState.ENGINE, new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.2
            @Override // java.lang.Runnable
            public void run() {
                Camera.Parameters parameters = Camera1Engine.this.mCamera.getParameters();
                if (Camera1Engine.this.applyLocation(parameters, location2)) {
                    Camera1Engine.this.mCamera.setParameters(parameters);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean applyLocation(Camera.Parameters parameters, Location location) {
        if (this.mLocation == null) {
            return true;
        }
        parameters.setGpsLatitude(this.mLocation.getLatitude());
        parameters.setGpsLongitude(this.mLocation.getLongitude());
        parameters.setGpsAltitude(this.mLocation.getAltitude());
        parameters.setGpsTimestamp(this.mLocation.getTime());
        parameters.setGpsProcessingMethod(this.mLocation.getProvider());
        return true;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setWhiteBalance(WhiteBalance whiteBalance) {
        final WhiteBalance whiteBalance2 = this.mWhiteBalance;
        this.mWhiteBalance = whiteBalance;
        this.mWhiteBalanceTask = getOrchestrator().scheduleStateful("white balance (" + whiteBalance + Constants.CLOSER, CameraState.ENGINE, new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.3
            @Override // java.lang.Runnable
            public void run() {
                Camera.Parameters parameters = Camera1Engine.this.mCamera.getParameters();
                if (Camera1Engine.this.applyWhiteBalance(parameters, whiteBalance2)) {
                    Camera1Engine.this.mCamera.setParameters(parameters);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean applyWhiteBalance(Camera.Parameters parameters, WhiteBalance whiteBalance) {
        if (this.mCameraOptions.supports(this.mWhiteBalance)) {
            parameters.setWhiteBalance(this.mMapper.mapWhiteBalance(this.mWhiteBalance));
            parameters.remove("auto-whitebalance-lock");
            return true;
        }
        this.mWhiteBalance = whiteBalance;
        return false;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setHdr(Hdr hdr) {
        final Hdr hdr2 = this.mHdr;
        this.mHdr = hdr;
        this.mHdrTask = getOrchestrator().scheduleStateful("hdr (" + hdr + Constants.CLOSER, CameraState.ENGINE, new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.4
            @Override // java.lang.Runnable
            public void run() {
                Camera.Parameters parameters = Camera1Engine.this.mCamera.getParameters();
                if (Camera1Engine.this.applyHdr(parameters, hdr2)) {
                    Camera1Engine.this.mCamera.setParameters(parameters);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean applyHdr(Camera.Parameters parameters, Hdr hdr) {
        if (this.mCameraOptions.supports(this.mHdr)) {
            parameters.setSceneMode(this.mMapper.mapHdr(this.mHdr));
            return true;
        }
        this.mHdr = hdr;
        return false;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setZoom(float f, final PointF[] pointFArr, final boolean z) {
        final float f2 = this.mZoomValue;
        this.mZoomValue = f;
        getOrchestrator().trim("zoom", 20);
        this.mZoomTask = getOrchestrator().scheduleStateful("zoom", CameraState.ENGINE, new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.5
            @Override // java.lang.Runnable
            public void run() {
                Camera.Parameters parameters = Camera1Engine.this.mCamera.getParameters();
                if (Camera1Engine.this.applyZoom(parameters, f2)) {
                    Camera1Engine.this.mCamera.setParameters(parameters);
                    if (z) {
                        Camera1Engine.this.getCallback().dispatchOnZoomChanged(Camera1Engine.this.mZoomValue, pointFArr);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean applyZoom(Camera.Parameters parameters, float f) {
        if (this.mCameraOptions.isZoomSupported()) {
            parameters.setZoom((int) (this.mZoomValue * parameters.getMaxZoom()));
            this.mCamera.setParameters(parameters);
            return true;
        }
        this.mZoomValue = f;
        return false;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setExposureCorrection(float f, final float[] fArr, final PointF[] pointFArr, final boolean z) {
        final float f2 = this.mExposureCorrectionValue;
        this.mExposureCorrectionValue = f;
        getOrchestrator().trim("exposure correction", 20);
        this.mExposureCorrectionTask = getOrchestrator().scheduleStateful("exposure correction", CameraState.ENGINE, new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.6
            @Override // java.lang.Runnable
            public void run() {
                Camera.Parameters parameters = Camera1Engine.this.mCamera.getParameters();
                if (Camera1Engine.this.applyExposureCorrection(parameters, f2)) {
                    Camera1Engine.this.mCamera.setParameters(parameters);
                    if (z) {
                        Camera1Engine.this.getCallback().dispatchOnExposureCorrectionChanged(Camera1Engine.this.mExposureCorrectionValue, fArr, pointFArr);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean applyExposureCorrection(Camera.Parameters parameters, float f) {
        if (this.mCameraOptions.isExposureCorrectionSupported()) {
            float exposureCorrectionMaxValue = this.mCameraOptions.getExposureCorrectionMaxValue();
            float exposureCorrectionMinValue = this.mCameraOptions.getExposureCorrectionMinValue();
            float f2 = this.mExposureCorrectionValue;
            if (f2 < exposureCorrectionMinValue) {
                exposureCorrectionMaxValue = exposureCorrectionMinValue;
            } else if (f2 <= exposureCorrectionMaxValue) {
                exposureCorrectionMaxValue = f2;
            }
            this.mExposureCorrectionValue = exposureCorrectionMaxValue;
            parameters.setExposureCompensation((int) (this.mExposureCorrectionValue / parameters.getExposureCompensationStep()));
            return true;
        }
        this.mExposureCorrectionValue = f;
        return false;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setPlaySounds(boolean z) {
        final boolean z2 = this.mPlaySounds;
        this.mPlaySounds = z;
        this.mPlaySoundsTask = getOrchestrator().scheduleStateful("play sounds (" + z + Constants.CLOSER, CameraState.ENGINE, new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.7
            @Override // java.lang.Runnable
            public void run() {
                Camera1Engine.this.applyPlaySounds(z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean applyPlaySounds(boolean z) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(this.mCameraId, cameraInfo);
        if (cameraInfo.canDisableShutterSound) {
            try {
                return this.mCamera.enableShutterSound(this.mPlaySounds);
            } catch (RuntimeException unused) {
                return false;
            }
        }
        if (this.mPlaySounds) {
            return true;
        }
        this.mPlaySounds = z;
        return false;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setPreviewFrameRate(final float f) {
        this.mPreviewFrameRate = f;
        this.mPreviewFrameRateTask = getOrchestrator().scheduleStateful("preview fps (" + f + Constants.CLOSER, CameraState.ENGINE, new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.8
            @Override // java.lang.Runnable
            public void run() {
                Camera.Parameters parameters = Camera1Engine.this.mCamera.getParameters();
                if (Camera1Engine.this.applyPreviewFrameRate(parameters, f)) {
                    Camera1Engine.this.mCamera.setParameters(parameters);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean applyPreviewFrameRate(Camera.Parameters parameters, float f) {
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        sortRanges(supportedPreviewFpsRange);
        if (this.mPreviewFrameRate == 0.0f) {
            for (int[] iArr : supportedPreviewFpsRange) {
                int i = iArr[0];
                float f2 = i / 1000.0f;
                int i2 = iArr[1];
                float f3 = i2 / 1000.0f;
                if ((f2 <= 30.0f && 30.0f <= f3) || (f2 <= 24.0f && 24.0f <= f3)) {
                    parameters.setPreviewFpsRange(i, i2);
                    return true;
                }
            }
        } else {
            this.mPreviewFrameRate = Math.min(this.mPreviewFrameRate, this.mCameraOptions.getPreviewFrameRateMaxValue());
            this.mPreviewFrameRate = Math.max(this.mPreviewFrameRate, this.mCameraOptions.getPreviewFrameRateMinValue());
            for (int[] iArr2 : supportedPreviewFpsRange) {
                float f4 = iArr2[0] / 1000.0f;
                float f5 = iArr2[1] / 1000.0f;
                float fRound = Math.round(this.mPreviewFrameRate);
                if (f4 <= fRound && fRound <= f5) {
                    parameters.setPreviewFpsRange(iArr2[0], iArr2[1]);
                    return true;
                }
            }
        }
        this.mPreviewFrameRate = f;
        return false;
    }

    private void sortRanges(List<int[]> list) {
        if (getPreviewFrameRateExact() && this.mPreviewFrameRate != 0.0f) {
            Collections.sort(list, new Comparator<int[]>() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.9
                @Override // java.util.Comparator
                public int compare(int[] iArr, int[] iArr2) {
                    return (iArr[1] - iArr[0]) - (iArr2[1] - iArr2[0]);
                }
            });
        } else {
            Collections.sort(list, new Comparator<int[]>() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.10
                @Override // java.util.Comparator
                public int compare(int[] iArr, int[] iArr2) {
                    return (iArr2[1] - iArr2[0]) - (iArr[1] - iArr[0]);
                }
            });
        }
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setPictureFormat(PictureFormat pictureFormat) {
        if (pictureFormat != PictureFormat.JPEG) {
            throw new UnsupportedOperationException("Unsupported picture format: " + pictureFormat);
        }
        this.mPictureFormat = pictureFormat;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine
    protected FrameManager instantiateFrameManager(int i) {
        return new ByteBufferFrameManager(i, this);
    }

    @Override // com.otaliastudios.cameraview.engine.CameraBaseEngine, com.otaliastudios.cameraview.engine.CameraEngine
    public ByteBufferFrameManager getFrameManager() {
        return (ByteBufferFrameManager) super.getFrameManager();
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setHasFrameProcessors(boolean z) {
        this.mHasFrameProcessors = z;
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void setFrameProcessingFormat(int i) {
        this.mFrameProcessingFormat = 17;
    }

    @Override // com.otaliastudios.cameraview.frame.ByteBufferFrameManager.BufferCallback
    public void onBufferAvailable(byte[] bArr) {
        if (getState().isAtLeast(CameraState.ENGINE) && getTargetState().isAtLeast(CameraState.ENGINE)) {
            this.mCamera.addCallbackBuffer(bArr);
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Frame frame;
        if (bArr == null || (frame = getFrameManager().getFrame(bArr, System.currentTimeMillis())) == null) {
            return;
        }
        getCallback().dispatchFrame(frame);
    }

    /* JADX INFO: renamed from: com.otaliastudios.cameraview.engine.Camera1Engine$11, reason: invalid class name */
    class AnonymousClass11 implements Runnable {
        final /* synthetic */ Gesture val$gesture;
        final /* synthetic */ PointF val$legacyPoint;
        final /* synthetic */ MeteringRegions val$regions;

        AnonymousClass11(MeteringRegions meteringRegions, Gesture gesture, PointF pointF) {
            this.val$regions = meteringRegions;
            this.val$gesture = gesture;
            this.val$legacyPoint = pointF;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Camera1Engine.this.mCameraOptions.isAutoFocusSupported()) {
                Camera1MeteringTransform camera1MeteringTransform = new Camera1MeteringTransform(Camera1Engine.this.getAngles(), Camera1Engine.this.getPreview().getSurfaceSize());
                MeteringRegions meteringRegionsTransform = this.val$regions.transform(camera1MeteringTransform);
                Camera.Parameters parameters = Camera1Engine.this.mCamera.getParameters();
                int maxNumFocusAreas = parameters.getMaxNumFocusAreas();
                int maxNumMeteringAreas = parameters.getMaxNumMeteringAreas();
                if (maxNumFocusAreas > 0) {
                    parameters.setFocusAreas(meteringRegionsTransform.get(maxNumFocusAreas, camera1MeteringTransform));
                }
                if (maxNumMeteringAreas > 0) {
                    parameters.setMeteringAreas(meteringRegionsTransform.get(maxNumMeteringAreas, camera1MeteringTransform));
                }
                parameters.setFocusMode(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
                Camera1Engine.this.mCamera.setParameters(parameters);
                Camera1Engine.this.getCallback().dispatchOnFocusStart(this.val$gesture, this.val$legacyPoint);
                Camera1Engine.this.getOrchestrator().remove(Camera1Engine.JOB_FOCUS_END);
                Camera1Engine.this.getOrchestrator().scheduleDelayed(Camera1Engine.JOB_FOCUS_END, true, 2500L, new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Camera1Engine.this.getCallback().dispatchOnFocusEnd(AnonymousClass11.this.val$gesture, false, AnonymousClass11.this.val$legacyPoint);
                    }
                });
                try {
                    Camera1Engine.this.mCamera.autoFocus(new Camera.AutoFocusCallback() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.11.2
                        @Override // android.hardware.Camera.AutoFocusCallback
                        public void onAutoFocus(boolean z, Camera camera) {
                            Camera1Engine.this.getOrchestrator().remove(Camera1Engine.JOB_FOCUS_END);
                            Camera1Engine.this.getOrchestrator().remove(Camera1Engine.JOB_FOCUS_RESET);
                            Camera1Engine.this.getCallback().dispatchOnFocusEnd(AnonymousClass11.this.val$gesture, z, AnonymousClass11.this.val$legacyPoint);
                            if (Camera1Engine.this.shouldResetAutoFocus()) {
                                Camera1Engine.this.getOrchestrator().scheduleStatefulDelayed(Camera1Engine.JOB_FOCUS_RESET, CameraState.ENGINE, Camera1Engine.this.getAutoFocusResetDelay(), new Runnable() { // from class: com.otaliastudios.cameraview.engine.Camera1Engine.11.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        Camera1Engine.this.mCamera.cancelAutoFocus();
                                        Camera.Parameters parameters2 = Camera1Engine.this.mCamera.getParameters();
                                        int maxNumFocusAreas2 = parameters2.getMaxNumFocusAreas();
                                        int maxNumMeteringAreas2 = parameters2.getMaxNumMeteringAreas();
                                        if (maxNumFocusAreas2 > 0) {
                                            parameters2.setFocusAreas(null);
                                        }
                                        if (maxNumMeteringAreas2 > 0) {
                                            parameters2.setMeteringAreas(null);
                                        }
                                        Camera1Engine.this.applyDefaultFocus(parameters2);
                                        Camera1Engine.this.mCamera.setParameters(parameters2);
                                    }
                                });
                            }
                        }
                    });
                } catch (RuntimeException e) {
                    CameraEngine.LOG.e("startAutoFocus:", "Error calling autoFocus", e);
                }
            }
        }
    }

    @Override // com.otaliastudios.cameraview.engine.CameraEngine
    public void startAutoFocus(Gesture gesture, MeteringRegions meteringRegions, PointF pointF) {
        getOrchestrator().scheduleStateful("auto focus", CameraState.BIND, new AnonymousClass11(meteringRegions, gesture, pointF));
    }
}
