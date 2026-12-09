package com.gigya.android.sdk.ui.plugin;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.gigya.android.sdk.GigyaLoginCallback;
import com.gigya.android.sdk.GigyaPluginCallback;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.api.IBusinessApiService;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface IWebViewFragmentFactory<A extends GigyaAccount> {
    void showPluginFragment(AppCompatActivity appCompatActivity, String str, Map<String, Object> map, Bundle bundle, GigyaPluginCallback<A> gigyaPluginCallback);

    void showProviderFragment(AppCompatActivity appCompatActivity, IBusinessApiService iBusinessApiService, Map<String, Object> map, Bundle bundle, GigyaLoginCallback gigyaLoginCallback);
}
