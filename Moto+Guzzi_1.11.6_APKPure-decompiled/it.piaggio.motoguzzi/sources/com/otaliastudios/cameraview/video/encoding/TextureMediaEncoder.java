package com.otaliastudios.cameraview.video.encoding;

import android.opengl.Matrix;
import com.otaliastudios.cameraview.CameraLogger;
import com.otaliastudios.cameraview.filter.Filter;
import com.otaliastudios.cameraview.internal.GlTextureDrawer;
import com.otaliastudios.cameraview.internal.Pool;
import com.otaliastudios.opengl.core.EglCore;
import com.otaliastudios.opengl.surface.EglWindowSurface;

/* JADX INFO: loaded from: classes4.dex */
public class TextureMediaEncoder extends VideoMediaEncoder<TextureConfig> {
    public static final String FILTER_EVENT = "filter";
    public static final String FRAME_EVENT = "frame";
    private GlTextureDrawer mDrawer;
    private EglCore mEglCore;
    private long mFirstTimeUs;
    private Pool<Frame> mFramePool;
    private int mTransformRotation;
    private EglWindowSurface mWindow;
    private static final String TAG = "TextureMediaEncoder";
    private static final CameraLogger LOG = CameraLogger.create(TAG);

    public TextureMediaEncoder(TextureConfig textureConfig) {
        super(textureConfig.copy());
        this.mFramePool = new Pool<>(Integer.MAX_VALUE, new Pool.Factory<Frame>() { // from class: com.otaliastudios.cameraview.video.encoding.TextureMediaEncoder.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.otaliastudios.cameraview.internal.Pool.Factory
            public Frame create() {
                return new Frame();
            }
        });
        this.mFirstTimeUs = Long.MIN_VALUE;
    }

    public static class Frame {
        public long timestampMillis;
        public long timestampNanos;
        public float[] transform;

        private Frame() {
            this.transform = new float[16];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long timestampUs() {
            return this.timestampNanos / 1000;
        }
    }

    public Frame acquireFrame() {
        if (this.mFramePool.isEmpty()) {
            throw new RuntimeException("Need more frames than this! Please increase the pool size.");
        }
        return this.mFramePool.get();
    }

    @Override // com.otaliastudios.cameraview.video.encoding.VideoMediaEncoder, com.otaliastudios.cameraview.video.encoding.MediaEncoder
    protected void onPrepare(MediaEncoderEngine.Controller controller, long j) {
        this.mTransformRotation = ((TextureConfig) this.mConfig).rotation;
        ((TextureConfig) this.mConfig).rotation = 0;
        super.onPrepare(controller, j);
        this.mEglCore = new EglCore(((TextureConfig) this.mConfig).eglContext, 1);
        EglWindowSurface eglWindowSurface = new EglWindowSurface(this.mEglCore, this.mSurface, true);
        this.mWindow = eglWindowSurface;
        eglWindowSurface.makeCurrent();
        this.mDrawer = new GlTextureDrawer(((TextureConfig) this.mConfig).textureId);
    }

    @Override // com.otaliastudios.cameraview.video.encoding.VideoMediaEncoder
    protected boolean shouldRenderFrame(long j) {
        if (!super.shouldRenderFrame(j)) {
            LOG.i("shouldRenderFrame - Dropping frame because of super()");
            return false;
        }
        if (this.mFrameNumber <= 10 || getPendingEvents("frame") <= 2) {
            return true;
        }
        LOG.i("shouldRenderFrame - Dropping, we already have too many pending events:", Integer.valueOf(getPendingEvents("frame")));
        return false;
    }

    @Override // com.otaliastudios.cameraview.video.encoding.MediaEncoder
    protected void onEvent(String str, Object obj) {
        str.hashCode();
        if (str.equals("filter")) {
            onFilter((Filter) obj);
        } else if (str.equals("frame")) {
            onFrame((Frame) obj);
        }
    }

    private void onFilter(Filter filter) {
        this.mDrawer.setFilter(filter);
    }

    private void onFrame(Frame frame) {
        if (!shouldRenderFrame(frame.timestampUs())) {
            this.mFramePool.recycle(frame);
            return;
        }
        if (this.mFrameNumber == 1) {
            notifyFirstFrameMillis(frame.timestampMillis);
        }
        if (this.mFirstTimeUs == Long.MIN_VALUE) {
            this.mFirstTimeUs = frame.timestampUs();
        }
        if (!hasReachedMaxLength() && frame.timestampUs() - this.mFirstTimeUs > getMaxLengthUs()) {
            LOG.w("onEvent -", "frameNumber:", Integer.valueOf(this.mFrameNumber), "timestampUs:", Long.valueOf(frame.timestampUs()), "firstTimeUs:", Long.valueOf(this.mFirstTimeUs), "- reached max length! deltaUs:", Long.valueOf(frame.timestampUs() - this.mFirstTimeUs));
            notifyMaxLengthReached();
        }
        CameraLogger cameraLogger = LOG;
        cameraLogger.i("onEvent -", "frameNumber:", Integer.valueOf(this.mFrameNumber), "timestampUs:", Long.valueOf(frame.timestampUs()), "hasReachedMaxLength:", Boolean.valueOf(hasReachedMaxLength()), "thread:", Thread.currentThread(), "- draining.");
        drainOutput(false);
        cameraLogger.i("onEvent -", "frameNumber:", Integer.valueOf(this.mFrameNumber), "timestampUs:", Long.valueOf(frame.timestampUs()), "hasReachedMaxLength:", Boolean.valueOf(hasReachedMaxLength()), "thread:", Thread.currentThread(), "- drawing.");
        float[] fArr = frame.transform;
        float f = ((TextureConfig) this.mConfig).scaleX;
        float f2 = ((TextureConfig) this.mConfig).scaleY;
        Matrix.translateM(fArr, 0, (1.0f - f) / 2.0f, (1.0f - f2) / 2.0f, 0.0f);
        Matrix.scaleM(fArr, 0, f, f2, 1.0f);
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, this.mTransformRotation, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
        if (((TextureConfig) this.mConfig).hasOverlay()) {
            ((TextureConfig) this.mConfig).overlayDrawer.draw(((TextureConfig) this.mConfig).overlayTarget);
            Matrix.translateM(((TextureConfig) this.mConfig).overlayDrawer.getTransform(), 0, 0.5f, 0.5f, 0.0f);
            Matrix.rotateM(((TextureConfig) this.mConfig).overlayDrawer.getTransform(), 0, ((TextureConfig) this.mConfig).overlayRotation, 0.0f, 0.0f, 1.0f);
            Matrix.translateM(((TextureConfig) this.mConfig).overlayDrawer.getTransform(), 0, -0.5f, -0.5f, 0.0f);
        }
        cameraLogger.i("onEvent -", "frameNumber:", Integer.valueOf(this.mFrameNumber), "timestampUs:", Long.valueOf(frame.timestampUs()), "hasReachedMaxLength:", Boolean.valueOf(hasReachedMaxLength()), "thread:", Thread.currentThread(), "- gl rendering.");
        this.mDrawer.setTextureTransform(fArr);
        this.mDrawer.draw(frame.timestampUs());
        if (((TextureConfig) this.mConfig).hasOverlay()) {
            ((TextureConfig) this.mConfig).overlayDrawer.render(frame.timestampUs());
        }
        this.mWindow.setPresentationTime(frame.timestampNanos);
        this.mWindow.swapBuffers();
        this.mFramePool.recycle(frame);
        cameraLogger.i("onEvent -", "frameNumber:", Integer.valueOf(this.mFrameNumber), "timestampUs:", Long.valueOf(frame.timestampUs()), "hasReachedMaxLength:", Boolean.valueOf(hasReachedMaxLength()), "thread:", Thread.currentThread(), "- gl rendered.");
    }

    @Override // com.otaliastudios.cameraview.video.encoding.MediaEncoder
    protected void onStopped() {
        super.onStopped();
        this.mFramePool.clear();
        EglWindowSurface eglWindowSurface = this.mWindow;
        if (eglWindowSurface != null) {
            eglWindowSurface.release();
            this.mWindow = null;
        }
        GlTextureDrawer glTextureDrawer = this.mDrawer;
        if (glTextureDrawer != null) {
            glTextureDrawer.release();
            this.mDrawer = null;
        }
        EglCore eglCore = this.mEglCore;
        if (eglCore != null) {
            eglCore.release$library_release();
            this.mEglCore = null;
        }
    }
}
