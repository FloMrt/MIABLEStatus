package com.otaliastudios.cameraview.filter;

import android.opengl.GLES20;
import com.otaliastudios.cameraview.size.Size;
import com.otaliastudios.opengl.core.Egloo;
import com.otaliastudios.opengl.program.GlProgram;
import com.otaliastudios.opengl.program.GlTextureProgram;
import com.otaliastudios.opengl.texture.GlFramebuffer;
import com.otaliastudios.opengl.texture.GlTexture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MultiFilter implements Filter, OneParameterFilter, TwoParameterFilter {
    final List<Filter> filters;
    private final Object lock;
    private float parameter1;
    private float parameter2;
    private Size size;
    final Map<Filter, State> states;

    @Override // com.otaliastudios.cameraview.filter.Filter
    public void onCreate(int i) {
    }

    static class State {
        boolean isProgramCreated = false;
        boolean isFramebufferCreated = false;
        private boolean sizeChanged = false;
        Size size = null;
        private int programHandle = -1;
        private GlFramebuffer outputFramebuffer = null;
        private GlTexture outputTexture = null;

        State() {
        }
    }

    public MultiFilter(Filter... filterArr) {
        this(Arrays.asList(filterArr));
    }

    public MultiFilter(Collection<Filter> collection) {
        this.filters = new ArrayList();
        this.states = new HashMap();
        this.lock = new Object();
        this.size = null;
        this.parameter1 = 0.0f;
        this.parameter2 = 0.0f;
        Iterator<Filter> it2 = collection.iterator();
        while (it2.hasNext()) {
            addFilter(it2.next());
        }
    }

    public void addFilter(Filter filter) {
        if (filter instanceof MultiFilter) {
            Iterator<Filter> it2 = ((MultiFilter) filter).filters.iterator();
            while (it2.hasNext()) {
                addFilter(it2.next());
            }
        } else {
            synchronized (this.lock) {
                if (!this.filters.contains(filter)) {
                    this.filters.add(filter);
                    this.states.put(filter, new State());
                }
            }
        }
    }

    private void maybeCreateProgram(Filter filter, boolean z, boolean z2) {
        String strReplace;
        State state = this.states.get(filter);
        if (state.isProgramCreated) {
            return;
        }
        state.isProgramCreated = true;
        if (z) {
            strReplace = filter.getFragmentShader();
        } else {
            strReplace = filter.getFragmentShader().replace("samplerExternalOES ", "sampler2D ");
        }
        state.programHandle = GlProgram.create(filter.getVertexShader(), strReplace);
        filter.onCreate(state.programHandle);
    }

    private void maybeDestroyProgram(Filter filter) {
        State state = this.states.get(filter);
        if (state.isProgramCreated) {
            state.isProgramCreated = false;
            filter.onDestroy();
            GLES20.glDeleteProgram(state.programHandle);
            state.programHandle = -1;
        }
    }

    private void maybeCreateFramebuffer(Filter filter, boolean z, boolean z2) {
        State state = this.states.get(filter);
        if (z2) {
            state.sizeChanged = false;
            return;
        }
        if (state.sizeChanged) {
            maybeDestroyFramebuffer(filter);
            state.sizeChanged = false;
        }
        if (state.isFramebufferCreated) {
            return;
        }
        state.isFramebufferCreated = true;
        state.outputTexture = new GlTexture(33984, 3553, state.size.getWidth(), state.size.getHeight());
        state.outputFramebuffer = new GlFramebuffer();
        state.outputFramebuffer.attach(state.outputTexture);
    }

    private void maybeDestroyFramebuffer(Filter filter) {
        State state = this.states.get(filter);
        if (state.isFramebufferCreated) {
            state.isFramebufferCreated = false;
            state.outputFramebuffer.release();
            state.outputFramebuffer = null;
            state.outputTexture.release();
            state.outputTexture = null;
        }
    }

    private void maybeSetSize(Filter filter) {
        State state = this.states.get(filter);
        Size size = this.size;
        if (size == null || size.equals(state.size)) {
            return;
        }
        state.size = this.size;
        state.sizeChanged = true;
        filter.setSize(this.size.getWidth(), this.size.getHeight());
    }

    @Override // com.otaliastudios.cameraview.filter.Filter
    public String getVertexShader() {
        return GlTextureProgram.SIMPLE_VERTEX_SHADER;
    }

    @Override // com.otaliastudios.cameraview.filter.Filter
    public String getFragmentShader() {
        return GlTextureProgram.SIMPLE_FRAGMENT_SHADER;
    }

    @Override // com.otaliastudios.cameraview.filter.Filter
    public void onDestroy() {
        synchronized (this.lock) {
            for (Filter filter : this.filters) {
                maybeDestroyFramebuffer(filter);
                maybeDestroyProgram(filter);
            }
        }
    }

    @Override // com.otaliastudios.cameraview.filter.Filter
    public void setSize(int i, int i2) {
        this.size = new Size(i, i2);
        synchronized (this.lock) {
            Iterator<Filter> it2 = this.filters.iterator();
            while (it2.hasNext()) {
                maybeSetSize(it2.next());
            }
        }
    }

    @Override // com.otaliastudios.cameraview.filter.Filter
    public void draw(long j, float[] fArr) {
        synchronized (this.lock) {
            int i = 0;
            while (i < this.filters.size()) {
                boolean z = true;
                boolean z2 = i == 0;
                if (i != this.filters.size() - 1) {
                    z = false;
                }
                Filter filter = this.filters.get(i);
                State state = this.states.get(filter);
                maybeSetSize(filter);
                maybeCreateProgram(filter, z2, z);
                maybeCreateFramebuffer(filter, z2, z);
                GLES20.glUseProgram(state.programHandle);
                if (!z) {
                    state.outputFramebuffer.bind();
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    GLES20.glBindFramebuffer(36160, 0);
                }
                if (z2) {
                    filter.draw(j, fArr);
                } else {
                    filter.draw(j, Egloo.IDENTITY_MATRIX);
                }
                if (!z) {
                    state.outputTexture.bind();
                } else {
                    GLES20.glBindTexture(3553, 0);
                    GLES20.glActiveTexture(33984);
                }
                GLES20.glUseProgram(0);
                i++;
            }
        }
    }

    @Override // com.otaliastudios.cameraview.filter.Filter
    public Filter copy() {
        MultiFilter multiFilter;
        synchronized (this.lock) {
            multiFilter = new MultiFilter(new Filter[0]);
            Size size = this.size;
            if (size != null) {
                multiFilter.setSize(size.getWidth(), this.size.getHeight());
            }
            Iterator<Filter> it2 = this.filters.iterator();
            while (it2.hasNext()) {
                multiFilter.addFilter(it2.next().copy());
            }
        }
        return multiFilter;
    }

    @Override // com.otaliastudios.cameraview.filter.OneParameterFilter
    public void setParameter1(float f) {
        this.parameter1 = f;
        synchronized (this.lock) {
            for (Filter filter : this.filters) {
                if (filter instanceof OneParameterFilter) {
                    ((OneParameterFilter) filter).setParameter1(f);
                }
            }
        }
    }

    @Override // com.otaliastudios.cameraview.filter.TwoParameterFilter
    public void setParameter2(float f) {
        this.parameter2 = f;
        synchronized (this.lock) {
            for (Filter filter : this.filters) {
                if (filter instanceof TwoParameterFilter) {
                    ((TwoParameterFilter) filter).setParameter2(f);
                }
            }
        }
    }

    @Override // com.otaliastudios.cameraview.filter.OneParameterFilter
    public float getParameter1() {
        return this.parameter1;
    }

    @Override // com.otaliastudios.cameraview.filter.TwoParameterFilter
    public float getParameter2() {
        return this.parameter2;
    }
}
