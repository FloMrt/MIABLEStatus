package com.otaliastudios.cameraview.internal;

import android.graphics.Rect;
import com.otaliastudios.cameraview.size.AspectRatio;
import com.otaliastudios.cameraview.size.Size;

/* JADX INFO: loaded from: classes4.dex */
public class CropHelper {
    public static Rect computeCrop(Size size, AspectRatio aspectRatio) {
        int iRound;
        int width = size.getWidth();
        int height = size.getHeight();
        int iRound2 = 0;
        if (aspectRatio.matches(size, 5.0E-4f)) {
            return new Rect(0, 0, width, height);
        }
        if (AspectRatio.of(width, height).toFloat() > aspectRatio.toFloat()) {
            int iRound3 = Math.round(height * aspectRatio.toFloat());
            iRound2 = Math.round((width - iRound3) / 2.0f);
            iRound = 0;
            width = iRound3;
        } else {
            int iRound4 = Math.round(width / aspectRatio.toFloat());
            iRound = Math.round((height - iRound4) / 2.0f);
            height = iRound4;
        }
        return new Rect(iRound2, iRound, width + iRound2, height + iRound);
    }
}
