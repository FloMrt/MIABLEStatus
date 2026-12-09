package com.gigya.android.sdk.api;

import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import com.gigya.android.sdk.Config;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.account.GigyaAccountConfig;
import com.gigya.android.sdk.network.adapter.RestAdapter;
import com.gigya.android.sdk.session.ISessionService;
import com.gigya.android.sdk.utils.AuthUtils;
import com.gigya.android.sdk.utils.UrlUtils;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import org.apache.olingo.odata2.core.debug.ODataDebugResponseWrapper;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaApiRequestFactory implements IApiRequestFactory {
    private static final String LOG_TAG = "GigyaApiRequestFactory";
    private final Config _config;
    private String _sdk = "Android_7.0.7";
    private final ISessionService _sessionService;

    public GigyaApiRequestFactory(Config config, ISessionService iSessionService) {
        this._config = config;
        this._sessionService = iSessionService;
    }

    @Override // com.gigya.android.sdk.api.IApiRequestFactory
    public void setSDK(String str) {
        this._sdk = str;
    }

    @Override // com.gigya.android.sdk.api.IApiRequestFactory
    public GigyaApiRequest create(String str, Map<String, Object> map) {
        return create(str, map, RestAdapter.HttpMethod.POST);
    }

    @Override // com.gigya.android.sdk.api.IApiRequestFactory
    public GigyaApiRequest create(String str, Map<String, Object> map, RestAdapter.HttpMethod httpMethod) {
        return create(str, map, httpMethod, null);
    }

    @Override // com.gigya.android.sdk.api.IApiRequestFactory
    public GigyaApiRequest create(String str, Map<String, Object> map, RestAdapter.HttpMethod httpMethod, HashMap<String, String> map2) {
        TreeMap treeMap = new TreeMap();
        if (map != null) {
            treeMap.putAll(map);
        }
        treeMap.put(ServerProtocol.DIALOG_PARAM_SDK_VERSION, this._sdk);
        treeMap.put("targetEnv", "mobile");
        treeMap.put("httpStatusCodes", false);
        treeMap.put("format", ODataDebugResponseWrapper.ODATA_DEBUG_JSON);
        treeMap.put("apiKey", this._config.getApiKey());
        treeMap.put("nonce", System.currentTimeMillis() + "_" + new SecureRandom().nextInt());
        String gmid = this._config.getGmid();
        if (gmid != null) {
            treeMap.put("gmid", gmid);
        }
        String ucid = this._config.getUcid();
        if (ucid != null) {
            treeMap.put("ucid", ucid);
        }
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        map2.put("apikey", this._config.getApiKey());
        addAccountConfigParameters(str, treeMap);
        return new GigyaApiRequest(httpMethod, str, treeMap, map2);
    }

    @Override // com.gigya.android.sdk.api.IApiRequestFactory
    public GigyaApiHttpRequest sign(GigyaApiRequest gigyaApiRequest) {
        AuthUtils.removeAuthenticationParameters(gigyaApiRequest.getParams());
        GigyaLogger.debug(LOG_TAG, "sign: offset for signer = " + this._config.getServerOffset());
        if (this._sessionService.isValid() && !gigyaApiRequest.isAnonymous()) {
            gigyaApiRequest.getParams().put("oauth_token", this._sessionService.getSession().getSessionToken());
            AuthUtils.addAuthenticationParameters(this._sessionService.getSession().getSessionSecret(), gigyaApiRequest.getMethod().intValue(), UrlUtils.getBaseUrl(gigyaApiRequest.getApi(), this._config), gigyaApiRequest.getParams(), this._config.getServerOffset());
        } else {
            gigyaApiRequest.getParams().put("apiKey", this._config.getApiKey());
        }
        GigyaLogger.debug(LOG_TAG, "sign: request parameters:\n" + gigyaApiRequest.getParams().toString());
        return new GigyaApiHttpRequest(gigyaApiRequest.getMethod(), UrlUtils.getBaseUrl(gigyaApiRequest.getApi(), this._config), UrlUtils.buildEncodedQuery(gigyaApiRequest.getParams()), gigyaApiRequest.getHeaders());
    }

    @Override // com.gigya.android.sdk.api.IApiRequestFactory
    public GigyaApiHttpRequest unsigned(GigyaApiRequest gigyaApiRequest) {
        if (!gigyaApiRequest.getParams().containsKey("apiKey")) {
            gigyaApiRequest.getParams().put("apiKey", this._config.getApiKey());
        }
        return new GigyaApiHttpRequest(gigyaApiRequest.getMethod(), gigyaApiRequest.getApi(), UrlUtils.buildEncodedQuery(gigyaApiRequest.getParams()), gigyaApiRequest.getHeaders());
    }

    private void addAccountConfigParameters(String str, Map<String, Object> map) {
        GigyaAccountConfig gigyaAccountConfig = this._config.getGigyaAccountConfig();
        if (gigyaAccountConfig == null) {
            return;
        }
        String strJoin = gigyaAccountConfig.getInclude() != null ? TextUtils.join(",", gigyaAccountConfig.getInclude()) : null;
        String strJoin2 = gigyaAccountConfig.getExtraProfileFields() != null ? TextUtils.join(",", gigyaAccountConfig.getExtraProfileFields()) : null;
        str.hashCode();
        switch (str) {
            case "accounts.login":
            case "accounts.verifyLogin":
            case "accounts.register":
                if (!map.containsKey("include") && strJoin != null) {
                    map.put("include", strJoin);
                    break;
                }
                break;
            case "accounts.getAccountInfo":
                if (!map.containsKey("include") && strJoin != null) {
                    map.put("include", strJoin);
                }
                if (!map.containsKey("extraProfileFields") && strJoin2 != null) {
                    map.put("extraProfileFields", strJoin2);
                    break;
                }
                break;
        }
    }
}
