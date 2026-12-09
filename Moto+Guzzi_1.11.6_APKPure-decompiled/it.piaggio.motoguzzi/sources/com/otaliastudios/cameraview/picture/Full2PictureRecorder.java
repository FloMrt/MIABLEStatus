package com.otaliastudios.cameraview.picture;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.DngCreator;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.ImageReader;
import androidx.exifinterface.media.ExifInterface;
import com.otaliastudios.cameraview.PictureResult;
import com.otaliastudios.cameraview.controls.PictureFormat;
import com.otaliastudios.cameraview.engine.Camera2Engine;
import com.otaliastudios.cameraview.engine.action.Action;
import com.otaliastudios.cameraview.engine.action.ActionHolder;
import com.otaliastudios.cameraview.engine.action.BaseAction;
import com.otaliastudios.cameraview.internal.ExifHelper;
import com.otaliastudios.cameraview.internal.WorkerHandler;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class Full2PictureRecorder extends FullPictureRecorder implements ImageReader.OnImageAvailableListener {
    private final Action mAction;
    private DngCreator mDngCreator;
    private final ActionHolder mHolder;
    private final CaptureRequest.Builder mPictureBuilder;
    private final ImageReader mPictureReader;

    public Full2PictureRecorder(PictureResult.Stub stub, Camera2Engine camera2Engine, CaptureRequest.Builder builder, ImageReader imageReader) {
        super(stub, camera2Engine);
        this.mHolder = camera2Engine;
        this.mPictureBuilder = builder;
        this.mPictureReader = imageReader;
        imageReader.setOnImageAvailableListener(this, WorkerHandler.get().getHandler());
        this.mAction = new BaseAction() { // from class: com.otaliastudios.cameraview.picture.Full2PictureRecorder.1
            @Override // com.otaliastudios.cameraview.engine.action.BaseAction
            protected void onStart(ActionHolder actionHolder) {
                super.onStart(actionHolder);
                Full2PictureRecorder.this.mPictureBuilder.addTarget(Full2PictureRecorder.this.mPictureReader.getSurface());
                if (Full2PictureRecorder.this.mResult.format == PictureFormat.JPEG) {
                    Full2PictureRecorder.this.mPictureBuilder.set(CaptureRequest.JPEG_ORIENTATION, Integer.valueOf(Full2PictureRecorder.this.mResult.rotation));
                }
                Full2PictureRecorder.this.mPictureBuilder.setTag(2);
                try {
                    actionHolder.applyBuilder(this, Full2PictureRecorder.this.mPictureBuilder);
                } catch (CameraAccessException e) {
                    Full2PictureRecorder.this.mResult = null;
                    Full2PictureRecorder.this.mError = e;
                    Full2PictureRecorder.this.dispatchResult();
                    setState(Integer.MAX_VALUE);
                }
            }

            @Override // com.otaliastudios.cameraview.engine.action.BaseAction, com.otaliastudios.cameraview.engine.action.Action
            public void onCaptureStarted(ActionHolder actionHolder, CaptureRequest captureRequest) {
                super.onCaptureStarted(actionHolder, captureRequest);
                if (captureRequest.getTag() == 2) {
                    FullPictureRecorder.LOG.i("onCaptureStarted:", "Dispatching picture shutter.");
                    Full2PictureRecorder.this.dispatchOnShutter(false);
                    setState(Integer.MAX_VALUE);
                }
            }

            @Override // com.otaliastudios.cameraview.engine.action.BaseAction, com.otaliastudios.cameraview.engine.action.Action
            public void onCaptureCompleted(ActionHolder actionHolder, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
                try {
                    super.onCaptureCompleted(actionHolder, captureRequest, totalCaptureResult);
                } catch (Exception e) {
                    Full2PictureRecorder.this.mError = e;
                    Full2PictureRecorder.this.dispatchResult();
                }
                if (Full2PictureRecorder.this.mResult.format == PictureFormat.DNG) {
                    Full2PictureRecorder.this.mDngCreator = new DngCreator(actionHolder.getCharacteristics(this), totalCaptureResult);
                    Full2PictureRecorder.this.mDngCreator.setOrientation(ExifHelper.getExifOrientation(Full2PictureRecorder.this.mResult.rotation));
                    if (Full2PictureRecorder.this.mResult.location != null) {
                        Full2PictureRecorder.this.mDngCreator.setLocation(Full2PictureRecorder.this.mResult.location);
                    }
                }
            }
        };
    }

    @Override // com.otaliastudios.cameraview.picture.PictureRecorder
    public void take() {
        this.mAction.start(this.mHolder);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) throws Throwable {
        Image imageAcquireNextImage;
        LOG.i("onImageAvailable started.");
        Image image = 0;
        try {
            try {
                imageAcquireNextImage = imageReader.acquireNextImage();
                try {
                    int i = AnonymousClass2.$SwitchMap$com$otaliastudios$cameraview$controls$PictureFormat[this.mResult.format.ordinal()];
                    if (i == 1) {
                        readJpegImage(imageAcquireNextImage);
                    } else if (i == 2) {
                        readRawImage(imageAcquireNextImage);
                    } else {
                        throw new IllegalStateException("Unknown format: " + this.mResult.format);
                    }
                    if (imageAcquireNextImage != null) {
                        imageAcquireNextImage.close();
                    }
                    LOG.i("onImageAvailable ended.");
                    dispatchResult();
                } catch (Exception e) {
                    e = e;
                    this.mResult = null;
                    this.mError = e;
                    dispatchResult();
                    if (imageAcquireNextImage != null) {
                        imageAcquireNextImage.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                image = imageReader;
                if (image != 0) {
                    image.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            imageAcquireNextImage = null;
        } catch (Throwable th2) {
            th = th2;
            if (image != 0) {
                image.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.otaliastudios.cameraview.picture.Full2PictureRecorder$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$otaliastudios$cameraview$controls$PictureFormat;

        static {
            int[] iArr = new int[PictureFormat.values().length];
            $SwitchMap$com$otaliastudios$cameraview$controls$PictureFormat = iArr;
            try {
                iArr[PictureFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$otaliastudios$cameraview$controls$PictureFormat[PictureFormat.DNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void readJpegImage(Image image) {
        ByteBuffer buffer = image.getPlanes()[0].getBuffer();
        byte[] bArr = new byte[buffer.remaining()];
        buffer.get(bArr);
        this.mResult.data = bArr;
        this.mResult.rotation = 0;
        try {
            int attributeInt = new ExifInterface(new ByteArrayInputStream(this.mResult.data)).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
            this.mResult.rotation = ExifHelper.getOrientation(attributeInt);
        } catch (IOException unused) {
        }
    }

    private void readRawImage(Image image) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
        try {
            this.mDngCreator.writeImage(bufferedOutputStream, image);
            bufferedOutputStream.flush();
            this.mResult.data = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            this.mDngCreator.close();
            try {
                bufferedOutputStream.close();
            } catch (IOException unused) {
            }
            throw new RuntimeException(e);
        }
    }
}
