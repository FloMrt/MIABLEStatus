package com.triggertrap.seekarc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SeekArcImage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014¨\u0006\r"}, d2 = {"Lcom/triggertrap/seekarc/SeekArcImage;", "Lcom/triggertrap/seekarc/SeekArc;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "Companion", "seekArc_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeekArcImage extends SeekArc {
    private static final String TAG = "SeekArcImage";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekArcImage(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    @Override // com.triggertrap.seekarc.SeekArc, android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int mStartAngle = getMStartAngle() + getMAngleOffset() + getMRotation();
        float mProgressSweep = getMProgressSweep();
        Paint mProgressPaint = getMProgressPaint();
        Intrinsics.checkNotNull(mProgressPaint);
        canvas.drawArc(getMArcRect(), mStartAngle, mProgressSweep, false, mProgressPaint);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_potenzamotore_no_padding);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        canvas.drawBitmap(bitmapDecodeResource, (Rect) null, getMArcRect(), (Paint) null);
        if (getMEnabled()) {
            canvas.translate(getMTranslateX() - getMThumbXPos(), getMTranslateY() - getMThumbYPos());
            Drawable mThumb = getMThumb();
            Intrinsics.checkNotNull(mThumb);
            mThumb.draw(canvas);
        }
    }
}
