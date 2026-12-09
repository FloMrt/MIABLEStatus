package com.otaliastudios.cameraview.picture;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.hardware.Camera;
import com.otaliastudios.cameraview.PictureResult;
import com.otaliastudios.cameraview.engine.Camera1Engine;
import com.otaliastudios.cameraview.engine.offset.Reference;
import com.otaliastudios.cameraview.internal.CropHelper;
import com.otaliastudios.cameraview.internal.RotationHelper;
import com.otaliastudios.cameraview.internal.WorkerHandler;
import com.otaliastudios.cameraview.size.AspectRatio;
import com.otaliastudios.cameraview.size.Size;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class Snapshot1PictureRecorder extends SnapshotPictureRecorder {
    private Camera mCamera;
    private Camera1Engine mEngine1;
    private int mFormat;
    private AspectRatio mOutputRatio;

    public Snapshot1PictureRecorder(PictureResult.Stub stub, Camera1Engine camera1Engine, Camera camera, AspectRatio aspectRatio) {
        super(stub, camera1Engine);
        this.mEngine1 = camera1Engine;
        this.mCamera = camera;
        this.mOutputRatio = aspectRatio;
        this.mFormat = camera.getParameters().getPreviewFormat();
    }

    @Override // com.otaliastudios.cameraview.picture.PictureRecorder
    public void take() {
        this.mCamera.setOneShotPreviewCallback(new Camera.PreviewCallback() { // from class: com.otaliastudios.cameraview.picture.Snapshot1PictureRecorder.1
            @Override // android.hardware.Camera.PreviewCallback
            public void onPreviewFrame(final byte[] bArr, Camera camera) {
                Snapshot1PictureRecorder.this.dispatchOnShutter(false);
                final int i = Snapshot1PictureRecorder.this.mResult.rotation;
                final Size size = Snapshot1PictureRecorder.this.mResult.size;
                final Size previewStreamSize = Snapshot1PictureRecorder.this.mEngine1.getPreviewStreamSize(Reference.SENSOR);
                if (previewStreamSize == null) {
                    throw new IllegalStateException("Preview stream size should never be null here.");
                }
                WorkerHandler.execute(new Runnable() { // from class: com.otaliastudios.cameraview.picture.Snapshot1PictureRecorder.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        YuvImage yuvImage = new YuvImage(RotationHelper.rotate(bArr, previewStreamSize, i), Snapshot1PictureRecorder.this.mFormat, size.getWidth(), size.getHeight(), null);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Rect rectComputeCrop = CropHelper.computeCrop(size, Snapshot1PictureRecorder.this.mOutputRatio);
                        yuvImage.compressToJpeg(rectComputeCrop, 90, byteArrayOutputStream);
                        Snapshot1PictureRecorder.this.mResult.data = byteArrayOutputStream.toByteArray();
                        Snapshot1PictureRecorder.this.mResult.size = new Size(rectComputeCrop.width(), rectComputeCrop.height());
                        Snapshot1PictureRecorder.this.mResult.rotation = 0;
                        Snapshot1PictureRecorder.this.dispatchResult();
                    }
                });
                camera.setPreviewCallbackWithBuffer(null);
                camera.setPreviewCallbackWithBuffer(Snapshot1PictureRecorder.this.mEngine1);
                Snapshot1PictureRecorder.this.mEngine1.getFrameManager().setUp(Snapshot1PictureRecorder.this.mFormat, previewStreamSize, Snapshot1PictureRecorder.this.mEngine1.getAngles());
            }
        });
    }

    @Override // com.otaliastudios.cameraview.picture.PictureRecorder
    protected void dispatchResult() {
        this.mEngine1 = null;
        this.mCamera = null;
        this.mOutputRatio = null;
        this.mFormat = 0;
        super.dispatchResult();
    }
}
