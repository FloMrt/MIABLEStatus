package com.otaliastudios.cameraview.picture;

import com.otaliastudios.cameraview.CameraLogger;
import com.otaliastudios.cameraview.PictureResult;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FullPictureRecorder extends PictureRecorder {
    private static final String TAG = "FullPictureRecorder";
    protected static final CameraLogger LOG = CameraLogger.create(TAG);

    public FullPictureRecorder(PictureResult.Stub stub, PictureRecorder.PictureResultListener pictureResultListener) {
        super(stub, pictureResultListener);
    }
}
