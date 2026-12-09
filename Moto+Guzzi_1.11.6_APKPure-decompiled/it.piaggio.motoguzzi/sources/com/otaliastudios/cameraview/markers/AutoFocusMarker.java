package com.otaliastudios.cameraview.markers;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes4.dex */
public interface AutoFocusMarker extends Marker {
    void onAutoFocusEnd(AutoFocusTrigger autoFocusTrigger, boolean z, PointF pointF);

    void onAutoFocusStart(AutoFocusTrigger autoFocusTrigger, PointF pointF);
}
