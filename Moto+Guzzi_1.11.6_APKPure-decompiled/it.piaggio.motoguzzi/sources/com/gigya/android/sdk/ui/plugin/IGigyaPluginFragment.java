package com.gigya.android.sdk.ui.plugin;

import android.content.Intent;
import android.view.View;
import com.gigya.android.sdk.GigyaPluginCallback;
import com.gigya.android.sdk.account.models.GigyaAccount;

/* JADX INFO: loaded from: classes3.dex */
public interface IGigyaPluginFragment<A extends GigyaAccount> {
    void dismissWhenDone();

    void evaluateActivityResult(int i, int i2, Intent intent);

    void evaluatePermissionsResult(int i, String[] strArr, int[] iArr);

    void loadUrl(View view);

    void setCallback(GigyaPluginCallback<A> gigyaPluginCallback);

    void setHtml(String str);

    void setUpUiElements(View view);

    void setUpWebViewElement();
}
