package com.triggertrap.seekarc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: HalfNeedle.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/triggertrap/seekarc/HalfNeedle;", "Lcom/triggertrap/seekarc/SeekArc;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "leanL4", "Landroid/graphics/Bitmap;", "leanL3", "leanL2", "leanL1", "lean", "leanR1", "leanR2", "leanR3", "leanR4", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "Companion", "seekArc_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HalfNeedle extends SeekArc {
    private static final String TAG = "HalfNeedle";
    private final Bitmap lean;
    private final Bitmap leanL1;
    private final Bitmap leanL2;
    private final Bitmap leanL3;
    private final Bitmap leanL4;
    private final Bitmap leanR1;
    private final Bitmap leanR2;
    private final Bitmap leanR3;
    private final Bitmap leanR4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfNeedle(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_piega_l4);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        this.leanL4 = bitmapDecodeResource;
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_piega_l3);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource2, "decodeResource(...)");
        this.leanL3 = bitmapDecodeResource2;
        Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_piega_l2);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource3, "decodeResource(...)");
        this.leanL2 = bitmapDecodeResource3;
        Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_piega_l1);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource4, "decodeResource(...)");
        this.leanL1 = bitmapDecodeResource4;
        Bitmap bitmapDecodeResource5 = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_piega);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource5, "decodeResource(...)");
        this.lean = bitmapDecodeResource5;
        Bitmap bitmapDecodeResource6 = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_piega_r1);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource6, "decodeResource(...)");
        this.leanR1 = bitmapDecodeResource6;
        Bitmap bitmapDecodeResource7 = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_piega_r2);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource7, "decodeResource(...)");
        this.leanR2 = bitmapDecodeResource7;
        Bitmap bitmapDecodeResource8 = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_piega_r3);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource8, "decodeResource(...)");
        this.leanR3 = bitmapDecodeResource8;
        Bitmap bitmapDecodeResource9 = BitmapFactory.decodeResource(getResources(), R.drawable.bg_path_piega_r4);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource9, "decodeResource(...)");
        this.leanR4 = bitmapDecodeResource9;
    }

    @Override // com.triggertrap.seekarc.SeekArc, android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        String str = TAG;
        Log.d(str, "onDraw: progress " + getProgress());
        int progress = getProgress() - 60;
        if (-999 <= progress && progress < -59) {
            bitmap = this.leanL4;
        } else if (-60 <= progress && progress < -44) {
            bitmap = this.leanL4;
        } else if (-45 <= progress && progress < -29) {
            bitmap = this.leanL3;
        } else if (-30 <= progress && progress < -14) {
            bitmap = this.leanL2;
        } else if (-15 <= progress && progress < -3) {
            bitmap = this.leanL1;
        } else if (-4 <= progress && progress < 5) {
            bitmap = this.lean;
        } else if (4 <= progress && progress < 16) {
            bitmap = this.leanR1;
        } else if (15 <= progress && progress < 31) {
            bitmap = this.leanR2;
        } else if (30 <= progress && progress < 46) {
            bitmap = this.leanR3;
        } else if (45 <= progress && progress < 61) {
            bitmap = this.leanR4;
        } else if (60 <= progress && progress < 1000) {
            bitmap = this.leanR4;
        } else {
            bitmap = this.lean;
        }
        canvas.drawBitmap(bitmap, (Rect) null, getMArcRect(), (Paint) null);
        if (getMEnabled()) {
            double mProgressSweep = ((int) getMProgressSweep()) + getMStartAngle() + getMRotation() + 90;
            setMThumbXPos((int) (((double) (getMArcRadius() - 40)) * Math.cos(Math.toRadians(mProgressSweep))));
            setMThumbYPos((int) (((double) (getMArcRadius() - 40)) * Math.sin(Math.toRadians(mProgressSweep))));
            canvas.translate(getMTranslateX() - getMThumbXPos(), getMTranslateY() - getMThumbYPos());
            Log.d(str, "onDraw: rotationAngle " + (getMProgress() - 60));
            canvas.rotate((float) (getMProgress() - 60));
            Drawable mThumb = getMThumb();
            Intrinsics.checkNotNull(mThumb);
            mThumb.draw(canvas);
        }
    }
}
