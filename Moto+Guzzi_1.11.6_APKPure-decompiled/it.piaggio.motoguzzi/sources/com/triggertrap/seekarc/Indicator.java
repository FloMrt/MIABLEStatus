package com.triggertrap.seekarc;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: Indicator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u0007H\u0002J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0014J\u0018\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0014J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u001cH\u0014R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/triggertrap/seekarc/Indicator;", "Landroid/view/View;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "number", "maxHeight", "", "maxWidth", "distance", "fillColor", "emptyColor", "value", "getValue", "()I", "setValue", "(I)V", "fillPaint", "Landroid/graphics/Paint;", "emptyPaint", "drawingRect", "Landroid/graphics/RectF;", "init", "", "defStyle", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onTouchEvent", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "drawableStateChanged", "seekArc_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Indicator extends View {
    private float distance;
    private final RectF drawingRect;
    private int emptyColor;
    private Paint emptyPaint;
    private int fillColor;
    private Paint fillPaint;
    private float maxHeight;
    private float maxWidth;
    private int number;
    private int value;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Indicator(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Indicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Indicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        this.emptyPaint = paint2;
        this.drawingRect = new RectF();
        init(context, attributeSet, i);
    }

    public /* synthetic */ Indicator(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int i) {
        this.value = i;
        invalidate();
    }

    private final void init(Context context, AttributeSet attrs, int defStyle) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.Indicator, defStyle, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.number = typedArrayObtainStyledAttributes.getInteger(R.styleable.Indicator_itemNumber, 0);
            setValue(typedArrayObtainStyledAttributes.getInteger(R.styleable.Indicator_value, 0));
            this.maxWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.Indicator_itemMaxWidth, 0.0f);
            this.maxHeight = typedArrayObtainStyledAttributes.getDimension(R.styleable.Indicator_itemMaxHeight, 0.0f);
            this.distance = typedArrayObtainStyledAttributes.getDimension(R.styleable.Indicator_itemDistance, 0.0f);
            this.fillColor = typedArrayObtainStyledAttributes.getColor(R.styleable.Indicator_itemFillColor, Color.parseColor("#FFFFFF"));
            this.emptyColor = typedArrayObtainStyledAttributes.getColor(R.styleable.Indicator_itemEmptyColor, Color.parseColor("#000000"));
            typedArrayObtainStyledAttributes.recycle();
        }
        this.fillPaint.setColor(this.fillColor);
        this.emptyPaint.setColor(this.emptyColor);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.number;
        for (int i2 = 0; i2 < i; i2++) {
            float f = i2;
            this.drawingRect.left = (this.maxWidth * f) + (this.distance * f);
            RectF rectF = this.drawingRect;
            rectF.right = rectF.left + this.maxWidth;
            this.drawingRect.bottom = getMeasuredHeight();
            RectF rectF2 = this.drawingRect;
            rectF2.top = rectF2.bottom - this.maxHeight;
            if (i2 < this.value) {
                canvas.drawRect(this.drawingRect, this.fillPaint);
            } else {
                canvas.drawRect(this.drawingRect, this.emptyPaint);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        View.getDefaultSize(getSuggestedMinimumHeight(), heightMeasureSpec);
        View.getDefaultSize(getSuggestedMinimumWidth(), widthMeasureSpec);
        float f = this.maxWidth;
        int i = this.number;
        setMeasuredDimension((int) ((f * i) + (this.distance * (i - 1))), (int) this.maxHeight);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }
}
