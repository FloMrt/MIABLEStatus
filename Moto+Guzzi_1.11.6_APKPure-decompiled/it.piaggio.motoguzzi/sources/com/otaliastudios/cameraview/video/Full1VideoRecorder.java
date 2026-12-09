package com.otaliastudios.cameraview.video;

import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import com.otaliastudios.cameraview.VideoResult;
import com.otaliastudios.cameraview.engine.Camera1Engine;
import com.otaliastudios.cameraview.internal.CamcorderProfiles;
import com.otaliastudios.cameraview.size.Size;

/* JADX INFO: loaded from: classes4.dex */
public class Full1VideoRecorder extends FullVideoRecorder {
    private final Camera mCamera;
    private final int mCameraId;
    private final Camera1Engine mEngine;

    public Full1VideoRecorder(Camera1Engine camera1Engine, Camera camera, int i) {
        super(camera1Engine);
        this.mCamera = camera;
        this.mEngine = camera1Engine;
        this.mCameraId = i;
    }

    @Override // com.otaliastudios.cameraview.video.FullVideoRecorder
    protected void applyVideoSource(VideoResult.Stub stub, MediaRecorder mediaRecorder) {
        mediaRecorder.setCamera(this.mCamera);
        mediaRecorder.setVideoSource(1);
    }

    @Override // com.otaliastudios.cameraview.video.FullVideoRecorder
    protected CamcorderProfile getCamcorderProfile(VideoResult.Stub stub) {
        int i = stub.rotation % 180;
        Size sizeFlip = stub.size;
        if (i != 0) {
            sizeFlip = sizeFlip.flip();
        }
        return CamcorderProfiles.get(this.mCameraId, sizeFlip);
    }

    @Override // com.otaliastudios.cameraview.video.VideoRecorder
    protected void onDispatchResult() {
        this.mCamera.setPreviewCallbackWithBuffer(this.mEngine);
        super.onDispatchResult();
    }
}
