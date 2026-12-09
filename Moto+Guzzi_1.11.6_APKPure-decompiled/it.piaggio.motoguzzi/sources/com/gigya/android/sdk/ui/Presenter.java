package com.gigya.android.sdk.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.facebook.internal.ServerProtocol;
import com.gigya.android.sdk.Config;
import com.gigya.android.sdk.Gigya;
import com.gigya.android.sdk.GigyaLoginCallback;
import com.gigya.android.sdk.GigyaPluginCallback;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.api.IBusinessApiService;
import com.gigya.android.sdk.providers.sso.GigyaSSOLoginActivity;
import com.gigya.android.sdk.ui.plugin.IWebViewFragmentFactory;
import com.gigya.android.sdk.ui.provider.ProviderFragment;
import com.gigya.android.sdk.utils.UrlUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class Presenter<A extends GigyaAccount> implements IPresenter<A> {
    public static final String ARG_OBFUSCATE = "arg_obfuscate";
    public static final String ARG_STYLE_SHOW_FULL_SCREEN = "arg_style_show_full_screen";
    private static final String REDIRECT_URI = "gsapi://result/";
    private final Config _config;
    private final Context _context;
    private final IWebViewFragmentFactory<A> _pfgFactory;
    private static SparseArray<HostActivity.HostActivityLifecycleCallbacks> lifecycleSparse = new SparseArray<>();
    private static SparseArray<WebLoginActivity.WebLoginActivityCallback> webLoginLifecycleSparse = new SparseArray<>();
    private static SparseArray<GigyaSSOLoginActivity.SSOLoginActivityCallback> ssoLoginLifecycleSparse = new SparseArray<>();

    public static class Consts {
        public static final String CONTAINER_ID = "pluginContainer";
        public static final int JS_TIMEOUT = 10000;
        public static final String ON_JS_EXCEPTION = "on_js_exception";
        public static final String ON_JS_LOAD_ERROR = "on_js_load_error";
        public static final String REDIRECT_URL_SCHEME = "gsapi";
    }

    public Presenter(Context context, Config config, IWebViewFragmentFactory<A> iWebViewFragmentFactory) {
        this._context = context;
        this._config = config;
        this._pfgFactory = iWebViewFragmentFactory;
    }

    @Override // com.gigya.android.sdk.ui.IPresenter
    public void showPlugin(final boolean z, final String str, final boolean z2, final Map<String, Object> map, final GigyaPluginCallback<A> gigyaPluginCallback) {
        if (!map.containsKey("lang")) {
            map.put("lang", "en");
        }
        if (!map.containsKey("deviceType")) {
            map.put("deviceType", "mobile");
        }
        HostActivity.present(this._context, new HostActivity.HostActivityLifecycleCallbacks() { // from class: com.gigya.android.sdk.ui.Presenter.1
            @Override // com.gigya.android.sdk.ui.HostActivity.HostActivityLifecycleCallbacks
            public void onCreate(AppCompatActivity appCompatActivity, Bundle bundle) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean(Presenter.ARG_STYLE_SHOW_FULL_SCREEN, z2);
                bundle2.putBoolean(Presenter.ARG_OBFUSCATE, z);
                Presenter.this._pfgFactory.showPluginFragment(appCompatActivity, str, map, bundle2, gigyaPluginCallback);
            }
        });
    }

    @Override // com.gigya.android.sdk.ui.IPresenter
    public void showNativeLoginProviders(List<String> list, final IBusinessApiService iBusinessApiService, final Map<String, Object> map, final GigyaLoginCallback<A> gigyaLoginCallback) {
        map.put("enabledProviders", TextUtils.join(",", list));
        final String presentationUrl = getPresentationUrl(map, "login");
        HostActivity.present(this._context, new HostActivity.HostActivityLifecycleCallbacks() { // from class: com.gigya.android.sdk.ui.Presenter.2
            @Override // com.gigya.android.sdk.ui.HostActivity.HostActivityLifecycleCallbacks
            public void onCreate(AppCompatActivity appCompatActivity, Bundle bundle) {
                Bundle bundle2 = new Bundle();
                bundle2.putString(ProviderFragment.ARG_TITLE, "Sign in");
                bundle2.putString(ProviderFragment.ARG_URL, presentationUrl);
                bundle2.putString(ProviderFragment.ARG_REDIRECT_PREFIX, Consts.REDIRECT_URL_SCHEME);
                bundle2.putSerializable(WebViewFragment.ARG_PARAMS, (HashMap) map);
                Presenter.this._pfgFactory.showProviderFragment(appCompatActivity, iBusinessApiService, map, bundle2, gigyaLoginCallback);
            }
        });
    }

    @Override // com.gigya.android.sdk.ui.IPresenter
    public String getPresentationUrl(Map<String, Object> map, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        HashMap map2 = new HashMap();
        map2.put("apiKey", this._config.getApiKey());
        map2.put("requestType", str);
        if (map.containsKey("enabledProviders") && (str5 = (String) map.get("enabledProviders")) != null) {
            map2.put("enabledProviders", str5);
        }
        if (map.containsKey("disabledProviders") && (str4 = (String) map.get("disabledProviders")) != null) {
            map2.put("disabledProviders", str4);
        }
        if (map.containsKey("lang") && (str3 = (String) map.get("lang")) != null) {
            map2.put("lang", str3);
        }
        if (map.containsKey("cid") && (str2 = (String) map.get("cid")) != null) {
            map2.put("cid", str2);
        }
        map2.put(ServerProtocol.DIALOG_PARAM_SDK_VERSION, Gigya.VERSION);
        map2.put(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, REDIRECT_URI);
        return String.format("%s://%s.%s/%s?%s", TournamentShareDialogURIBuilder.scheme, "socialize", this._config.getApiDomain(), "gs/mobile/loginui.aspx", UrlUtils.buildEncodedQuery(map2));
    }

    public static int addLifecycleCallbacks(HostActivity.HostActivityLifecycleCallbacks hostActivityLifecycleCallbacks) {
        int iHashCode = hostActivityLifecycleCallbacks.hashCode();
        lifecycleSparse.append(iHashCode, hostActivityLifecycleCallbacks);
        return iHashCode;
    }

    public static HostActivity.HostActivityLifecycleCallbacks getCallbacks(int i) {
        return lifecycleSparse.get(i);
    }

    public static int addWebLoginLifecycleCallback(WebLoginActivity.WebLoginActivityCallback webLoginActivityCallback) {
        int iHashCode = webLoginActivityCallback.hashCode();
        webLoginLifecycleSparse.append(iHashCode, webLoginActivityCallback);
        return iHashCode;
    }

    public static WebLoginActivity.WebLoginActivityCallback getWebLoginCallback(int i) {
        return webLoginLifecycleSparse.get(i);
    }

    public static int addSSOLoginLifecycleCallback(GigyaSSOLoginActivity.SSOLoginActivityCallback sSOLoginActivityCallback) {
        int iHashCode = sSOLoginActivityCallback.hashCode();
        ssoLoginLifecycleSparse.append(iHashCode, sSOLoginActivityCallback);
        return iHashCode;
    }

    public static GigyaSSOLoginActivity.SSOLoginActivityCallback getSSOLoginCallback(int i) {
        return ssoLoginLifecycleSparse.get(i);
    }

    public static void flushLifecycleCallbacks(int i) {
        lifecycleSparse.remove(i);
    }

    public static void flushWebLoginLifecycleCallback(int i) {
        webLoginLifecycleSparse.remove(i);
    }

    public static void flushSSOLoginLifecycleCallback(int i) {
        ssoLoginLifecycleSparse.remove(i);
    }

    public static void flush() {
        lifecycleSparse.clear();
        webLoginLifecycleSparse.clear();
        System.gc();
    }
}
