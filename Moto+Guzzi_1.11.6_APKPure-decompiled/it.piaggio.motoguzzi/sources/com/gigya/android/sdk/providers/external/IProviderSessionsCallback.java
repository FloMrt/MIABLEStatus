package com.gigya.android.sdk.providers.external;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface IProviderSessionsCallback {
    void onMissingExternalProvider();

    void onProviderSessions(Map<String, Object> map, Runnable runnable);
}
