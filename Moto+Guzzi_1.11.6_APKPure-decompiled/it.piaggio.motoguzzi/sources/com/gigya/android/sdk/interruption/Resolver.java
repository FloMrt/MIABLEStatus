package com.gigya.android.sdk.interruption;

import com.gigya.android.sdk.GigyaLoginCallback;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.api.GigyaApiResponse;
import com.gigya.android.sdk.api.IBusinessApiService;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class Resolver<A extends GigyaAccount> {
    protected final IBusinessApiService<A> _businessApiService;
    protected final GigyaApiResponse _interruption;
    protected final GigyaLoginCallback<A> _loginCallback;

    public Resolver(GigyaLoginCallback<A> gigyaLoginCallback, GigyaApiResponse gigyaApiResponse, IBusinessApiService<A> iBusinessApiService) {
        this._loginCallback = gigyaLoginCallback;
        this._interruption = gigyaApiResponse;
        this._businessApiService = iBusinessApiService;
    }

    public String getRegToken() {
        return (String) this._interruption.getField("regToken", String.class);
    }

    protected void finalizeRegistration(Runnable runnable) {
        HashMap map = new HashMap();
        map.put("regToken", getRegToken());
        map.put("include", "profile,data,emails,subscriptions,preferences");
        map.put("includeUserInfo", "true");
        this._businessApiService.finalizeRegistration(map, this._loginCallback);
        if (runnable != null) {
            runnable.run();
        }
    }
}
