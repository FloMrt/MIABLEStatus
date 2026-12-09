package com.otaliastudios.opengl.draw;

import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Gl2dDrawable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\nj\u0002`\u000bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/otaliastudios/opengl/draw/Gl2dDrawable;", "Lcom/otaliastudios/opengl/draw/GlDrawable;", "()V", "coordsPerVertex", "", "getCoordsPerVertex", "()I", "getBounds", "", "rect", "Landroid/graphics/RectF;", "Lcom/otaliastudios/opengl/geometry/RectF;", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class Gl2dDrawable extends GlDrawable {
    private final int coordsPerVertex = 2;

    @Override // com.otaliastudios.opengl.draw.GlDrawable
    public final int getCoordsPerVertex() {
        return this.coordsPerVertex;
    }

    public final void getBounds(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        float fMax = -3.4028235E38f;
        float fMin = Float.MAX_VALUE;
        int i = 0;
        float fMax2 = -3.4028235E38f;
        float fMin2 = Float.MAX_VALUE;
        while (getVertexArray().hasRemaining()) {
            float f = getVertexArray().get();
            if (i % 2 == 0) {
                fMin2 = Math.min(fMin2, f);
                fMax2 = Math.max(fMax2, f);
            } else {
                fMax = Math.max(fMax, f);
                fMin = Math.min(fMin, f);
            }
            i++;
        }
        getVertexArray().rewind();
        rect.set(fMin2, fMax, fMax2, fMin);
    }
}
