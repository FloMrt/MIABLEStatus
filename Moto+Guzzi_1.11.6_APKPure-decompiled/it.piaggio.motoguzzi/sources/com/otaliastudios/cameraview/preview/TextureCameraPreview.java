package com.otaliastudios.cameraview.preview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.otaliastudios.cameraview.R;
import com.otaliastudios.cameraview.size.AspectRatio;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public class TextureCameraPreview extends CameraPreview<TextureView, SurfaceTexture> {
    private View mRootView;

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public boolean supportsCropping() {
        return true;
    }

    public TextureCameraPreview(Context context, ViewGroup viewGroup) {
        super(context, viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public TextureView onCreateView(Context context, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cameraview_texture_view, viewGroup, false);
        viewGroup.addView(viewInflate, 0);
        TextureView textureView = (TextureView) viewInflate.findViewById(R.id.texture_view);
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.otaliastudios.cameraview.preview.TextureCameraPreview.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                TextureCameraPreview.this.dispatchOnSurfaceAvailable(i, i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                TextureCameraPreview.this.dispatchOnSurfaceSizeChanged(i, i2);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                TextureCameraPreview.this.dispatchOnSurfaceDestroyed();
                return true;
            }
        });
        this.mRootView = viewInflate;
        return textureView;
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public View getRootView() {
        return this.mRootView;
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public Class<SurfaceTexture> getOutputClass() {
        return SurfaceTexture.class;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public SurfaceTexture getOutput() {
        return getView().getSurfaceTexture();
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    protected void crop(final CameraPreview.CropCallback cropCallback) {
        getView().post(new Runnable() { // from class: com.otaliastudios.cameraview.preview.TextureCameraPreview.2
            @Override // java.lang.Runnable
            public void run() {
                float f;
                if (TextureCameraPreview.this.mInputStreamHeight == 0 || TextureCameraPreview.this.mInputStreamWidth == 0 || TextureCameraPreview.this.mOutputSurfaceHeight == 0 || TextureCameraPreview.this.mOutputSurfaceWidth == 0) {
                    CameraPreview.CropCallback cropCallback2 = cropCallback;
                    if (cropCallback2 != null) {
                        cropCallback2.onCrop();
                        return;
                    }
                    return;
                }
                AspectRatio aspectRatioOf = AspectRatio.of(TextureCameraPreview.this.mOutputSurfaceWidth, TextureCameraPreview.this.mOutputSurfaceHeight);
                AspectRatio aspectRatioOf2 = AspectRatio.of(TextureCameraPreview.this.mInputStreamWidth, TextureCameraPreview.this.mInputStreamHeight);
                float f2 = 1.0f;
                if (aspectRatioOf.toFloat() >= aspectRatioOf2.toFloat()) {
                    f = aspectRatioOf.toFloat() / aspectRatioOf2.toFloat();
                } else {
                    float f3 = aspectRatioOf2.toFloat() / aspectRatioOf.toFloat();
                    f = 1.0f;
                    f2 = f3;
                }
                TextureCameraPreview.this.getView().setScaleX(f2);
                TextureCameraPreview.this.getView().setScaleY(f);
                TextureCameraPreview.this.mCropping = f2 > 1.02f || f > 1.02f;
                CameraPreview.LOG.i("crop:", "applied scaleX=", Float.valueOf(f2));
                CameraPreview.LOG.i("crop:", "applied scaleY=", Float.valueOf(f));
                CameraPreview.CropCallback cropCallback3 = cropCallback;
                if (cropCallback3 != null) {
                    cropCallback3.onCrop();
                }
            }
        });
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public void setDrawRotation(final int i) {
        super.setDrawRotation(i);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        getView().post(new Runnable() { // from class: com.otaliastudios.cameraview.preview.TextureCameraPreview.3
            @Override // java.lang.Runnable
            public void run() {
                Matrix matrix = new Matrix();
                float f = TextureCameraPreview.this.mOutputSurfaceWidth / 2.0f;
                float f2 = TextureCameraPreview.this.mOutputSurfaceHeight / 2.0f;
                if (i % 180 != 0) {
                    float f3 = TextureCameraPreview.this.mOutputSurfaceHeight / TextureCameraPreview.this.mOutputSurfaceWidth;
                    matrix.postScale(f3, 1.0f / f3, f, f2);
                }
                matrix.postRotate(i, f, f2);
                TextureCameraPreview.this.getView().setTransform(matrix);
                taskCompletionSource.setResult(null);
            }
        });
        try {
            Tasks.await(taskCompletionSource.getTask());
        } catch (InterruptedException | ExecutionException unused) {
        }
    }
}
