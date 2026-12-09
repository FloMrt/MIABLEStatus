package com.here.odnp.util;

import android.app.ActivityManager;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class OdnpUserManager {
    private static final String TAG = "odnp.util.OdnpUserManager";

    private OdnpUserManager() {
    }

    public static int getCurrentUser(Context context) {
        try {
            return ((Integer) ActivityManager.class.getMethod("getCurrentUser", null).invoke((ActivityManager) context.getSystemService("activity"), null)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }
}
