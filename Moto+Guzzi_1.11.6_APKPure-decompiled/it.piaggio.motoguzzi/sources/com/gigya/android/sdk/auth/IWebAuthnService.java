package com.gigya.android.sdk.auth;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import com.gigya.android.sdk.GigyaCallback;
import com.gigya.android.sdk.GigyaLoginCallback;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.api.GigyaApiResponse;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface IWebAuthnService<A extends GigyaAccount> {
    void handleFidoResult(ActivityResult activityResult);

    void login(ActivityResultLauncher<IntentSenderRequest> activityResultLauncher, GigyaLoginCallback<A> gigyaLoginCallback);

    void login(ActivityResultLauncher<IntentSenderRequest> activityResultLauncher, Map<String, Object> map, GigyaLoginCallback<A> gigyaLoginCallback);

    void register(ActivityResultLauncher<IntentSenderRequest> activityResultLauncher, GigyaCallback<GigyaApiResponse> gigyaCallback);

    void revoke(GigyaCallback<GigyaApiResponse> gigyaCallback);
}
