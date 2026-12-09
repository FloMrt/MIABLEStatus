package com.otaliastudios.cameraview.preview;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import com.otaliastudios.cameraview.R;
import com.otaliastudios.cameraview.filter.Filter;
import com.otaliastudios.cameraview.filter.NoFilter;
import com.otaliastudios.cameraview.internal.GlTextureDrawer;
import com.otaliastudios.cameraview.size.AspectRatio;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes4.dex */
public class GlCameraPreview extends CameraPreview<GLSurfaceView, SurfaceTexture> implements FilterCameraPreview, RendererCameraPreview {
    float mCropScaleX;
    float mCropScaleY;
    private Filter mCurrentFilter;
    private boolean mDispatched;
    private SurfaceTexture mInputSurfaceTexture;
    private GlTextureDrawer mOutputTextureDrawer;
    private final Set<RendererFrameCallback> mRendererFrameCallbacks;
    private View mRootView;

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public boolean supportsCropping() {
        return true;
    }

    public GlCameraPreview(Context context, ViewGroup viewGroup) {
        super(context, viewGroup);
        this.mRendererFrameCallbacks = new CopyOnWriteArraySet();
        this.mCropScaleX = 1.0f;
        this.mCropScaleY = 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public GLSurfaceView onCreateView(Context context, ViewGroup viewGroup) {
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.cameraview_gl_view, viewGroup, false);
        final GLSurfaceView gLSurfaceView = (GLSurfaceView) viewGroup2.findViewById(R.id.gl_surface_view);
        final Renderer rendererInstantiateRenderer = instantiateRenderer();
        gLSurfaceView.setEGLContextClientVersion(2);
        gLSurfaceView.setRenderer(rendererInstantiateRenderer);
        gLSurfaceView.setRenderMode(0);
        gLSurfaceView.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.otaliastudios.cameraview.preview.GlCameraPreview.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                GlCameraPreview.this.dispatchOnSurfaceDestroyed();
                gLSurfaceView.queueEvent(new Runnable() { // from class: com.otaliastudios.cameraview.preview.GlCameraPreview.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        rendererInstantiateRenderer.onSurfaceDestroyed();
                    }
                });
                GlCameraPreview.this.mDispatched = false;
            }
        });
        viewGroup.addView(viewGroup2, 0);
        this.mRootView = viewGroup2;
        return gLSurfaceView;
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public View getRootView() {
        return this.mRootView;
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public void onResume() {
        super.onResume();
        getView().onResume();
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public void onPause() {
        super.onPause();
        getView().onPause();
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public void onDestroy() {
        super.onDestroy();
        this.mRendererFrameCallbacks.clear();
    }

    public class Renderer implements GLSurfaceView.Renderer {
        public Renderer() {
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            if (GlCameraPreview.this.mCurrentFilter == null) {
                GlCameraPreview.this.mCurrentFilter = new NoFilter();
            }
            GlCameraPreview.this.mOutputTextureDrawer = new GlTextureDrawer();
            GlCameraPreview.this.mOutputTextureDrawer.setFilter(GlCameraPreview.this.mCurrentFilter);
            final int id = GlCameraPreview.this.mOutputTextureDrawer.getTexture().getId();
            GlCameraPreview.this.mInputSurfaceTexture = new SurfaceTexture(id);
            GlCameraPreview.this.getView().queueEvent(new Runnable() { // from class: com.otaliastudios.cameraview.preview.GlCameraPreview.Renderer.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = GlCameraPreview.this.mRendererFrameCallbacks.iterator();
                    while (it2.hasNext()) {
                        ((RendererFrameCallback) it2.next()).onRendererTextureCreated(id);
                    }
                }
            });
            GlCameraPreview.this.mInputSurfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.otaliastudios.cameraview.preview.GlCameraPreview.Renderer.2
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public void onFrameAvailable(SurfaceTexture surfaceTexture) {
                    GlCameraPreview.this.getView().requestRender();
                }
            });
        }

        public void onSurfaceDestroyed() {
            if (GlCameraPreview.this.mInputSurfaceTexture != null) {
                GlCameraPreview.this.mInputSurfaceTexture.setOnFrameAvailableListener(null);
                GlCameraPreview.this.mInputSurfaceTexture.release();
                GlCameraPreview.this.mInputSurfaceTexture = null;
            }
            if (GlCameraPreview.this.mOutputTextureDrawer != null) {
                GlCameraPreview.this.mOutputTextureDrawer.release();
                GlCameraPreview.this.mOutputTextureDrawer = null;
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            gl10.glViewport(0, 0, i, i2);
            GlCameraPreview.this.mCurrentFilter.setSize(i, i2);
            if (!GlCameraPreview.this.mDispatched) {
                GlCameraPreview.this.dispatchOnSurfaceAvailable(i, i2);
                GlCameraPreview.this.mDispatched = true;
            } else {
                if (i == GlCameraPreview.this.mOutputSurfaceWidth && i2 == GlCameraPreview.this.mOutputSurfaceHeight) {
                    return;
                }
                GlCameraPreview.this.dispatchOnSurfaceSizeChanged(i, i2);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            if (GlCameraPreview.this.mInputSurfaceTexture != null && GlCameraPreview.this.mInputStreamWidth > 0 && GlCameraPreview.this.mInputStreamHeight > 0) {
                float[] textureTransform = GlCameraPreview.this.mOutputTextureDrawer.getTextureTransform();
                GlCameraPreview.this.mInputSurfaceTexture.updateTexImage();
                GlCameraPreview.this.mInputSurfaceTexture.getTransformMatrix(textureTransform);
                if (GlCameraPreview.this.mDrawRotation != 0) {
                    Matrix.translateM(textureTransform, 0, 0.5f, 0.5f, 0.0f);
                    Matrix.rotateM(textureTransform, 0, GlCameraPreview.this.mDrawRotation, 0.0f, 0.0f, 1.0f);
                    Matrix.translateM(textureTransform, 0, -0.5f, -0.5f, 0.0f);
                }
                if (GlCameraPreview.this.isCropping()) {
                    Matrix.translateM(textureTransform, 0, (1.0f - GlCameraPreview.this.mCropScaleX) / 2.0f, (1.0f - GlCameraPreview.this.mCropScaleY) / 2.0f, 0.0f);
                    Matrix.scaleM(textureTransform, 0, GlCameraPreview.this.mCropScaleX, GlCameraPreview.this.mCropScaleY, 1.0f);
                }
                GlCameraPreview.this.mOutputTextureDrawer.draw(GlCameraPreview.this.mInputSurfaceTexture.getTimestamp() / 1000);
                Iterator it2 = GlCameraPreview.this.mRendererFrameCallbacks.iterator();
                while (it2.hasNext()) {
                    ((RendererFrameCallback) it2.next()).onRendererFrame(GlCameraPreview.this.mInputSurfaceTexture, GlCameraPreview.this.mDrawRotation, GlCameraPreview.this.mCropScaleX, GlCameraPreview.this.mCropScaleY);
                }
            }
        }
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public Class<SurfaceTexture> getOutputClass() {
        return SurfaceTexture.class;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    public SurfaceTexture getOutput() {
        return this.mInputSurfaceTexture;
    }

    @Override // com.otaliastudios.cameraview.preview.CameraPreview
    protected void crop(CameraPreview.CropCallback cropCallback) {
        float f;
        float f2;
        if (this.mInputStreamWidth > 0 && this.mInputStreamHeight > 0 && this.mOutputSurfaceWidth > 0 && this.mOutputSurfaceHeight > 0) {
            AspectRatio aspectRatioOf = AspectRatio.of(this.mOutputSurfaceWidth, this.mOutputSurfaceHeight);
            AspectRatio aspectRatioOf2 = AspectRatio.of(this.mInputStreamWidth, this.mInputStreamHeight);
            if (aspectRatioOf.toFloat() >= aspectRatioOf2.toFloat()) {
                f2 = aspectRatioOf.toFloat() / aspectRatioOf2.toFloat();
                f = 1.0f;
            } else {
                f = aspectRatioOf2.toFloat() / aspectRatioOf.toFloat();
                f2 = 1.0f;
            }
            this.mCropping = f > 1.02f || f2 > 1.02f;
            this.mCropScaleX = 1.0f / f;
            this.mCropScaleY = 1.0f / f2;
            getView().requestRender();
        }
        if (cropCallback != null) {
            cropCallback.onCrop();
        }
    }

    @Override // com.otaliastudios.cameraview.preview.RendererCameraPreview
    public void addRendererFrameCallback(final RendererFrameCallback rendererFrameCallback) {
        getView().queueEvent(new Runnable() { // from class: com.otaliastudios.cameraview.preview.GlCameraPreview.2
            @Override // java.lang.Runnable
            public void run() {
                GlCameraPreview.this.mRendererFrameCallbacks.add(rendererFrameCallback);
                if (GlCameraPreview.this.mOutputTextureDrawer != null) {
                    rendererFrameCallback.onRendererTextureCreated(GlCameraPreview.this.mOutputTextureDrawer.getTexture().getId());
                }
                rendererFrameCallback.onRendererFilterChanged(GlCameraPreview.this.mCurrentFilter);
            }
        });
    }

    @Override // com.otaliastudios.cameraview.preview.RendererCameraPreview
    public void removeRendererFrameCallback(RendererFrameCallback rendererFrameCallback) {
        this.mRendererFrameCallbacks.remove(rendererFrameCallback);
    }

    protected int getTextureId() {
        GlTextureDrawer glTextureDrawer = this.mOutputTextureDrawer;
        if (glTextureDrawer != null) {
            return glTextureDrawer.getTexture().getId();
        }
        return -1;
    }

    protected Renderer instantiateRenderer() {
        return new Renderer();
    }

    @Override // com.otaliastudios.cameraview.preview.FilterCameraPreview
    public Filter getCurrentFilter() {
        return this.mCurrentFilter;
    }

    @Override // com.otaliastudios.cameraview.preview.FilterCameraPreview
    public void setFilter(final Filter filter) {
        this.mCurrentFilter = filter;
        if (hasSurface()) {
            filter.setSize(this.mOutputSurfaceWidth, this.mOutputSurfaceHeight);
        }
        getView().queueEvent(new Runnable() { // from class: com.otaliastudios.cameraview.preview.GlCameraPreview.3
            @Override // java.lang.Runnable
            public void run() {
                if (GlCameraPreview.this.mOutputTextureDrawer != null) {
                    GlCameraPreview.this.mOutputTextureDrawer.setFilter(filter);
                }
                Iterator it2 = GlCameraPreview.this.mRendererFrameCallbacks.iterator();
                while (it2.hasNext()) {
                    ((RendererFrameCallback) it2.next()).onRendererFilterChanged(filter);
                }
            }
        });
    }
}
