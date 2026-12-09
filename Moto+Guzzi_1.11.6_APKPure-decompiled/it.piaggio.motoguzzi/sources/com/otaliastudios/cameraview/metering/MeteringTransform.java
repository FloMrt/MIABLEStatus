package com.otaliastudios.cameraview.metering;

import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes4.dex */
public interface MeteringTransform<T> {
    PointF transformMeteringPoint(PointF pointF);

    T transformMeteringRegion(RectF rectF, int i);
}
