package com.otaliastudios.cameraview.internal;

import android.opengl.GLES20;
import com.otaliastudios.cameraview.CameraLogger;
import com.otaliastudios.cameraview.filter.Filter;
import com.otaliastudios.cameraview.filter.NoFilter;
import com.otaliastudios.opengl.core.Egloo;
import com.otaliastudios.opengl.program.GlProgram;
import com.otaliastudios.opengl.texture.GlTexture;

/* JADX INFO: loaded from: classes4.dex */
public class GlTextureDrawer {
    private static final int TEXTURE_TARGET = 36197;
    private static final int TEXTURE_UNIT = 33984;
    private Filter mFilter;
    private Filter mPendingFilter;
    private int mProgramHandle;
    private final GlTexture mTexture;
    private float[] mTextureTransform;
    private static final String TAG = "GlTextureDrawer";
    private static final CameraLogger LOG = CameraLogger.create(TAG);

    public GlTextureDrawer() {
        this(new GlTexture(TEXTURE_UNIT, TEXTURE_TARGET));
    }

    public GlTextureDrawer(int i) {
        this(new GlTexture(TEXTURE_UNIT, TEXTURE_TARGET, Integer.valueOf(i)));
    }

    public GlTextureDrawer(GlTexture glTexture) {
        this.mTextureTransform = (float[]) Egloo.IDENTITY_MATRIX.clone();
        this.mFilter = new NoFilter();
        this.mPendingFilter = null;
        this.mProgramHandle = -1;
        this.mTexture = glTexture;
    }

    public void setFilter(Filter filter) {
        this.mPendingFilter = filter;
    }

    public GlTexture getTexture() {
        return this.mTexture;
    }

    public float[] getTextureTransform() {
        return this.mTextureTransform;
    }

    public void setTextureTransform(float[] fArr) {
        this.mTextureTransform = fArr;
    }

    public void draw(long j) {
        if (this.mPendingFilter != null) {
            release();
            this.mFilter = this.mPendingFilter;
            this.mPendingFilter = null;
        }
        if (this.mProgramHandle == -1) {
            int iCreate = GlProgram.create(this.mFilter.getVertexShader(), this.mFilter.getFragmentShader());
            this.mProgramHandle = iCreate;
            this.mFilter.onCreate(iCreate);
            Egloo.checkGlError("program creation");
        }
        GLES20.glUseProgram(this.mProgramHandle);
        Egloo.checkGlError("glUseProgram(handle)");
        this.mTexture.bind();
        this.mFilter.draw(j, this.mTextureTransform);
        this.mTexture.unbind();
        GLES20.glUseProgram(0);
        Egloo.checkGlError("glUseProgram(0)");
    }

    public void release() {
        if (this.mProgramHandle == -1) {
            return;
        }
        this.mFilter.onDestroy();
        GLES20.glDeleteProgram(this.mProgramHandle);
        this.mProgramHandle = -1;
    }
}
