package com.github.mikephil.charting.renderer;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.buffer.HorizontalBarBuffer;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.dataprovider.ChartInterface;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class HorizontalBarChartRenderer extends BarChartRenderer {
    private RectF mBarShadowRectBuffer;

    public HorizontalBarChartRenderer(BarDataProvider barDataProvider, ChartAnimator chartAnimator, ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.mBarShadowRectBuffer = new RectF();
        this.mValuePaint.setTextAlign(Paint.Align.LEFT);
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void initBuffers() {
        BarData barData = this.mChart.getBarData();
        this.mBarBuffers = new HorizontalBarBuffer[barData.getDataSetCount()];
        for (int i = 0; i < this.mBarBuffers.length; i++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i);
            this.mBarBuffers[i] = new HorizontalBarBuffer(iBarDataSet.getEntryCount() * 4 * (iBarDataSet.isStacked() ? iBarDataSet.getStackSize() : 1), barData.getDataSetCount(), iBarDataSet.isStacked());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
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
                this.mBarShadowRectBuffer.top = x - barWidth;
                this.mBarShadowRectBuffer.bottom = x + barWidth;
                transformer.rectValueToPixel(this.mBarShadowRectBuffer);
                if (this.mViewPortHandler.isInBoundsTop(this.mBarShadowRectBuffer.bottom)) {
                    if (!this.mViewPortHandler.isInBoundsBottom(this.mBarShadowRectBuffer.top)) {
                        break;
                    }
                    this.mBarShadowRectBuffer.left = this.mViewPortHandler.contentLeft();
                    this.mBarShadowRectBuffer.right = this.mViewPortHandler.contentRight();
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
            int i4 = i3 + 3;
            if (!this.mViewPortHandler.isInBoundsTop(barBuffer.buffer[i4])) {
                return;
            }
            int i5 = i3 + 1;
            if (this.mViewPortHandler.isInBoundsBottom(barBuffer.buffer[i5])) {
                if (!z2) {
                    this.mRenderPaint.setColor(iBarDataSet.getColor(i3 / 4));
                }
                int i6 = i3 + 2;
                canvas.drawRect(barBuffer.buffer[i3], barBuffer.buffer[i5], barBuffer.buffer[i6], barBuffer.buffer[i4], this.mRenderPaint);
                if (z) {
                    canvas.drawRect(barBuffer.buffer[i3], barBuffer.buffer[i5], barBuffer.buffer[i6], barBuffer.buffer[i4], this.mBarBorderPaint);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:154:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.BarChartRenderer, com.github.mikephil.charting.renderer.DataRenderer
    public void drawValues(Canvas canvas) {
        List list;
        float f;
        MPPointF mPPointF;
        IBarDataSet iBarDataSet;
        Transformer transformer;
        int i;
        int i2;
        float f2;
        boolean z;
        MPPointF mPPointF2;
        float f3;
        HorizontalBarChartRenderer horizontalBarChartRenderer = this;
        if (horizontalBarChartRenderer.isDrawingValuesAllowed(horizontalBarChartRenderer.mChart)) {
            List dataSets = horizontalBarChartRenderer.mChart.getBarData().getDataSets();
            float fConvertDpToPixel = Utils.convertDpToPixel(5.0f);
            boolean zIsDrawValueAboveBarEnabled = horizontalBarChartRenderer.mChart.isDrawValueAboveBarEnabled();
            int i3 = 0;
            while (i3 < horizontalBarChartRenderer.mChart.getBarData().getDataSetCount()) {
                IBarDataSet iBarDataSet2 = (IBarDataSet) dataSets.get(i3);
                if (horizontalBarChartRenderer.shouldDrawValues(iBarDataSet2)) {
                    boolean zIsInverted = horizontalBarChartRenderer.mChart.isInverted(iBarDataSet2.getAxisDependency());
                    horizontalBarChartRenderer.applyValueTextStyle(iBarDataSet2);
                    float f4 = 2.0f;
                    float fCalcTextHeight = Utils.calcTextHeight(horizontalBarChartRenderer.mValuePaint, "10") / 2.0f;
                    IValueFormatter valueFormatter = iBarDataSet2.getValueFormatter();
                    BarBuffer barBuffer = horizontalBarChartRenderer.mBarBuffers[i3];
                    float phaseY = horizontalBarChartRenderer.mAnimator.getPhaseY();
                    MPPointF mPPointF3 = MPPointF.getInstance(iBarDataSet2.getIconsOffset());
                    mPPointF3.x = Utils.convertDpToPixel(mPPointF3.x);
                    mPPointF3.y = Utils.convertDpToPixel(mPPointF3.y);
                    if (iBarDataSet2.isStacked()) {
                        list = dataSets;
                        f = fConvertDpToPixel;
                        mPPointF = mPPointF3;
                        Transformer transformer2 = horizontalBarChartRenderer.mChart.getTransformer(iBarDataSet2.getAxisDependency());
                        int i4 = 0;
                        int length = 0;
                        while (i4 < iBarDataSet2.getEntryCount() * horizontalBarChartRenderer.mAnimator.getPhaseX()) {
                            BarEntry barEntry = (BarEntry) iBarDataSet2.getEntryForIndex(i4);
                            int valueTextColor = iBarDataSet2.getValueTextColor(i4);
                            float[] yVals = barEntry.getYVals();
                            if (yVals == null) {
                                int i5 = length + 1;
                                if (!horizontalBarChartRenderer.mViewPortHandler.isInBoundsTop(barBuffer.buffer[i5])) {
                                    break;
                                }
                                if (horizontalBarChartRenderer.mViewPortHandler.isInBoundsX(barBuffer.buffer[length]) && horizontalBarChartRenderer.mViewPortHandler.isInBoundsBottom(barBuffer.buffer[i5])) {
                                    String formattedValue = valueFormatter.getFormattedValue(barEntry.getY(), barEntry, i3, horizontalBarChartRenderer.mViewPortHandler);
                                    float fCalcTextWidth = Utils.calcTextWidth(horizontalBarChartRenderer.mValuePaint, formattedValue);
                                    float f5 = zIsDrawValueAboveBarEnabled ? f : -(fCalcTextWidth + f);
                                    float f6 = zIsDrawValueAboveBarEnabled ? -(fCalcTextWidth + f) : f;
                                    if (zIsInverted) {
                                        f5 = (-f5) - fCalcTextWidth;
                                        f6 = (-f6) - fCalcTextWidth;
                                    }
                                    float f7 = f5;
                                    float f8 = f6;
                                    if (iBarDataSet2.isDrawValuesEnabled()) {
                                        drawValue(canvas, formattedValue, barBuffer.buffer[length + 2] + (barEntry.getY() >= 0.0f ? f7 : f8), barBuffer.buffer[i5] + fCalcTextHeight, valueTextColor);
                                    }
                                    if (r23.getIcon() == null || !iBarDataSet2.isDrawIconsEnabled()) {
                                        iBarDataSet = iBarDataSet2;
                                    } else {
                                        Drawable icon = r23.getIcon();
                                        float f9 = barBuffer.buffer[length + 2];
                                        if (barEntry.getY() < 0.0f) {
                                            f7 = f8;
                                        }
                                        float f10 = barBuffer.buffer[i5];
                                        iBarDataSet = iBarDataSet2;
                                        Utils.drawImage(canvas, icon, (int) (f9 + f7 + mPPointF.x), (int) (f10 + mPPointF.y), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                                    }
                                }
                            } else {
                                BarEntry barEntry2 = barEntry;
                                zIsDrawValueAboveBarEnabled = zIsDrawValueAboveBarEnabled;
                                iBarDataSet = iBarDataSet2;
                                HorizontalBarChartRenderer horizontalBarChartRenderer2 = horizontalBarChartRenderer;
                                yVals = yVals;
                                int length2 = yVals.length * 2;
                                float[] fArr = new float[length2];
                                float f11 = -barEntry2.getNegativeSum();
                                float f12 = 0.0f;
                                int i6 = 0;
                                int i7 = 0;
                                while (i6 < length2) {
                                    float f13 = yVals[i7];
                                    if (f13 == 0.0f && (f12 == 0.0f || f11 == 0.0f)) {
                                        float f14 = f11;
                                        f11 = f13;
                                        f2 = f14;
                                    } else if (f13 >= 0.0f) {
                                        f12 += f13;
                                        f2 = f11;
                                        f11 = f12;
                                    } else {
                                        f2 = f11 - f13;
                                    }
                                    fArr[i6] = f11 * phaseY;
                                    i6 += 2;
                                    i7++;
                                    f11 = f2;
                                }
                                transformer2.pointValuesToPixel(fArr);
                                int i8 = 0;
                                while (true) {
                                    if (i8 < length2) {
                                        float f15 = yVals[i8 / 2];
                                        transformer = transformer2;
                                        BarEntry barEntry3 = barEntry2;
                                        String formattedValue2 = valueFormatter.getFormattedValue(f15, barEntry3, i3, horizontalBarChartRenderer2.mViewPortHandler);
                                        int i9 = length2;
                                        float fCalcTextWidth2 = Utils.calcTextWidth(horizontalBarChartRenderer2.mValuePaint, formattedValue2);
                                        float f16 = zIsDrawValueAboveBarEnabled ? f : -(fCalcTextWidth2 + f);
                                        float[] fArr2 = fArr;
                                        float f17 = zIsDrawValueAboveBarEnabled ? -(fCalcTextWidth2 + f) : f;
                                        if (zIsInverted) {
                                            f16 = (-f16) - fCalcTextWidth2;
                                            f17 = (-f17) - fCalcTextWidth2;
                                        }
                                        boolean z2 = (f15 == 0.0f && f11 == 0.0f && f12 > 0.0f) || f15 < 0.0f;
                                        float f18 = fArr2[i8];
                                        if (z2) {
                                            f16 = f17;
                                        }
                                        float f19 = f18 + f16;
                                        float f20 = (barBuffer.buffer[length + 1] + barBuffer.buffer[length + 3]) / 2.0f;
                                        if (!horizontalBarChartRenderer2.mViewPortHandler.isInBoundsTop(f20)) {
                                            break;
                                        }
                                        if (horizontalBarChartRenderer2.mViewPortHandler.isInBoundsX(f19) && horizontalBarChartRenderer2.mViewPortHandler.isInBoundsBottom(f20)) {
                                            if (iBarDataSet.isDrawValuesEnabled()) {
                                                float f21 = f20 + fCalcTextHeight;
                                                HorizontalBarChartRenderer horizontalBarChartRenderer3 = horizontalBarChartRenderer2;
                                                i = i8;
                                                horizontalBarChartRenderer3.drawValue(canvas, formattedValue2, f19, f21, valueTextColor);
                                            } else {
                                                i = i8;
                                            }
                                            i2 = valueTextColor;
                                            if (barEntry3.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                                Drawable icon2 = barEntry3.getIcon();
                                                Utils.drawImage(canvas, icon2, (int) (f19 + mPPointF.x), (int) (f20 + mPPointF.y), icon2.getIntrinsicWidth(), icon2.getIntrinsicHeight());
                                            }
                                        } else {
                                            i = i8;
                                            i2 = valueTextColor;
                                        }
                                        i8 = i + 2;
                                        horizontalBarChartRenderer2 = this;
                                        length2 = i9;
                                        fArr = fArr2;
                                        valueTextColor = i2;
                                        barEntry2 = barEntry3;
                                        transformer2 = transformer;
                                    }
                                }
                                if (yVals == null) {
                                    length += 4;
                                } else {
                                    length += yVals.length * 4;
                                }
                                i4++;
                                horizontalBarChartRenderer = this;
                                iBarDataSet2 = iBarDataSet;
                                zIsDrawValueAboveBarEnabled = zIsDrawValueAboveBarEnabled;
                                transformer2 = transformer;
                            }
                            transformer = transformer2;
                            if (yVals == null) {
                                length += 4;
                            } else {
                                length += yVals.length * 4;
                            }
                            i4++;
                            horizontalBarChartRenderer = this;
                            iBarDataSet2 = iBarDataSet;
                            zIsDrawValueAboveBarEnabled = zIsDrawValueAboveBarEnabled;
                            transformer2 = transformer;
                        }
                    } else {
                        int i10 = 0;
                        while (i10 < barBuffer.buffer.length * horizontalBarChartRenderer.mAnimator.getPhaseX()) {
                            int i11 = i10 + 1;
                            float f22 = (barBuffer.buffer[i11] + barBuffer.buffer[i10 + 3]) / f4;
                            float f23 = f4;
                            if (!horizontalBarChartRenderer.mViewPortHandler.isInBoundsTop(barBuffer.buffer[i11])) {
                                break;
                            }
                            if (horizontalBarChartRenderer.mViewPortHandler.isInBoundsX(barBuffer.buffer[i10]) && horizontalBarChartRenderer.mViewPortHandler.isInBoundsBottom(barBuffer.buffer[i11])) {
                                BarEntry barEntry4 = (BarEntry) iBarDataSet2.getEntryForIndex(i10 / 4);
                                float y = barEntry4.getY();
                                String formattedValue3 = valueFormatter.getFormattedValue(y, barEntry4, i3, horizontalBarChartRenderer.mViewPortHandler);
                                MPPointF mPPointF4 = mPPointF3;
                                float fCalcTextWidth3 = Utils.calcTextWidth(horizontalBarChartRenderer.mValuePaint, formattedValue3);
                                float f24 = zIsDrawValueAboveBarEnabled ? fConvertDpToPixel : -(fCalcTextWidth3 + fConvertDpToPixel);
                                float f25 = zIsDrawValueAboveBarEnabled ? -(fCalcTextWidth3 + fConvertDpToPixel) : fConvertDpToPixel;
                                if (zIsInverted) {
                                    f24 = (-f24) - fCalcTextWidth3;
                                    f25 = (-f25) - fCalcTextWidth3;
                                }
                                float f26 = f24;
                                float f27 = f25;
                                if (iBarDataSet2.isDrawValuesEnabled()) {
                                    mPPointF2 = mPPointF4;
                                    f3 = y;
                                    horizontalBarChartRenderer = this;
                                    horizontalBarChartRenderer.drawValue(canvas, formattedValue3, barBuffer.buffer[i10 + 2] + (y >= 0.0f ? f26 : f27), f22 + fCalcTextHeight, iBarDataSet2.getValueTextColor(i10 / 2));
                                } else {
                                    mPPointF2 = mPPointF4;
                                    horizontalBarChartRenderer = this;
                                    f3 = y;
                                }
                                if (barEntry4.getIcon() != null && iBarDataSet2.isDrawIconsEnabled()) {
                                    Drawable icon3 = barEntry4.getIcon();
                                    float f28 = barBuffer.buffer[i10 + 2];
                                    if (f3 < 0.0f) {
                                        f26 = f27;
                                    }
                                    Utils.drawImage(canvas, icon3, (int) (f28 + f26 + mPPointF2.x), (int) (f22 + mPPointF2.y), icon3.getIntrinsicWidth(), icon3.getIntrinsicHeight());
                                }
                            } else {
                                i10 = i10;
                                dataSets = dataSets;
                                fConvertDpToPixel = fConvertDpToPixel;
                                barBuffer = barBuffer;
                                mPPointF2 = mPPointF3;
                            }
                            i10 += 4;
                            barBuffer = barBuffer;
                            mPPointF3 = mPPointF2;
                            f4 = f23;
                            fConvertDpToPixel = fConvertDpToPixel;
                            dataSets = dataSets;
                        }
                        list = dataSets;
                        f = fConvertDpToPixel;
                        mPPointF = mPPointF3;
                    }
                    z = zIsDrawValueAboveBarEnabled;
                    MPPointF.recycleInstance(mPPointF);
                } else {
                    list = dataSets;
                    f = fConvertDpToPixel;
                    z = zIsDrawValueAboveBarEnabled;
                }
                i3++;
                horizontalBarChartRenderer = this;
                fConvertDpToPixel = f;
                dataSets = list;
                zIsDrawValueAboveBarEnabled = z;
            }
        }
    }

    protected void drawValue(Canvas canvas, String str, float f, float f2, int i) {
        this.mValuePaint.setColor(i);
        canvas.drawText(str, f, f2, this.mValuePaint);
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    protected void prepareBarHighlight(float f, float f2, float f3, float f4, Transformer transformer) {
        this.mBarRect.set(f2, f - f4, f3, f + f4);
        transformer.rectToPixelPhaseHorizontal(this.mBarRect, this.mAnimator.getPhaseY());
    }

    @Override // com.github.mikephil.charting.renderer.BarChartRenderer
    protected void setHighlightDrawPos(Highlight highlight, RectF rectF) {
        highlight.setDraw(rectF.centerY(), rectF.right);
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    protected boolean isDrawingValuesAllowed(ChartInterface chartInterface) {
        return ((float) chartInterface.getData().getEntryCount()) < ((float) chartInterface.getMaxVisibleCount()) * this.mViewPortHandler.getScaleY();
    }
}
