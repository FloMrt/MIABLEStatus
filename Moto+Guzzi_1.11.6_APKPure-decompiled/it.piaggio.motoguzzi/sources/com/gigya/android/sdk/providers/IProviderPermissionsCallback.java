package com.gigya.android.sdk.providers;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface IProviderPermissionsCallback {
    void cancelled();

    void declined(List<String> list);

    void failed(String str);

    void granted();

    void noAccess();
}
