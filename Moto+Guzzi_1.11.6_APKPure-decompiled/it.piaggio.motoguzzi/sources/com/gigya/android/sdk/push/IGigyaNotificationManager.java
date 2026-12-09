package com.gigya.android.sdk.push;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public interface IGigyaNotificationManager {
    void createNotificationChannelIfNeeded(Context context, String str, String str2, String str3);

    String getDeviceInfo(String str);

    void notifyWith(Context context, String str, String str2, String str3);
}
