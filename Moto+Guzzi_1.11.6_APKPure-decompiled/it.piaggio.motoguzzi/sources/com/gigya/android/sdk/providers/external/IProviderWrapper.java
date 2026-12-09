package com.gigya.android.sdk.providers.external;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface IProviderWrapper {
    void login(Context context, Map<String, Object> map, IProviderWrapperCallback iProviderWrapperCallback);

    void logout();
}
