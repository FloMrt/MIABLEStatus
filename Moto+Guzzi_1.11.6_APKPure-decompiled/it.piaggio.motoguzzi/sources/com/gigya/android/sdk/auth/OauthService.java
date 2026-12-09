package com.gigya.android.sdk.auth;

import com.facebook.internal.ServerProtocol;
import com.gigya.android.sdk.GigyaCallback;
import com.gigya.android.sdk.api.GigyaApiResponse;
import com.gigya.android.sdk.api.IBusinessApiService;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class OauthService implements IOauthService {
    private final IBusinessApiService businessApiService;
    public Map<String, Object> loginParameters;

    public OauthService(IBusinessApiService iBusinessApiService) {
        this.businessApiService = iBusinessApiService;
    }

    private enum OauthApis {
        connect("oauth.connect"),
        authorize("oauth.authorize"),
        token("oauth.token");

        private final String api;

        OauthApis(String str) {
            this.api = str;
        }

        public String api() {
            return this.api;
        }
    }

    @Override // com.gigya.android.sdk.auth.IOauthService
    public void connect(String str, GigyaCallback<GigyaApiResponse> gigyaCallback) {
        HashMap map = new HashMap();
        map.put("Authorization", "Bearer " + str);
        this.businessApiService.send(OauthApis.connect.api, new HashMap(), map, GigyaApiResponse.class, gigyaCallback);
    }

    @Override // com.gigya.android.sdk.auth.IOauthService
    public void authorize(String str, GigyaCallback<GigyaApiResponse> gigyaCallback) {
        HashMap map = new HashMap();
        map.put(ServerProtocol.DIALOG_PARAM_RESPONSE_TYPE, "code");
        HashMap map2 = new HashMap();
        map2.put("Authorization", "Bearer " + str);
        this.businessApiService.send(OauthApis.authorize.api, map, map2, GigyaApiResponse.class, gigyaCallback);
    }

    @Override // com.gigya.android.sdk.auth.IOauthService
    public void token(String str, GigyaCallback<GigyaApiResponse> gigyaCallback) {
        HashMap map = new HashMap();
        map.put("grant_type", "authorization_code");
        map.put("code", str);
        Map<String, Object> map2 = this.loginParameters;
        if (map2 != null) {
            map.putAll(map2);
        }
        this.businessApiService.send(OauthApis.token.api, map, new HashMap(), GigyaApiResponse.class, gigyaCallback);
    }

    @Override // com.gigya.android.sdk.auth.IOauthService
    public void setLoginParams(Map<String, Object> map) {
        if (this.loginParameters == null) {
            this.loginParameters = new HashMap();
        }
        this.loginParameters.putAll(map);
    }

    @Override // com.gigya.android.sdk.auth.IOauthService
    public void clearLoginParams() {
        Map<String, Object> map = this.loginParameters;
        if (map != null) {
            map.clear();
        }
    }
}
