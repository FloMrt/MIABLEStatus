package com.otaliastudios.cameraview.engine.options;

import android.hardware.Camera;
import android.media.CamcorderProfile;
import com.otaliastudios.cameraview.CameraOptions;
import com.otaliastudios.cameraview.controls.Facing;
import com.otaliastudios.cameraview.controls.Flash;
import com.otaliastudios.cameraview.controls.Hdr;
import com.otaliastudios.cameraview.controls.PictureFormat;
import com.otaliastudios.cameraview.controls.WhiteBalance;
import com.otaliastudios.cameraview.engine.mappers.Camera1Mapper;
import com.otaliastudios.cameraview.internal.CamcorderProfiles;
import com.otaliastudios.cameraview.size.AspectRatio;
import com.otaliastudios.cameraview.size.Size;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: loaded from: classes4.dex */
public class Camera1Options extends CameraOptions {
    public Camera1Options(Camera.Parameters parameters, int i, boolean z) {
        Camera1Mapper camera1Mapper = Camera1Mapper.get();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i2 = 0; i2 < numberOfCameras; i2++) {
            Camera.getCameraInfo(i2, cameraInfo);
            Facing facingUnmapFacing = camera1Mapper.unmapFacing(cameraInfo.facing);
            if (facingUnmapFacing != null) {
                this.supportedFacing.add(facingUnmapFacing);
            }
        }
        List<String> supportedWhiteBalance = parameters.getSupportedWhiteBalance();
        if (supportedWhiteBalance != null) {
            Iterator<String> it2 = supportedWhiteBalance.iterator();
            while (it2.hasNext()) {
                WhiteBalance whiteBalanceUnmapWhiteBalance = camera1Mapper.unmapWhiteBalance(it2.next());
                if (whiteBalanceUnmapWhiteBalance != null) {
                    this.supportedWhiteBalance.add(whiteBalanceUnmapWhiteBalance);
                }
            }
        }
        this.supportedFlash.add(Flash.OFF);
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (supportedFlashModes != null) {
            Iterator<String> it3 = supportedFlashModes.iterator();
            while (it3.hasNext()) {
                Flash flashUnmapFlash = camera1Mapper.unmapFlash(it3.next());
                if (flashUnmapFlash != null) {
                    this.supportedFlash.add(flashUnmapFlash);
                }
            }
        }
        this.supportedHdr.add(Hdr.OFF);
        List<String> supportedSceneModes = parameters.getSupportedSceneModes();
        if (supportedSceneModes != null) {
            Iterator<String> it4 = supportedSceneModes.iterator();
            while (it4.hasNext()) {
                Hdr hdrUnmapHdr = camera1Mapper.unmapHdr(it4.next());
                if (hdrUnmapHdr != null) {
                    this.supportedHdr.add(hdrUnmapHdr);
                }
            }
        }
        this.zoomSupported = parameters.isZoomSupported();
        this.autoFocusSupported = parameters.getSupportedFocusModes().contains(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        this.exposureCorrectionMinValue = parameters.getMinExposureCompensation() * exposureCompensationStep;
        this.exposureCorrectionMaxValue = parameters.getMaxExposureCompensation() * exposureCompensationStep;
        this.exposureCorrectionSupported = (parameters.getMinExposureCompensation() == 0 && parameters.getMaxExposureCompensation() == 0) ? false : true;
        for (Camera.Size size : parameters.getSupportedPictureSizes()) {
            int i3 = z ? size.height : size.width;
            int i4 = z ? size.width : size.height;
            this.supportedPictureSizes.add(new Size(i3, i4));
            this.supportedPictureAspectRatio.add(AspectRatio.of(i3, i4));
        }
        CamcorderProfile camcorderProfile = CamcorderProfiles.get(i, new Size(Integer.MAX_VALUE, Integer.MAX_VALUE));
        Size size2 = new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
        List<Camera.Size> supportedVideoSizes = parameters.getSupportedVideoSizes();
        if (supportedVideoSizes != null) {
            for (Camera.Size size3 : supportedVideoSizes) {
                if (size3.width <= size2.getWidth() && size3.height <= size2.getHeight()) {
                    int i5 = z ? size3.height : size3.width;
                    int i6 = z ? size3.width : size3.height;
                    this.supportedVideoSizes.add(new Size(i5, i6));
                    this.supportedVideoAspectRatio.add(AspectRatio.of(i5, i6));
                }
            }
        } else {
            for (Camera.Size size4 : parameters.getSupportedPreviewSizes()) {
                if (size4.width <= size2.getWidth() && size4.height <= size2.getHeight()) {
                    int i7 = z ? size4.height : size4.width;
                    int i8 = z ? size4.width : size4.height;
                    this.supportedVideoSizes.add(new Size(i7, i8));
                    this.supportedVideoAspectRatio.add(AspectRatio.of(i7, i8));
                }
            }
        }
        this.previewFrameRateMinValue = Float.MAX_VALUE;
        this.previewFrameRateMaxValue = -3.4028235E38f;
        for (int[] iArr : parameters.getSupportedPreviewFpsRange()) {
            float f = iArr[0] / 1000.0f;
            float f2 = iArr[1] / 1000.0f;
            this.previewFrameRateMinValue = Math.min(this.previewFrameRateMinValue, f);
            this.previewFrameRateMaxValue = Math.max(this.previewFrameRateMaxValue, f2);
        }
        this.supportedPictureFormats.add(PictureFormat.JPEG);
        this.supportedFrameProcessingFormats.add(17);
    }
}
