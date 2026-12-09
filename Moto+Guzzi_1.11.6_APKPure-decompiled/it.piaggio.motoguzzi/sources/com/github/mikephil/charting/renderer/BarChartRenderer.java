package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.highlight.Range;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BarChartRenderer extends BarLineScatterCandleBubbleRenderer {
    protected Paint mBarBorderPaint;
    protected BarBuffer[] mBarBuffers;
    protected RectF mBarRect;
    private RectF mBarShadowRectBuffer;
    protected BarDataProvider mChart;
    protected Paint mShadowPaint;

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawExtras(Canvas canvas) {
    }

    public BarChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(chartAnimator, viewPortHandler);
        this.mBarRect = new RectF();
        this.mBarShadowRectBuffer = new RectF();
        this.mChart = barDataProvider;
        this.mHighlightPaint = new Paint(1);
        this.mHighlightPaint.setStyle(Paint.Style.FILL);
        this.mHighlightPaint.setColor(Color.rgb(0, 0, 0));
        this.mHighlightPaint.setAlpha(120);
        Paint paint = new Paint(1);
        this.mShadowPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.mBarBorderPaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void initBuffers() {
        BarData barData = this.mChart.getBarData();
        this.mBarBuffers = new BarBuffer[barData.getDataSetCount()];
        for (int i = 0; i < this.mBarBuffers.length; i++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i);
            this.mBarBuffers[i] = new BarBuffer(iBarDataSet.getEntryCount() * 4 * (iBarDataSet.isStacked() ? iBarDataSet.getStackSize() : 1), barData.getDataSetCount(), iBarDataSet.isStacked());
        }
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas canvas) {
        BarData barData = this.mChart.getBarData();
        for (int i = 0; i < barData.getDataSetCount(); i++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i);
            if (iBarDataSet.isVisible()) {
                drawDataSet(canvas, iBarDataSet, i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void drawDataSet(Canvas canvas, IBarDataSet iBarDataSet, int i) {
        Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
        this.mBarBorderPaint.setColor(iBarDataSet.getBarBorderColor());
        this.mBarBorderPaint.setStrokeWidth(Utils.convertDpToPixel(iBarDataSet.getBarBorderWidth()));
        boolean z = iBarDataSet.getBarBorderWidth() > 0.0f;
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        if (this.mChart.isDrawBarShadowEnabled()) {
            this.mShadowPaint.setColor(iBarDataSet.getBarShadowColor());
            float barWidth = this.mChart.getBarData().getBarWidth() / 2.0f;
            int iMin = Math.min((int) Math.ceil(iBarDataSet.getEntryCount() * phaseX), iBarDataSet.getEntryCount());
            for (int i2 = 0; i2 < iMin; i2++) {
                float x = ((BarEntry) iBarDataSet.getEntryForIndex(i2)).getX();
                this.mBarShadowRectBuffer.left = x - barWidth;
                this.mBarShadowRectBuffer.right = x + barWidth;
                transformer.rectValueToPixel(this.mBarShadowRectBuffer);
                if (this.mViewPortHandler.isInBoundsLeft(this.mBarShadowRectBuffer.right)) {
                    if (!this.mViewPortHandler.isInBoundsRight(this.mBarShadowRectBuffer.left)) {
                        break;
                    }
                    this.mBarShadowRectBuffer.top = this.mViewPortHandler.contentTop();
                    this.mBarShadowRectBuffer.bottom = this.mViewPortHandler.contentBottom();
                    canvas.drawRect(this.mBarShadowRectBuffer, this.mShadowPaint);
                }
            }
        }
        BarBuffer barBuffer = this.mBarBuffers[i];
        barBuffer.setPhases(phaseX, phaseY);
        barBuffer.setDataSet(i);
        barBuffer.setInverted(this.mChart.isInverted(iBarDataSet.getAxisDependency()));
        barBuffer.setBarWidth(this.mChart.getBarData().getBarWidth());
        barBuffer.feed(iBarDataSet);
        transformer.pointValuesToPixel(barBuffer.buffer);
        boolean z2 = iBarDataSet.getColors().size() == 1;
        if (z2) {
            this.mRenderPaint.setColor(iBarDataSet.getColor());
        }
        for (int i3 = 0; i3 < barBuffer.size(); i3 += 4) {
            int i4 = i3 + 2;
            if (this.mViewPortHandler.isInBoundsLeft(barBuffer.buffer[i4])) {
                if (!this.mViewPortHandler.isInBoundsRight(barBuffer.buffer[i3])) {
                    return;
                }
                if (!z2) {
                    this.mRenderPaint.setColor(iBarDataSet.getColor(i3 / 4));
                }
                int i5 = i3 + 1;
                int i6 = i3 + 3;
                canvas.drawRect(barBuffer.buffer[i3], barBuffer.buffer[i5], barBuffer.buffer[i4], barBuffer.buffer[i6], this.mRenderPaint);
                if (z) {
                    canvas.drawRect(barBuffer.buffer[i3], barBuffer.buffer[i5], barBuffer.buffer[i4], barBuffer.buffer[i6], this.mBarBorderPaint);
                }
            }
        }
    }

    protected void prepareBarHighlight(float f, float f2, float f3, float f4, Transformer transformer) {
        this.mBarRect.set(f - f4, f2, f + f4, f3);
        transformer.rectToPixelPhase(this.mBarRect, this.mAnimator.getPhaseY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawValues(Canvas canvas) {
        int i;
        List list;
        MPPointF mPPointF;
        int i2;
        Transformer transformer;
        float[] fArr;
        int i3;
        BarEntry barEntry;
        float f;
        float f2;
        float f3;
        boolean z;
        int i4;
        int i5;
        MPPointF mPPointF2;
        BarEntry barEntry2;
        BarChartRenderer barChartRenderer = this;
        if (barChartRenderer.isDrawingValuesAllowed(barChartRenderer.mChart)) {
            List dataSets = barChartRenderer.mChart.getBarData().getDataSets();
            float fConvertDpToPixel = Utils.convertDpToPixel(4.5f);
            boolean zIsDrawValueAboveBarEnabled = barChartRenderer.mChart.isDrawValueAboveBarEnabled();
            int i6 = 0;
            while (i6 < barChartRenderer.mChart.getBarData().getDataSetCount()) {
                IBarDataSet iBarDataSet = (IBarDataSet) dataSets.get(i6);
                if (barChartRenderer.shouldDrawValues(iBarDataSet)) {
                    barChartRenderer.applyValueTextStyle(iBarDataSet);
                    boolean zIsInverted = barChartRenderer.mChart.isInverted(iBarDataSet.getAxisDependency());
                    float fCalcTextHeight = Utils.calcTextHeight(barChartRenderer.mValuePaint, "8");
                    float f4 = zIsDrawValueAboveBarEnabled ? -fConvertDpToPixel : fCalcTextHeight + fConvertDpToPixel;
                    float f5 = zIsDrawValueAboveBarEnabled ? fCalcTextHeight + fConvertDpToPixel : -fConvertDpToPixel;
                    if (zIsInverted) {
                        f4 = (-f4) - fCalcTextHeight;
                        f5 = (-f5) - fCalcTextHeight;
                    }
                    float f6 = f4;
                    float f7 = f5;
                    BarBuffer barBuffer = barChartRenderer.mBarBuffers[i6];
                    float phaseY = barChartRenderer.mAnimator.getPhaseY();
                    MPPointF mPPointF3 = MPPointF.getInstance(iBarDataSet.getIconsOffset());
                    mPPointF3.x = Utils.convertDpToPixel(mPPointF3.x);
                    mPPointF3.y = Utils.convertDpToPixel(mPPointF3.y);
                    if (iBarDataSet.isStacked()) {
                        i = i6;
                        list = dataSets;
                        mPPointF = mPPointF3;
                        Transformer transformer2 = barChartRenderer.mChart.getTransformer(iBarDataSet.getAxisDependency());
                        int i7 = 0;
                        int length = 0;
                        while (i7 < iBarDataSet.getEntryCount() * barChartRenderer.mAnimator.getPhaseX()) {
                            BarEntry barEntry3 = (BarEntry) iBarDataSet.getEntryForIndex(i7);
                            float[] yVals = barEntry3.getYVals();
                            float f8 = (barBuffer.buffer[length] + barBuffer.buffer[length + 2]) / 2.0f;
                            int valueTextColor = iBarDataSet.getValueTextColor(i7);
                            if (yVals == null) {
                                if (!barChartRenderer.mViewPortHandler.isInBoundsRight(f8)) {
                                    break;
                                }
                                transformer = transformer2;
                                int i8 = length + 1;
                                if (barChartRenderer.mViewPortHandler.isInBoundsY(barBuffer.buffer[i8]) && barChartRenderer.mViewPortHandler.isInBoundsLeft(f8)) {
                                    if (iBarDataSet.isDrawValuesEnabled()) {
                                        int i9 = i7;
                                        i2 = i9;
                                        fArr = yVals;
                                        int i10 = i;
                                        barChartRenderer = this;
                                        barChartRenderer.drawValue(canvas, iBarDataSet.getValueFormatter(), barEntry3.getY(), barEntry3, i10, f8, barBuffer.buffer[i8] + (barEntry3.getY() >= 0.0f ? f6 : f7), valueTextColor);
                                        i = i10;
                                    } else {
                                        i2 = i7;
                                        fArr = yVals;
                                    }
                                    if (barEntry3.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                        Drawable icon = barEntry3.getIcon();
                                        Utils.drawImage(canvas, icon, (int) (mPPointF.x + f8), (int) (barBuffer.buffer[i8] + (barEntry3.getY() >= 0.0f ? f6 : f7) + mPPointF.y), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                                    }
                                } else {
                                    fConvertDpToPixel = fConvertDpToPixel;
                                    zIsDrawValueAboveBarEnabled = zIsDrawValueAboveBarEnabled;
                                    barChartRenderer = barChartRenderer;
                                    transformer2 = transformer;
                                    i7 = i7;
                                }
                                fConvertDpToPixel = fConvertDpToPixel;
                                zIsDrawValueAboveBarEnabled = zIsDrawValueAboveBarEnabled;
                            } else {
                                i2 = i7;
                                float f9 = f8;
                                fConvertDpToPixel = fConvertDpToPixel;
                                zIsDrawValueAboveBarEnabled = zIsDrawValueAboveBarEnabled;
                                BarChartRenderer barChartRenderer2 = barChartRenderer;
                                transformer = transformer2;
                                fArr = yVals;
                                int length2 = fArr.length * 2;
                                float[] fArr2 = new float[length2];
                                float f10 = -barEntry3.getNegativeSum();
                                float f11 = 0.0f;
                                int i11 = 0;
                                int i12 = 0;
                                while (i11 < length2) {
                                    float f12 = fArr[i12];
                                    if (f12 == 0.0f && (f11 == 0.0f || f10 == 0.0f)) {
                                        f2 = f10;
                                        f10 = f12;
                                    } else if (f12 >= 0.0f) {
                                        f11 += f12;
                                        f2 = f10;
                                        f10 = f11;
                                    } else {
                                        f2 = f10 - f12;
                                    }
                                    fArr2[i11 + 1] = f10 * phaseY;
                                    i11 += 2;
                                    i12++;
                                    f10 = f2;
                                }
                                transformer.pointValuesToPixel(fArr2);
                                int i13 = 0;
                                while (i13 < length2) {
                                    int i14 = i13 / 2;
                                    float f13 = fArr[i14];
                                    int i15 = length2;
                                    float f14 = fArr2[i13 + 1] + (((f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1)) == 0 && (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1)) == 0 && (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1)) > 0) || (f13 > 0.0f ? 1 : (f13 == 0.0f ? 0 : -1)) < 0 ? f7 : f6);
                                    float[] fArr3 = fArr2;
                                    if (!barChartRenderer2.mViewPortHandler.isInBoundsRight(f9)) {
                                        break;
                                    }
                                    if (barChartRenderer2.mViewPortHandler.isInBoundsY(f14) && barChartRenderer2.mViewPortHandler.isInBoundsLeft(f9)) {
                                        if (iBarDataSet.isDrawValuesEnabled()) {
                                            int i16 = i;
                                            BarChartRenderer barChartRenderer3 = barChartRenderer2;
                                            float f15 = f9;
                                            i3 = i13;
                                            barChartRenderer3.drawValue(canvas, iBarDataSet.getValueFormatter(), fArr[i14], barEntry3, i16, f15, f14, valueTextColor);
                                            f14 = f14;
                                            i = i16;
                                            f = f15;
                                        } else {
                                            i3 = i13;
                                            f = f9;
                                        }
                                        barEntry = barEntry3;
                                        if (barEntry.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                            Drawable icon2 = barEntry.getIcon();
                                            Utils.drawImage(canvas, icon2, (int) (mPPointF.x + f), (int) (f14 + mPPointF.y), icon2.getIntrinsicWidth(), icon2.getIntrinsicHeight());
                                        }
                                    } else {
                                        i3 = i13;
                                        barEntry = barEntry3;
                                        valueTextColor = valueTextColor;
                                        f = f9;
                                    }
                                    i13 = i3 + 2;
                                    barEntry3 = barEntry;
                                    f9 = f;
                                    fArr2 = fArr3;
                                    length2 = i15;
                                    valueTextColor = valueTextColor;
                                    barChartRenderer2 = this;
                                }
                            }
                            length = fArr == null ? length + 4 : length + (fArr.length * 4);
                            i7 = i2 + 1;
                            barChartRenderer = this;
                            transformer2 = transformer;
                            fConvertDpToPixel = fConvertDpToPixel;
                            zIsDrawValueAboveBarEnabled = zIsDrawValueAboveBarEnabled;
                        }
                    } else {
                        int i17 = 0;
                        while (i17 < barBuffer.buffer.length * barChartRenderer.mAnimator.getPhaseX()) {
                            float f16 = (barBuffer.buffer[i17] + barBuffer.buffer[i17 + 2]) / 2.0f;
                            if (!barChartRenderer.mViewPortHandler.isInBoundsRight(f16)) {
                                break;
                            }
                            int i18 = i17 + 1;
                            if (barChartRenderer.mViewPortHandler.isInBoundsY(barBuffer.buffer[i18]) && barChartRenderer.mViewPortHandler.isInBoundsLeft(f16)) {
                                int i19 = i17 / 4;
                                BarEntry barEntry4 = (BarEntry) iBarDataSet.getEntryForIndex(i19);
                                i4 = i17;
                                float y = barEntry4.getY();
                                if (iBarDataSet.isDrawValuesEnabled()) {
                                    MPPointF mPPointF4 = mPPointF3;
                                    IValueFormatter valueFormatter = iBarDataSet.getValueFormatter();
                                    float[] fArr4 = barBuffer.buffer;
                                    float f17 = y >= 0.0f ? fArr4[i18] + f6 : fArr4[i4 + 3] + f7;
                                    int valueTextColor2 = iBarDataSet.getValueTextColor(i19);
                                    mPPointF2 = mPPointF4;
                                    barEntry2 = barEntry4;
                                    barChartRenderer.drawValue(canvas, valueFormatter, y, barEntry2, i6, f16, f17, valueTextColor2);
                                } else {
                                    barEntry2 = barEntry4;
                                    mPPointF2 = mPPointF3;
                                }
                                i5 = i6;
                                if (barEntry2.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                    Drawable icon3 = barEntry2.getIcon();
                                    Utils.drawImage(canvas, icon3, (int) (f16 + mPPointF2.x), (int) ((y >= 0.0f ? barBuffer.buffer[i18] + f6 : barBuffer.buffer[i4 + 3] + f7) + mPPointF2.y), icon3.getIntrinsicWidth(), icon3.getIntrinsicHeight());
                                }
                            } else {
                                barBuffer = barBuffer;
                                i4 = i17;
                                i5 = i6;
                                dataSets = dataSets;
                                mPPointF2 = mPPointF3;
                            }
                            i17 = i4 + 4;
                            i6 = i5;
                            mPPointF3 = mPPointF2;
                            barBuffer = barBuffer;
                            dataSets = dataSets;
                        }
                        i = i6;
                        list = dataSets;
                        mPPointF = mPPointF3;
                    }
                    f3 = fConvertDpToPixel;
                    z = zIsDrawValueAboveBarEnabled;
                    MPPointF.recycleInstance(mPPointF);
                } else {
                    i = i6;
                    list = dataSets;
                    f3 = fConvertDpToPixel;
                    z = zIsDrawValueAboveBarEnabled;
                }
                i6 = i + 1;
                barChartRenderer = this;
                dataSets = list;
                fConvertDpToPixel = f3;
                zIsDrawValueAboveBarEnabled = z;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas canvas, Highlight[] highlightArr) {
        float y;
        float f;
        BarData barData = this.mChart.getBarData();
        for (Highlight highlight : highlightArr) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(highlight.getDataSetIndex());
            if (iBarDataSet != null && iBarDataSet.isHighlightEnabled()) {
                BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                if (isInBoundsX(barEntry, iBarDataSet)) {
                    Transformer transformer = this.mChart.getTransformer(iBarDataSet.getAxisDependency());
                    this.mHighlightPaint.setColor(iBarDataSet.getHighLightColor());
                    this.mHighlightPaint.setAlpha(iBarDataSet.getHighLightAlpha());
                    if (highlight.getStackIndex() >= 0 && barEntry.isStacked()) {
                        if (this.mChart.isHighlightFullBarEnabled()) {
                            y = barEntry.getPositiveSum();
                            f = -barEntry.getNegativeSum();
                        } else {
                            Range range = barEntry.getRanges()[highlight.getStackIndex()];
                            float f2 = range.from;
                            f = range.to;
                            y = f2;
                        }
                    } else {
                        y = barEntry.getY();
                        f = 0.0f;
                    }
                    prepareBarHighlight(barEntry.getX(), y, f, barData.getBarWidth() / 2.0f, transformer);
                    setHighlightDrawPos(highlight, this.mBarRect);
                    canvas.drawRect(this.mBarRect, this.mHighlightPaint);
                }
            }
        }
    }

    protected void setHighlightDrawPos(Highlight highlight, RectF rectF) {
        highlight.setDraw(rectF.centerX(), rectF.top);
    }
}
