package com.here.sdk.core.engine;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.internal.AnalyticsEvents;

/* JADX INFO: loaded from: classes4.dex */
public final class ApplicationUtilsInitializer {
    private static final String LOG_TAG = "ApplicationUtilsInitializer";

    public static void initialize(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            SDKLogger.info(LOG_TAG, "Failed to get package info Error:" + e.toString());
            str = null;
        }
        if (str == null) {
            str = AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        }
        ApplicationUtils.setApplicationInformation(new ApplicationUtils.ApplicationInformation(str));
    }

    private ApplicationUtilsInitializer() {
    }
}
