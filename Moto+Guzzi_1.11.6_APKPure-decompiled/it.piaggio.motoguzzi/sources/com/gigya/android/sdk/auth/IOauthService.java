package com.gigya.android.sdk.auth;

import com.gigya.android.sdk.GigyaCallback;
import com.gigya.android.sdk.api.GigyaApiResponse;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface IOauthService {
    void authorize(String str, GigyaCallback<GigyaApiResponse> gigyaCallback);

    void clearLoginParams();

    void connect(String str, GigyaCallback<GigyaApiResponse> gigyaCallback);

    void setLoginParams(Map<String, Object> map);

    void token(String str, GigyaCallback<GigyaApiResponse> gigyaCallback);
}
