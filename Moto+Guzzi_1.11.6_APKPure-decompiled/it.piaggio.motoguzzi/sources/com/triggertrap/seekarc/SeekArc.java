package com.triggertrap.seekarc;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: SeekArc.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0016\u0018\u0000 \u009d\u00012\u00020\u0001:\u0004\u009c\u0001\u009d\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\"\u0010y\u001a\u00020z2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010{\u001a\u00020z2\u0006\u0010|\u001a\u00020}H\u0014J\u0019\u0010~\u001a\u00020z2\u0006\u0010\u007f\u001a\u00020\n2\u0007\u0010\u0080\u0001\u001a\u00020\nH\u0014J\u0013\u0010\u0081\u0001\u001a\u00020(2\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0016J\t\u0010\u0084\u0001\u001a\u00020zH\u0014J\t\u0010\u0085\u0001\u001a\u00020zH\u0002J\t\u0010\u0086\u0001\u001a\u00020zH\u0002J\u0013\u0010\u0087\u0001\u001a\u00020z2\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0002J\u001b\u0010\u0088\u0001\u001a\u00020(2\u0007\u0010\u0089\u0001\u001a\u0002072\u0007\u0010\u008a\u0001\u001a\u000207H\u0002J\u001b\u0010\u008b\u0001\u001a\u00020T2\u0007\u0010\u0089\u0001\u001a\u0002072\u0007\u0010\u008a\u0001\u001a\u000207H\u0002J\u0012\u0010\u008c\u0001\u001a\u00020\n2\u0007\u0010\u008d\u0001\u001a\u00020TH\u0002J\t\u0010\u008e\u0001\u001a\u000207H\u0002J\u001a\u0010\u008f\u0001\u001a\u00020z2\u0006\u0010`\u001a\u00020\n2\u0007\u0010\u0090\u0001\u001a\u00020(H\u0002J\t\u0010\u0091\u0001\u001a\u00020zH\u0004J\u001a\u0010\u0092\u0001\u001a\u00020z2\u0006\u0010`\u001a\u00020\n2\u0007\u0010\u0090\u0001\u001a\u00020(H\u0014J\u0010\u0010\u0093\u0001\u001a\u00020z2\u0007\u0010\u0094\u0001\u001a\u00020WJ\u0010\u0010\u0095\u0001\u001a\u00020z2\u0007\u0010\u0096\u0001\u001a\u00020(J\u0010\u0010\u0097\u0001\u001a\u00020z2\u0007\u0010\u0096\u0001\u001a\u00020(J\t\u0010\u0096\u0001\u001a\u00020(H\u0016J\u0012\u0010\u0098\u0001\u001a\u00020z2\u0007\u0010\u0099\u0001\u001a\u00020(H\u0016J\u0010\u0010\u009a\u0001\u001a\u00020z2\u0007\u0010\u009b\u0001\u001a\u00020\u0010R\u0014\u0010\f\u001a\u00020\nX\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0018R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010\u0018R\u001a\u0010!\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010\u0018R\u001a\u0010$\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010\u0018R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020(X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R\u001a\u00100\u001a\u00020(X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010+\"\u0004\b2\u0010-R\u001a\u00103\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u000e\"\u0004\b5\u0010\u0018R\u001a\u00106\u001a\u000207X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020=X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010B\u001a\u0004\u0018\u00010AX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u000e\"\u0004\bI\u0010\u0018R\u001a\u0010J\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u000e\"\u0004\bL\u0010\u0018R\u001a\u0010M\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u000e\"\u0004\bO\u0010\u0018R\u001a\u0010P\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u000e\"\u0004\bR\u0010\u0018R\u000e\u0010S\u001a\u00020TX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010V\u001a\u0004\u0018\u00010WX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u000e\u0010\\\u001a\u00020]X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020_X\u0082.¢\u0006\u0002\n\u0000R$\u0010`\u001a\u00020\n2\u0006\u0010`\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010\u000e\"\u0004\bb\u0010\u0018R$\u0010c\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010\u000e\"\u0004\be\u0010\u0018R$\u0010f\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010\u000e\"\u0004\bh\u0010\u0018R$\u0010i\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010\u000e\"\u0004\bk\u0010\u0018R$\u0010l\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010\u000e\"\u0004\bn\u0010\u0018R$\u0010o\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bp\u0010\u000e\"\u0004\bq\u0010\u0018R$\u0010s\u001a\u00020\n2\u0006\u0010r\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010\u000e\"\u0004\bu\u0010\u0018R$\u0010v\u001a\u00020\n2\u0006\u0010r\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u0010\u000e\"\u0004\bx\u0010\u0018¨\u0006\u009e\u0001"}, d2 = {"Lcom/triggertrap/seekarc/SeekArc;", "Landroid/view/View;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAngleOffset", "getMAngleOffset", "()I", "mThumb", "Landroid/graphics/drawable/Drawable;", "getMThumb", "()Landroid/graphics/drawable/Drawable;", "setMThumb", "(Landroid/graphics/drawable/Drawable;)V", XmlMetadataConstants.EDM_PROPERTY_MAX_LENGTH_MAX_VALUE_LOWERCASE, "getMax", "setMax", "(I)V", "mProgress", "getMProgress", "setMProgress", "mProgressWidth", "mArcWidth", "mStartAngle", "getMStartAngle", "setMStartAngle", "mSweepAngle", "getMSweepAngle", "setMSweepAngle", "mRotation", "getMRotation", "setMRotation", "mRoundedEdges", "", "mTouchInside", "getMTouchInside", "()Z", "setMTouchInside", "(Z)V", "isClockwise", "setClockwise", "mEnabled", "getMEnabled", "setMEnabled", "mArcRadius", "getMArcRadius", "setMArcRadius", "mProgressSweep", "", "getMProgressSweep", "()F", "setMProgressSweep", "(F)V", "mArcRect", "Landroid/graphics/RectF;", "getMArcRect", "()Landroid/graphics/RectF;", "mArcPaint", "Landroid/graphics/Paint;", "mProgressPaint", "getMProgressPaint", "()Landroid/graphics/Paint;", "setMProgressPaint", "(Landroid/graphics/Paint;)V", "mTranslateX", "getMTranslateX", "setMTranslateX", "mTranslateY", "getMTranslateY", "setMTranslateY", "mThumbXPos", "getMThumbXPos", "setMThumbXPos", "mThumbYPos", "getMThumbYPos", "setMThumbYPos", "mTouchAngle", "", "mTouchIgnoreRadius", "mOnSeekArcChangeListener", "Lcom/triggertrap/seekarc/SeekArc$OnSeekArcChangeListener;", "getMOnSeekArcChangeListener", "()Lcom/triggertrap/seekarc/SeekArc$OnSeekArcChangeListener;", "setMOnSeekArcChangeListener", "(Lcom/triggertrap/seekarc/SeekArc$OnSeekArcChangeListener;)V", "positions", "", "colors", "", "progress", "getProgress", "setProgress", "progressWidth", "getProgressWidth", "setProgressWidth", "arcWidth", "getArcWidth", "setArcWidth", "arcRotation", "getArcRotation", "setArcRotation", "startAngle", "getStartAngle", "setStartAngle", "sweepAngle", "getSweepAngle", "setSweepAngle", TypedValues.Custom.S_COLOR, "progressColor", "getProgressColor", "setProgressColor", "arcColor", "getArcColor", "setArcColor", "init", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "drawableStateChanged", "onStartTrackingTouch", "onStopTrackingTouch", "updateOnTouch", "ignoreTouch", "xPos", "yPos", "getTouchDegrees", "getProgressForAngle", "angle", "valuePerDegree", "onProgressRefresh", "fromUser", "updateThumbPosition", "updateProgress", "setOnSeekArcChangeListener", "l", "setRoundedEdges", "isEnabled", "setTouchInSide", "setEnabled", "enabled", "setThumb", "drawable", "OnSeekArcChangeListener", "Companion", "seekArc_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SeekArc extends View {
    private int[] colors;
    private boolean isClockwise;
    private final int mAngleOffset;
    private Paint mArcPaint;
    private int mArcRadius;
    private final RectF mArcRect;
    private int mArcWidth;
    private boolean mEnabled;
    private OnSeekArcChangeListener mOnSeekArcChangeListener;
    private int mProgress;
    private Paint mProgressPaint;
    private float mProgressSweep;
    private int mProgressWidth;
    private int mRotation;
    private boolean mRoundedEdges;
    private int mStartAngle;
    private int mSweepAngle;
    private Drawable mThumb;
    private int mThumbXPos;
    private int mThumbYPos;
    private double mTouchAngle;
    private float mTouchIgnoreRadius;
    private boolean mTouchInside;
    private int mTranslateX;
    private int mTranslateY;
    private int max;
    private float[] positions;
    private static final String TAG = "SeekArc";
    private static final int INVALID_PROGRESS_VALUE = -1;

    /* JADX INFO: compiled from: SeekArc.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/triggertrap/seekarc/SeekArc$OnSeekArcChangeListener;", "", "onProgressChanged", "", "seekArc", "Lcom/triggertrap/seekarc/SeekArc;", "progress", "", "fromUser", "", "onStartTrackingTouch", "onStopTrackingTouch", "seekArc_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnSeekArcChangeListener {
        void onProgressChanged(SeekArc seekArc, int progress, boolean fromUser);

        void onStartTrackingTouch(SeekArc seekArc);

        void onStopTrackingTouch(SeekArc seekArc);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    protected final int getMAngleOffset() {
        return this.mAngleOffset;
    }

    protected final Drawable getMThumb() {
        return this.mThumb;
    }

    protected final void setMThumb(Drawable drawable) {
        this.mThumb = drawable;
    }

    public final int getMax() {
        return this.max;
    }

    public final void setMax(int i) {
        this.max = i;
    }

    protected final int getMProgress() {
        return this.mProgress;
    }

    protected final void setMProgress(int i) {
        this.mProgress = i;
    }

    protected final int getMStartAngle() {
        return this.mStartAngle;
    }

    protected final void setMStartAngle(int i) {
        this.mStartAngle = i;
    }

    protected final int getMSweepAngle() {
        return this.mSweepAngle;
    }

    protected final void setMSweepAngle(int i) {
        this.mSweepAngle = i;
    }

    protected final int getMRotation() {
        return this.mRotation;
    }

    protected final void setMRotation(int i) {
        this.mRotation = i;
    }

    protected final boolean getMTouchInside() {
        return this.mTouchInside;
    }

    protected final void setMTouchInside(boolean z) {
        this.mTouchInside = z;
    }

    /* JADX INFO: renamed from: isClockwise, reason: from getter */
    public final boolean getIsClockwise() {
        return this.isClockwise;
    }

    public final void setClockwise(boolean z) {
        this.isClockwise = z;
    }

    protected final boolean getMEnabled() {
        return this.mEnabled;
    }

    protected final void setMEnabled(boolean z) {
        this.mEnabled = z;
    }

    protected final int getMArcRadius() {
        return this.mArcRadius;
    }

    protected final void setMArcRadius(int i) {
        this.mArcRadius = i;
    }

    protected final float getMProgressSweep() {
        return this.mProgressSweep;
    }

    protected final void setMProgressSweep(float f) {
        this.mProgressSweep = f;
    }

    protected final RectF getMArcRect() {
        return this.mArcRect;
    }

    protected final Paint getMProgressPaint() {
        return this.mProgressPaint;
    }

    protected final void setMProgressPaint(Paint paint) {
        this.mProgressPaint = paint;
    }

    protected final int getMTranslateX() {
        return this.mTranslateX;
    }

    protected final void setMTranslateX(int i) {
        this.mTranslateX = i;
    }

    protected final int getMTranslateY() {
        return this.mTranslateY;
    }

    protected final void setMTranslateY(int i) {
        this.mTranslateY = i;
    }

    protected final int getMThumbXPos() {
        return this.mThumbXPos;
    }

    protected final void setMThumbXPos(int i) {
        this.mThumbXPos = i;
    }

    protected final int getMThumbYPos() {
        return this.mThumbYPos;
    }

    protected final void setMThumbYPos(int i) {
        this.mThumbYPos = i;
    }

    protected final OnSeekArcChangeListener getMOnSeekArcChangeListener() {
        return this.mOnSeekArcChangeListener;
    }

    protected final void setMOnSeekArcChangeListener(OnSeekArcChangeListener onSeekArcChangeListener) {
        this.mOnSeekArcChangeListener = onSeekArcChangeListener;
    }

    public final int getProgress() {
        return this.mProgress;
    }

    public final void setProgress(int i) {
        updateProgress(i, false);
    }

    /* JADX INFO: renamed from: getProgressWidth, reason: from getter */
    public final int getMProgressWidth() {
        return this.mProgressWidth;
    }

    public final void setProgressWidth(int i) {
        this.mProgressWidth = i;
        Paint paint = this.mProgressPaint;
        Intrinsics.checkNotNull(paint);
        paint.setStrokeWidth(i);
    }

    /* JADX INFO: renamed from: getArcWidth, reason: from getter */
    public final int getMArcWidth() {
        return this.mArcWidth;
    }

    public final void setArcWidth(int i) {
        this.mArcWidth = i;
        Paint paint = this.mArcPaint;
        Intrinsics.checkNotNull(paint);
        paint.setStrokeWidth(i);
    }

    /* JADX INFO: renamed from: getArcRotation, reason: from getter */
    public final int getMRotation() {
        return this.mRotation;
    }

    public final void setArcRotation(int i) {
        this.mRotation = i;
        updateThumbPosition();
    }

    public final int getStartAngle() {
        return this.mStartAngle;
    }

    public final void setStartAngle(int i) {
        this.mStartAngle = i;
        updateThumbPosition();
    }

    public final int getSweepAngle() {
        return this.mSweepAngle;
    }

    public final void setSweepAngle(int i) {
        this.mSweepAngle = i;
        updateThumbPosition();
    }

    public final int getProgressColor() {
        Paint paint = this.mProgressPaint;
        Intrinsics.checkNotNull(paint);
        return paint.getColor();
    }

    public final void setProgressColor(int i) {
        Paint paint = this.mProgressPaint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(i);
        invalidate();
    }

    public final int getArcColor() {
        Paint paint = this.mArcPaint;
        Intrinsics.checkNotNull(paint);
        return paint.getColor();
    }

    public final void setArcColor(int i) {
        Paint paint = this.mArcPaint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(i);
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekArc(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mAngleOffset = -90;
        this.max = 100;
        this.mProgressWidth = 4;
        this.mArcWidth = 2;
        this.mSweepAngle = 360;
        this.mTouchInside = true;
        this.isClockwise = true;
        this.mEnabled = true;
        this.mArcRect = new RectF();
        init(context, null, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekArc(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.mAngleOffset = -90;
        this.max = 100;
        this.mProgressWidth = 4;
        this.mArcWidth = 2;
        this.mSweepAngle = 360;
        this.mTouchInside = true;
        this.isClockwise = true;
        this.mEnabled = true;
        this.mArcRect = new RectF();
        init(context, attrs, R.attr.seekArcStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekArc(Context context, AttributeSet attrs, int i) {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.mAngleOffset = -90;
        this.max = 100;
        this.mProgressWidth = 4;
        this.mArcWidth = 2;
        this.mSweepAngle = 360;
        this.mTouchInside = true;
        this.isClockwise = true;
        this.mEnabled = true;
        this.mArcRect = new RectF();
        init(context, attrs, i);
    }

    private final void init(Context context, AttributeSet attrs, int defStyle) {
        Log.d(TAG, "Initialising SeekArc");
        Resources resources = getResources();
        float f = context.getResources().getDisplayMetrics().density;
        int color = resources.getColor(R.color.progress_gray);
        int color2 = resources.getColor(R.color.default_blue_light);
        this.mThumb = resources.getDrawable(R.drawable.seek_arc_control_selector);
        this.mProgressWidth = (int) (this.mProgressWidth * f);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.SeekArc, defStyle, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.SeekArc_arcProgressIndicatorDrawable);
            if (drawable != null) {
                this.mThumb = drawable;
            }
            Drawable drawable2 = this.mThumb;
            Intrinsics.checkNotNull(drawable2);
            int intrinsicHeight = drawable2.getIntrinsicHeight() / 2;
            Drawable drawable3 = this.mThumb;
            Intrinsics.checkNotNull(drawable3);
            int intrinsicWidth = drawable3.getIntrinsicWidth() / 2;
            Drawable drawable4 = this.mThumb;
            Intrinsics.checkNotNull(drawable4);
            drawable4.setBounds(-intrinsicWidth, -intrinsicHeight, intrinsicWidth, intrinsicHeight);
            this.max = typedArrayObtainStyledAttributes.getInteger(R.styleable.SeekArc_max, this.max);
            this.mProgress = typedArrayObtainStyledAttributes.getInteger(R.styleable.SeekArc_arcProgress, this.mProgress);
            this.mProgressWidth = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.SeekArc_arcProgressWidth, this.mProgressWidth);
            this.mArcWidth = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.SeekArc_arcWidth, this.mArcWidth);
            this.mStartAngle = typedArrayObtainStyledAttributes.getInt(R.styleable.SeekArc_startAngle, this.mStartAngle);
            this.mSweepAngle = typedArrayObtainStyledAttributes.getInt(R.styleable.SeekArc_sweepAngle, this.mSweepAngle);
            this.mRotation = typedArrayObtainStyledAttributes.getInt(R.styleable.SeekArc_rotation, this.mRotation);
            this.mRoundedEdges = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SeekArc_roundEdges, this.mRoundedEdges);
            this.mTouchInside = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SeekArc_touchInside, this.mTouchInside);
            this.isClockwise = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SeekArc_clockwise, this.isClockwise);
            this.mEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SeekArc_enabled, this.mEnabled);
            color = typedArrayObtainStyledAttributes.getColor(R.styleable.SeekArc_arcColor, color);
            color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.SeekArc_arcProgressColor, color2);
            typedArrayObtainStyledAttributes.recycle();
        }
        int i = this.mProgress;
        int i2 = this.max;
        if (i > i2) {
            i = i2;
        }
        this.mProgress = i;
        if (i < 0) {
            i = 0;
        }
        this.mProgress = i;
        int i3 = this.mSweepAngle;
        if (i3 > 360) {
            i3 = 360;
        }
        this.mSweepAngle = i3;
        if (i3 < 0) {
            i3 = 0;
        }
        this.mSweepAngle = i3;
        this.mProgressSweep = (i / i2) * i3;
        int i4 = this.mStartAngle;
        if (i4 > 360) {
            i4 = 0;
        }
        this.mStartAngle = i4;
        this.mStartAngle = i4 >= 0 ? i4 : 0;
        Paint paint = new Paint();
        this.mArcPaint = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(color);
        Paint paint2 = this.mArcPaint;
        Intrinsics.checkNotNull(paint2);
        paint2.setAntiAlias(true);
        Paint paint3 = this.mArcPaint;
        Intrinsics.checkNotNull(paint3);
        paint3.setStyle(Paint.Style.STROKE);
        Paint paint4 = this.mArcPaint;
        Intrinsics.checkNotNull(paint4);
        paint4.setStrokeWidth(this.mArcWidth);
        this.colors = new int[]{Color.parseColor("#3C3C3F41"), Color.parseColor("#1AFF2323"), Color.parseColor("#33FF2323"), Color.parseColor("#4DFF2323"), Color.parseColor("#66FF2323"), Color.parseColor("#80FF2323"), Color.parseColor("#99FF2323"), Color.parseColor("#B3FF2323"), Color.parseColor("#CCFF2323"), Color.parseColor("#E6FF2323"), Color.parseColor("#FFFF2323")};
        this.positions = new float[]{0.0f, 0.1f, 0.2f, 0.3f, 0.4f, 0.5f, 0.6f, 0.7f, 0.8f, 0.9f, 1.0f};
        Paint paint5 = new Paint();
        this.mProgressPaint = paint5;
        Intrinsics.checkNotNull(paint5);
        paint5.setColor(color2);
        Paint paint6 = this.mProgressPaint;
        Intrinsics.checkNotNull(paint6);
        paint6.setAntiAlias(true);
        Paint paint7 = this.mProgressPaint;
        Intrinsics.checkNotNull(paint7);
        paint7.setStyle(Paint.Style.STROKE);
        Paint paint8 = this.mProgressPaint;
        Intrinsics.checkNotNull(paint8);
        paint8.setStrokeWidth(this.mProgressWidth);
        if (this.mRoundedEdges) {
            Paint paint9 = this.mArcPaint;
            Intrinsics.checkNotNull(paint9);
            paint9.setStrokeCap(Paint.Cap.ROUND);
            Paint paint10 = this.mProgressPaint;
            Intrinsics.checkNotNull(paint10);
            paint10.setStrokeCap(Paint.Cap.ROUND);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.isClockwise) {
            canvas.scale(-1.0f, 1.0f, this.mArcRect.centerX(), this.mArcRect.centerY());
        }
        int i = this.mStartAngle + this.mAngleOffset + this.mRotation;
        int i2 = this.mSweepAngle;
        float f = i;
        Paint paint = this.mArcPaint;
        Intrinsics.checkNotNull(paint);
        canvas.drawArc(this.mArcRect, f, i2, false, paint);
        RectF rectF = this.mArcRect;
        float f2 = this.mProgressSweep;
        Paint paint2 = this.mProgressPaint;
        Intrinsics.checkNotNull(paint2);
        canvas.drawArc(rectF, f, f2, false, paint2);
        if (this.mEnabled) {
            canvas.translate(this.mTranslateX - this.mThumbXPos, this.mTranslateY - this.mThumbYPos);
            Drawable drawable = this.mThumb;
            Intrinsics.checkNotNull(drawable);
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int defaultSize = View.getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec);
        int defaultSize2 = View.getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec);
        int iMin = Math.min(defaultSize2, defaultSize);
        this.mTranslateX = (int) (defaultSize2 * 0.5f);
        this.mTranslateY = (int) (defaultSize * 0.5f);
        int paddingLeft = iMin - getPaddingLeft();
        int i = paddingLeft / 2;
        this.mArcRadius = i;
        float f = (defaultSize / 2) - i;
        float f2 = (defaultSize2 / 2) - i;
        float f3 = paddingLeft;
        this.mArcRect.set(f2, f, f2 + f3, f3 + f);
        double d = ((int) this.mProgressSweep) + this.mStartAngle + this.mRotation + 90;
        this.mThumbXPos = (int) (((double) this.mArcRadius) * Math.cos(Math.toRadians(d)));
        this.mThumbYPos = (int) (((double) this.mArcRadius) * Math.sin(Math.toRadians(d)));
        setTouchInSide(this.mTouchInside);
        invalidate();
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mThumb;
        if (drawable != null) {
            Intrinsics.checkNotNull(drawable);
            if (drawable.isStateful()) {
                int[] drawableState = getDrawableState();
                Drawable drawable2 = this.mThumb;
                Intrinsics.checkNotNull(drawable2);
                drawable2.setState(drawableState);
            }
        }
        invalidate();
    }

    private final void onStartTrackingTouch() {
        OnSeekArcChangeListener onSeekArcChangeListener = this.mOnSeekArcChangeListener;
        if (onSeekArcChangeListener != null) {
            Intrinsics.checkNotNull(onSeekArcChangeListener);
            onSeekArcChangeListener.onStartTrackingTouch(this);
        }
    }

    private final void onStopTrackingTouch() {
        OnSeekArcChangeListener onSeekArcChangeListener = this.mOnSeekArcChangeListener;
        if (onSeekArcChangeListener != null) {
            Intrinsics.checkNotNull(onSeekArcChangeListener);
            onSeekArcChangeListener.onStopTrackingTouch(this);
        }
    }

    private final void updateOnTouch(MotionEvent event) {
        if (ignoreTouch(event.getX(), event.getY())) {
            return;
        }
        setPressed(true);
        double touchDegrees = getTouchDegrees(event.getX(), event.getY());
        this.mTouchAngle = touchDegrees;
        onProgressRefresh(getProgressForAngle(touchDegrees), true);
    }

    private final boolean ignoreTouch(float xPos, float yPos) {
        float f = xPos - this.mTranslateX;
        float f2 = yPos - this.mTranslateY;
        return ((float) Math.sqrt((double) ((f * f) + (f2 * f2)))) < this.mTouchIgnoreRadius;
    }

    private final double getTouchDegrees(float xPos, float yPos) {
        float f = xPos - this.mTranslateX;
        float f2 = yPos - this.mTranslateY;
        if (!this.isClockwise) {
            f = -f;
        }
        double degrees = Math.toDegrees((Math.atan2(f2, f) + 1.5707963267948966d) - Math.toRadians(this.mRotation));
        if (degrees < 0.0d) {
            degrees += (double) 360;
        }
        return degrees - ((double) this.mStartAngle);
    }

    private final int getProgressForAngle(double angle) {
        int iRound = (int) Math.round(((double) valuePerDegree()) * angle);
        if (iRound < 0) {
            iRound = INVALID_PROGRESS_VALUE;
        }
        return iRound > this.max ? INVALID_PROGRESS_VALUE : iRound;
    }

    private final float valuePerDegree() {
        return this.max / this.mSweepAngle;
    }

    private final void onProgressRefresh(int progress, boolean fromUser) {
        updateProgress(progress, fromUser);
    }

    protected final void updateThumbPosition() {
        double d = (int) (this.mStartAngle + this.mProgressSweep + this.mRotation + 90.0f);
        this.mThumbXPos = (int) (((double) this.mArcRadius) * Math.cos(Math.toRadians(d)));
        this.mThumbYPos = (int) (((double) this.mArcRadius) * Math.sin(Math.toRadians(d)));
    }

    protected void updateProgress(int progress, boolean fromUser) {
        if (progress == INVALID_PROGRESS_VALUE) {
            return;
        }
        int i = this.max;
        if (progress > i) {
            progress = i;
        }
        if (progress < 0) {
            progress = 0;
        }
        this.mProgress = progress;
        OnSeekArcChangeListener onSeekArcChangeListener = this.mOnSeekArcChangeListener;
        if (onSeekArcChangeListener != null) {
            Intrinsics.checkNotNull(onSeekArcChangeListener);
            onSeekArcChangeListener.onProgressChanged(this, progress, fromUser);
        }
        this.mProgressSweep = (progress / this.max) * this.mSweepAngle;
        updateThumbPosition();
        invalidate();
    }

    public final void setOnSeekArcChangeListener(OnSeekArcChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.mOnSeekArcChangeListener = l;
    }

    public final void setRoundedEdges(boolean isEnabled) {
        this.mRoundedEdges = isEnabled;
        if (isEnabled) {
            Paint paint = this.mArcPaint;
            Intrinsics.checkNotNull(paint);
            paint.setStrokeCap(Paint.Cap.ROUND);
            Paint paint2 = this.mProgressPaint;
            Intrinsics.checkNotNull(paint2);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            return;
        }
        Paint paint3 = this.mArcPaint;
        Intrinsics.checkNotNull(paint3);
        paint3.setStrokeCap(Paint.Cap.SQUARE);
        Paint paint4 = this.mProgressPaint;
        Intrinsics.checkNotNull(paint4);
        paint4.setStrokeCap(Paint.Cap.SQUARE);
    }

    public final void setTouchInSide(boolean isEnabled) {
        Drawable drawable = this.mThumb;
        Intrinsics.checkNotNull(drawable);
        int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
        Drawable drawable2 = this.mThumb;
        Intrinsics.checkNotNull(drawable2);
        int intrinsicWidth = drawable2.getIntrinsicWidth() / 2;
        this.mTouchInside = isEnabled;
        if (isEnabled) {
            this.mTouchIgnoreRadius = this.mArcRadius / 4;
        } else {
            this.mTouchIgnoreRadius = this.mArcRadius - Math.min(intrinsicWidth, intrinsicHeight);
        }
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.mEnabled;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        this.mEnabled = enabled;
    }

    public final void setThumb(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.mThumb = drawable;
        Intrinsics.checkNotNull(drawable);
        int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
        Drawable drawable2 = this.mThumb;
        Intrinsics.checkNotNull(drawable2);
        int intrinsicWidth = drawable2.getIntrinsicWidth() / 2;
        Drawable drawable3 = this.mThumb;
        Intrinsics.checkNotNull(drawable3);
        drawable3.setBounds(-intrinsicWidth, -intrinsicHeight, intrinsicWidth, intrinsicHeight);
        invalidate();
    }
}
