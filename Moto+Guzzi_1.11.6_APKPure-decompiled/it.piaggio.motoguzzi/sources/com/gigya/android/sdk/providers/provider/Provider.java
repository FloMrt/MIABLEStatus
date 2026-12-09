package com.gigya.android.sdk.providers.provider;

import android.content.Context;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.api.GigyaApiResponse;
import com.gigya.android.sdk.network.GigyaError;
import com.gigya.android.sdk.persistence.IPersistenceService;
import com.gigya.android.sdk.session.SessionInfo;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Provider implements IProvider {
    private static final String LOG_TAG = "Provider";
    boolean _connecting = false;
    protected final Context _context;
    String _loginMode;
    ProviderCallback _providerCallback;
    private final IPersistenceService _psService;
    private String _regToken;

    public Provider(Context context, IPersistenceService iPersistenceService, ProviderCallback providerCallback) {
        this._context = context;
        this._psService = iPersistenceService;
        this._providerCallback = providerCallback;
    }

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    public void logout() {
        this._connecting = false;
    }

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    public void onCanceled() {
        this._connecting = false;
        this._providerCallback.onCanceled();
    }

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    public void onLoginSuccess(Map<String, Object> map, String str, String str2) {
        String str3;
        this._connecting = false;
        GigyaLogger.debug(LOG_TAG, "onLoginSuccess: provider = " + getName() + ", providerSessions = " + str);
        map.put("providerSessions", str);
        map.put("loginMode", str2);
        if (str2.equals("link") && (str3 = this._regToken) != null) {
            map.put("regToken", str3);
        }
        this._providerCallback.onProviderSessions(map, new Runnable() { // from class: com.gigya.android.sdk.providers.provider.Provider.1
            @Override // java.lang.Runnable
            public void run() {
                Provider.this._psService.addSocialProvider(Provider.this.getName());
            }
        });
    }

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    public void onLoginSuccess(String str, SessionInfo sessionInfo) {
        this._connecting = false;
        GigyaLogger.debug(LOG_TAG, "onLoginSuccess: provider = " + getName() + ", sessionToken = " + sessionInfo.getSessionToken());
        this._providerCallback.onProviderSession(str, sessionInfo, new Runnable() { // from class: com.gigya.android.sdk.providers.provider.Provider.2
            @Override // java.lang.Runnable
            public void run() {
                Provider.this._psService.addSocialProvider(Provider.this.getName());
            }
        });
    }

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    public void onLoginFailed(String str) {
        this._connecting = false;
        GigyaLogger.debug(LOG_TAG, "onProviderLoginFailed: provider = " + getName() + ", error =" + str);
        this._providerCallback.onError(new GigyaApiResponse(GigyaError.errorFrom(str).getData()));
    }

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    public void onLoginFailed(GigyaApiResponse gigyaApiResponse) {
        this._connecting = false;
        GigyaLogger.debug(LOG_TAG, "onProviderLoginFailed: provider = " + getName() + ", error =" + gigyaApiResponse.toString());
        this._providerCallback.onError(gigyaApiResponse);
    }

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    public void setRegToken(String str) {
        this._regToken = str;
    }
}
