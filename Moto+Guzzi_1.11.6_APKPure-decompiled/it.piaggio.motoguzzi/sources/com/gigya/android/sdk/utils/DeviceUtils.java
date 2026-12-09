package com.gigya.android.sdk.utils;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceUtils {
    public static String getModelName() {
        return Build.MODEL;
    }

    public static String getManufacturer() {
        return Build.MANUFACTURER;
    }

    public static String getOsVersion() {
        return Build.VERSION.RELEASE;
    }
}
