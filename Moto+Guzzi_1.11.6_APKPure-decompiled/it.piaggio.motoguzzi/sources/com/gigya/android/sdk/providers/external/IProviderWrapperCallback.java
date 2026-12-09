package com.gigya.android.sdk.providers.external;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface IProviderWrapperCallback {
    void onCanceled();

    void onFailed(String str);

    void onLogin(Map<String, Object> map);
}
