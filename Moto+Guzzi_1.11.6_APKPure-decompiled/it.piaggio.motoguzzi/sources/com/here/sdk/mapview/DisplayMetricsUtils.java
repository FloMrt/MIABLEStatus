package com.here.sdk.mapview;

import android.os.Build;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes4.dex */
final class DisplayMetricsUtils {
    DisplayMetricsUtils() {
    }

    static double extractDpi(DisplayMetrics displayMetrics) {
        if (Build.VERSION.SDK_INT > 32 && isRunningOnEmulator()) {
            return displayMetrics.densityDpi;
        }
        return displayMetrics.ydpi;
    }

    private static boolean isRunningOnEmulator() {
        return Build.MODEL.startsWith("sdk_gphone");
    }
}
