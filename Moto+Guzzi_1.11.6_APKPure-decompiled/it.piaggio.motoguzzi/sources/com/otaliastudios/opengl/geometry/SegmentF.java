package com.otaliastudios.opengl.geometry;

import android.graphics.PointF;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SegmentF.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\u0006B%\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0000H\u0016J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001b\u0010\u0012\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/otaliastudios/opengl/geometry/SegmentF;", "", "i", "Landroid/graphics/PointF;", "Lcom/otaliastudios/opengl/geometry/PointF;", "j", "(Landroid/graphics/PointF;Landroid/graphics/PointF;)V", "ix", "", "iy", "jx", "jy", "(FFFF)V", "getIx", "()F", "getIy", "getJx", "getJy", "length", "getLength", "length$delegate", "Lkotlin/Lazy;", "intersects", "", "other", "orientation", "", "x", "y", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class SegmentF {
    private final float ix;
    private final float iy;
    private final float jx;
    private final float jy;

    /* JADX INFO: renamed from: length$delegate, reason: from kotlin metadata */
    private final Lazy length;

    public SegmentF(float f, float f2, float f3, float f4) {
        this.ix = f;
        this.iy = f2;
        this.jx = f3;
        this.jy = f4;
        this.length = LazyKt.lazy(new Function0<Float>() { // from class: com.otaliastudios.opengl.geometry.SegmentF$length$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(invoke2());
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final float invoke2() {
                double d = 2;
                return (float) Math.sqrt(((float) Math.pow(this.this$0.getIx() - this.this$0.getJx(), d)) + ((float) Math.pow(this.this$0.getIy() - this.this$0.getJy(), d)));
            }
        });
    }

    public final float getIx() {
        return this.ix;
    }

    public final float getIy() {
        return this.iy;
    }

    public final float getJx() {
        return this.jx;
    }

    public final float getJy() {
        return this.jy;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentF(PointF i, PointF j) {
        this(i.x, i.y, j.x, j.y);
        Intrinsics.checkNotNullParameter(i, "i");
        Intrinsics.checkNotNullParameter(j, "j");
    }

    public final float getLength() {
        return ((Number) this.length.getValue()).floatValue();
    }

    public boolean intersects(SegmentF other) {
        Intrinsics.checkNotNullParameter(other, "other");
        float fMin = Math.min(this.ix, this.jx);
        float fMax = Math.max(this.ix, this.jx);
        float fMin2 = Math.min(other.ix, other.jx);
        float fMax2 = Math.max(other.ix, other.jx);
        if (fMin > fMax2 || fMax < fMin2) {
            return false;
        }
        float fMin3 = Math.min(this.iy, this.jy);
        float fMax3 = Math.max(this.iy, this.jy);
        float fMin4 = Math.min(other.iy, other.jy);
        float fMax4 = Math.max(other.iy, other.jy);
        if (fMin3 > fMax4 || fMax3 < fMin4) {
            return false;
        }
        int iOrientation = orientation(other.ix, other.iy);
        int iOrientation2 = orientation(other.jx, other.jy);
        if (iOrientation > 0 && iOrientation2 > 0) {
            return false;
        }
        if (iOrientation < 0 && iOrientation2 < 0) {
            return false;
        }
        int iOrientation3 = other.orientation(this.ix, this.iy);
        int iOrientation4 = other.orientation(this.jx, this.jy);
        if (iOrientation3 > 0 && iOrientation4 > 0) {
            return false;
        }
        if (iOrientation3 < 0 && iOrientation4 < 0) {
            return false;
        }
        if (iOrientation == 0 && iOrientation2 == 0 && iOrientation3 == 0 && iOrientation4 == 0) {
            if (fMin == fMax2 && fMin3 == fMax4) {
                return false;
            }
            if (fMin == fMax2 && fMax3 == fMin4) {
                return false;
            }
            if (fMax == fMin2 && fMin3 == fMax4) {
                return false;
            }
            return (fMax == fMin2 && fMax3 == fMin4) ? false : true;
        }
        float f = this.ix;
        float f2 = other.ix;
        if (f == f2 && this.iy == other.iy) {
            return false;
        }
        float f3 = this.jx;
        float f4 = other.jx;
        if (f3 == f4 && this.jy == other.jy) {
            return false;
        }
        if (f == f4 && this.iy == other.jy) {
            return false;
        }
        return (f3 == f2 && this.jy == other.iy) ? false : true;
    }

    public final int orientation(float x, float y) {
        float f = this.jx;
        float f2 = f - this.ix;
        float f3 = this.jy;
        return (int) Math.signum((f2 * (y - f3)) - ((f3 - this.iy) * (x - f)));
    }
}
