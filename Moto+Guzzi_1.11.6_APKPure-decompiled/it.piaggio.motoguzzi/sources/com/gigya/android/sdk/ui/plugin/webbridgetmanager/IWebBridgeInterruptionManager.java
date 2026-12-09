package com.gigya.android.sdk.ui.plugin.webbridgetmanager;

import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.network.GigyaError;
import com.gigya.android.sdk.ui.plugin.GigyaPluginFragment;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface IWebBridgeInterruptionManager<A extends GigyaAccount> {
    void interruptionHandler(GigyaError gigyaError);

    boolean overrideEvent(String str);

    void responseManager(String str, Map<String, Object> map, A a, GigyaPluginFragment.IBridgeCallbacks<A> iBridgeCallbacks);
}
