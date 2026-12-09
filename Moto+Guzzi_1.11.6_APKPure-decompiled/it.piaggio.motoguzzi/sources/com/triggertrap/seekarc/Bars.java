package com.triggertrap.seekarc;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: Bars.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 G2\u00020\u0001:\u0001GB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\"\u0010+\u001a\u00020,2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u00100\u001a\u00020\n2\u0006\u00101\u001a\u00020\rJ\u0010\u00102\u001a\u00020,2\u0006\u00103\u001a\u000204H\u0014J(\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020'2\u0006\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020\rH\u0002J6\u0010<\u001a\u00020,2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\r0\u001ej\b\u0012\u0004\u0012\u00020\r`\u001f2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020!0\u001ej\b\u0012\u0004\u0012\u00020!`\u001fJ\u001e\u0010=\u001a\u00020,2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00020!0\u001ej\b\u0012\u0004\u0012\u00020!`\u001fJ\u001e\u0010>\u001a\u00020,2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\r0\u001ej\b\u0012\u0004\u0012\u00020\r`\u001fJ\u0018\u0010?\u001a\u00020,2\u0006\u0010@\u001a\u00020\n2\u0006\u0010A\u001a\u00020\nH\u0014J\u0010\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u00020,H\u0014R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001e\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\r0\u001ej\b\u0012\u0004\u0012\u00020\r`\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u0012\u0012\u0004\u0012\u00020!0\u001ej\b\u0012\u0004\u0012\u00020!`\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/triggertrap/seekarc/Bars;", "Landroid/view/View;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "MAX_TEXT_SIZE", "", "value", "fillColor", "getFillColor", "()I", "setFillColor", "(I)V", "emptyColor", "getEmptyColor", "setEmptyColor", "textColorOnFill", "getTextColorOnFill", "setTextColorOnFill", "textColorOnEmpty", "getTextColorOnEmpty", "setTextColorOnEmpty", "rangeValues", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "rangeLabels", "", "getValue", "()F", "setValue", "(F)V", "fillPaint", "Landroid/graphics/Paint;", "emptyPaint", "textPaintOnFill", "textPaintOnEmpty", "init", "", "drawingRect", "Landroid/graphics/RectF;", "paddingRect", "getIndexRange", "targetValue", "onDraw", "canvas", "Landroid/graphics/Canvas;", "testBounds", "Landroid/graphics/Rect;", "setTextSizeForWidth", "text", "paint", "desiredWidth", SDKConstants.PARAM_CONTEXT_MAX_SIZE, "setup", "setupLabels", "setupValues", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onTouchEvent", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "drawableStateChanged", "Companion", "seekArc_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Bars extends View {
    private static final String TAG = "Bars";
    private final float MAX_TEXT_SIZE;
    private final RectF drawingRect;
    private int emptyColor;
    private Paint emptyPaint;
    private int fillColor;
    private Paint fillPaint;
    private final int paddingRect;
    private ArrayList<String> rangeLabels;
    private ArrayList<Float> rangeValues;
    private final Rect testBounds;
    private int textColorOnEmpty;
    private int textColorOnFill;
    private Paint textPaintOnEmpty;
    private Paint textPaintOnFill;
    private float value;

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    public final int getFillColor() {
        return this.fillColor;
    }

    public final void setFillColor(int i) {
        this.fillColor = i;
        this.fillPaint.setColor(i);
        invalidate();
    }

    public final int getEmptyColor() {
        return this.emptyColor;
    }

    public final void setEmptyColor(int i) {
        this.emptyColor = i;
    }

    public final int getTextColorOnFill() {
        return this.textColorOnFill;
    }

    public final void setTextColorOnFill(int i) {
        this.textColorOnFill = i;
    }

    public final int getTextColorOnEmpty() {
        return this.textColorOnEmpty;
    }

    public final void setTextColorOnEmpty(int i) {
        this.textColorOnEmpty = i;
    }

    public final float getValue() {
        return this.value;
    }

    public final void setValue(float f) {
        this.value = f;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bars(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.MAX_TEXT_SIZE = 28.0f;
        this.fillColor = Color.parseColor("#FFFFFFFF");
        this.emptyColor = Color.parseColor("#3AFFFFFF");
        this.textColorOnFill = Color.parseColor("#000000");
        this.textColorOnEmpty = Color.parseColor("#FFFFFF");
        this.rangeValues = CollectionsKt.arrayListOf(Float.valueOf(5.0f), Float.valueOf(10.0f), Float.valueOf(15.0f), Float.valueOf(20.0f), Float.valueOf(25.0f));
        this.rangeLabels = CollectionsKt.arrayListOf("<5", "5-10", "10-15", "15-20", "20-25", ">25");
        Paint paint = new Paint();
        paint.setColor(this.fillColor);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(this.emptyColor);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        this.emptyPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(this.textColorOnFill);
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setTextSize(28.0f);
        paint3.setTextAlign(Paint.Align.CENTER);
        this.textPaintOnFill = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(this.textColorOnEmpty);
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setTextSize(28.0f);
        paint4.setTextAlign(Paint.Align.CENTER);
        this.textPaintOnEmpty = paint4;
        this.drawingRect = new RectF();
        this.paddingRect = 10;
        this.testBounds = new Rect();
        init(context, null, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bars(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.MAX_TEXT_SIZE = 28.0f;
        this.fillColor = Color.parseColor("#FFFFFFFF");
        this.emptyColor = Color.parseColor("#3AFFFFFF");
        this.textColorOnFill = Color.parseColor("#000000");
        this.textColorOnEmpty = Color.parseColor("#FFFFFF");
        this.rangeValues = CollectionsKt.arrayListOf(Float.valueOf(5.0f), Float.valueOf(10.0f), Float.valueOf(15.0f), Float.valueOf(20.0f), Float.valueOf(25.0f));
        this.rangeLabels = CollectionsKt.arrayListOf("<5", "5-10", "10-15", "15-20", "20-25", ">25");
        Paint paint = new Paint();
        paint.setColor(this.fillColor);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(this.emptyColor);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        this.emptyPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(this.textColorOnFill);
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setTextSize(28.0f);
        paint3.setTextAlign(Paint.Align.CENTER);
        this.textPaintOnFill = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(this.textColorOnEmpty);
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setTextSize(28.0f);
        paint4.setTextAlign(Paint.Align.CENTER);
        this.textPaintOnEmpty = paint4;
        this.drawingRect = new RectF();
        this.paddingRect = 10;
        this.testBounds = new Rect();
        init(context, attrs, R.attr.seekArcStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bars(Context context, AttributeSet attrs, int i) {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.MAX_TEXT_SIZE = 28.0f;
        this.fillColor = Color.parseColor("#FFFFFFFF");
        this.emptyColor = Color.parseColor("#3AFFFFFF");
        this.textColorOnFill = Color.parseColor("#000000");
        this.textColorOnEmpty = Color.parseColor("#FFFFFF");
        this.rangeValues = CollectionsKt.arrayListOf(Float.valueOf(5.0f), Float.valueOf(10.0f), Float.valueOf(15.0f), Float.valueOf(20.0f), Float.valueOf(25.0f));
        this.rangeLabels = CollectionsKt.arrayListOf("<5", "5-10", "10-15", "15-20", "20-25", ">25");
        Paint paint = new Paint();
        paint.setColor(this.fillColor);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.fillPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(this.emptyColor);
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        this.emptyPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(this.textColorOnFill);
        paint3.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setTextSize(28.0f);
        paint3.setTextAlign(Paint.Align.CENTER);
        this.textPaintOnFill = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(this.textColorOnEmpty);
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setTextSize(28.0f);
        paint4.setTextAlign(Paint.Align.CENTER);
        this.textPaintOnEmpty = paint4;
        this.drawingRect = new RectF();
        this.paddingRect = 10;
        this.testBounds = new Rect();
        init(context, attrs, i);
    }

    private final void init(Context context, AttributeSet attrs, int defStyle) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.Bars, defStyle, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            setFillColor(typedArrayObtainStyledAttributes.getColor(R.styleable.Bars_fillColor, this.fillColor));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final int getIndexRange(float targetValue) {
        Iterator<T> it2 = this.rangeValues.iterator();
        int i = 0;
        while (it2.hasNext()) {
            int i2 = i + 1;
            if (targetValue <= ((Number) it2.next()).floatValue()) {
                return i;
            }
            i = i2;
        }
        return this.rangeValues.size();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int size = this.rangeValues.size() + 1;
        int measuredWidth = getMeasuredWidth() / size;
        int measuredHeight = getMeasuredHeight() / size;
        int indexRange = getIndexRange(this.value);
        for (int i = 0; i < size; i++) {
            this.drawingRect.right = getWidth() - (i * measuredWidth);
            RectF rectF = this.drawingRect;
            rectF.left = rectF.right - measuredWidth;
            this.drawingRect.bottom = getMeasuredHeight();
            this.drawingRect.top = getHeight() - ((i * measuredHeight) + measuredHeight);
            this.drawingRect.right -= this.paddingRect;
            this.drawingRect.left += this.paddingRect;
            this.drawingRect.bottom -= this.paddingRect;
            this.drawingRect.top += this.paddingRect;
            if (i == indexRange) {
                canvas.drawRoundRect(this.drawingRect, 6.0f, 6.0f, this.fillPaint);
                String str = this.rangeLabels.get(i);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                setTextSizeForWidth(str, this.textPaintOnFill, this.drawingRect.width() - 6, this.MAX_TEXT_SIZE);
                canvas.drawText(this.rangeLabels.get(i), (this.drawingRect.left + this.drawingRect.right) / 2.0f, getHeight() - this.MAX_TEXT_SIZE, this.textPaintOnFill);
            } else {
                canvas.drawRoundRect(this.drawingRect, 6.0f, 6.0f, this.emptyPaint);
                String str2 = this.rangeLabels.get(i);
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                setTextSizeForWidth(str2, this.textPaintOnEmpty, this.drawingRect.width() - 6, this.MAX_TEXT_SIZE);
                canvas.drawText(this.rangeLabels.get(i), (this.drawingRect.left + this.drawingRect.right) / 2.0f, getHeight() - this.MAX_TEXT_SIZE, this.textPaintOnEmpty);
            }
        }
    }

    private final float setTextSizeForWidth(String text, Paint paint, float desiredWidth, float maxSize) {
        paint.setTextSize(32.0f);
        paint.getTextBounds(text, 0, text.length(), this.testBounds);
        float fMin = Math.min((desiredWidth * 32.0f) / this.testBounds.width(), maxSize);
        paint.setTextSize(fMin);
        return fMin;
    }

    public final void setup(ArrayList<Float> rangeValues, ArrayList<String> rangeLabels) {
        Intrinsics.checkNotNullParameter(rangeValues, "rangeValues");
        Intrinsics.checkNotNullParameter(rangeLabels, "rangeLabels");
        this.rangeValues = rangeValues;
        this.rangeLabels = rangeLabels;
        invalidate();
    }

    public final void setupLabels(ArrayList<String> rangeLabels) {
        Intrinsics.checkNotNullParameter(rangeLabels, "rangeLabels");
        this.rangeLabels = rangeLabels;
        invalidate();
    }

    public final void setupValues(ArrayList<Float> rangeValues) {
        Intrinsics.checkNotNullParameter(rangeValues, "rangeValues");
        this.rangeValues = rangeValues;
        invalidate();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }
}
