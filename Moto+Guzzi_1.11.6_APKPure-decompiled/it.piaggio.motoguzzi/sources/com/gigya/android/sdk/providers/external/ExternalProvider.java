package com.gigya.android.sdk.providers.external;

import android.content.Context;
import com.gigya.android.sdk.GigyaDefinitions;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.containers.IoCContainer;
import com.gigya.android.sdk.persistence.IPersistenceService;
import com.gigya.android.sdk.providers.provider.Provider;
import com.gigya.android.sdk.providers.provider.ProviderCallback;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.Edm;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ExternalProvider extends Provider {
    private static final String LOG_TAG = "ProviderManager";
    private final Context _context;
    private String name;
    private IoCContainer providerContainer;
    private String providersRoot;
    private IProviderWrapper wrapper;

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    @Deprecated
    public String getProviderSessions(String str, long j, String str2) {
        return null;
    }

    public ExternalProvider(Context context, IPersistenceService iPersistenceService, ProviderCallback providerCallback) {
        super(context, iPersistenceService, providerCallback);
        this._context = context;
    }

    public IProviderWrapper getWrapper() {
        try {
            Class wrapperClass = getWrapperClass(this._context, this.name, this.providersRoot);
            if (wrapperClass != null) {
                return (IProviderWrapper) this.providerContainer.get(wrapperClass);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void init(IoCContainer ioCContainer) {
        this.providerContainer = ioCContainer.m629clone();
        this.wrapper = instantiateProvider(getName());
    }

    public void setProviderName(String str) {
        if (str.equals("googleplus")) {
            str = GigyaDefinitions.Providers.GOOGLE;
        }
        this.name = str;
    }

    public void setProvidersRoot(String str) {
        this.providersRoot = str;
    }

    public static Class getWrapperClass(Context context, String str, String str2) throws ClassNotFoundException {
        String str3 = str.substring(0, 1).toUpperCase() + str.substring(1);
        try {
            return Class.forName(str2 + Edm.DELIMITER + str3 + "ProviderWrapper");
        } catch (Exception unused) {
            GigyaLogger.debug(LOG_TAG, "Unable to get provider class from absolute root path");
            try {
                return Class.forName(context.getPackageName() + Edm.DELIMITER + str2 + Edm.DELIMITER + str3 + "ProviderWrapper");
            } catch (Exception e) {
                e.printStackTrace();
                GigyaLogger.debug(LOG_TAG, "Unable to get provider class from package/root combination path");
                GigyaLogger.error(LOG_TAG, "Error getting provider class name. Check your path");
                return null;
            }
        }
    }

    private IProviderWrapper instantiateProvider(String str) {
        try {
            Class wrapperClass = getWrapperClass(this._context, str, this.providersRoot);
            if (wrapperClass == null) {
                return null;
            }
            IProviderWrapper iProviderWrapper = (IProviderWrapper) this.providerContainer.get(wrapperClass);
            if (iProviderWrapper == null) {
                iProviderWrapper = (IProviderWrapper) this.providerContainer.createInstance(wrapperClass);
            }
            this.providerContainer.bind(wrapperClass, iProviderWrapper);
            return iProviderWrapper;
        } catch (Exception e) {
            GigyaLogger.error(LOG_TAG, "Error instantiating " + str + "wrapper class");
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public String generateProviderSessions(String str, Map<String, Object> map) {
        try {
            String lowerCase = str.toLowerCase();
            switch (lowerCase.hashCode()) {
                case -1534318765:
                    if (!lowerCase.equals("googleplus")) {
                        return "";
                    }
                    break;
                case -1240244679:
                    if (!lowerCase.equals(GigyaDefinitions.Providers.GOOGLE)) {
                        return "";
                    }
                    break;
                    break;
                case -791770330:
                    if (!lowerCase.equals(GigyaDefinitions.Providers.WECHAT)) {
                        return "";
                    }
                    String str2 = (String) map.get("code");
                    return new JSONObject().put(str, new JSONObject().put("authToken", str2).put("providerUID", (String) map.get("uid"))).toString();
                case 3321844:
                    if (!lowerCase.equals(GigyaDefinitions.Providers.LINE)) {
                        return "";
                    }
                    return new JSONObject().put(str, new JSONObject().put("authToken", (String) map.get("token"))).toString();
                case 497130182:
                    if (!lowerCase.equals("facebook")) {
                        return "";
                    }
                    String str3 = (String) map.get("token");
                    return new JSONObject().put("facebook", new JSONObject().put("authToken", str3).put("tokenExpiration", ((Long) map.get("expiration")).longValue())).toString();
                default:
                    return "";
            }
            return new JSONObject().put(str, new JSONObject().put("code", (String) map.get("code"))).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    public String getName() {
        return this.name;
    }

    @Override // com.gigya.android.sdk.providers.provider.IProvider
    public void login(Map<String, Object> map, final String str) {
        IProviderWrapper iProviderWrapper = this.wrapper;
        if (iProviderWrapper == null) {
            GigyaLogger.error(LOG_TAG, "Requested login from provider that cannot be instantiated");
        } else {
            iProviderWrapper.login(this._context, map, new IProviderWrapperCallback() { // from class: com.gigya.android.sdk.providers.external.ExternalProvider.1
                @Override // com.gigya.android.sdk.providers.external.IProviderWrapperCallback
                public void onLogin(Map<String, Object> map2) {
                    ExternalProvider externalProvider = ExternalProvider.this;
                    ExternalProvider.this.onLoginSuccess(map2, externalProvider.generateProviderSessions(externalProvider.name, map2), str);
                }

                @Override // com.gigya.android.sdk.providers.external.IProviderWrapperCallback
                public void onCanceled() {
                    ExternalProvider.this.onCanceled();
                }

                @Override // com.gigya.android.sdk.providers.external.IProviderWrapperCallback
                public void onFailed(String str2) {
                    ExternalProvider.this.onLoginFailed(str2);
                }
            });
        }
    }

    @Override // com.gigya.android.sdk.providers.provider.Provider, com.gigya.android.sdk.providers.provider.IProvider
    public void logout() {
        IProviderWrapper iProviderWrapperInstantiateProvider = instantiateProvider(this.name);
        if (iProviderWrapperInstantiateProvider == null) {
            GigyaLogger.error(LOG_TAG, "Requested logout from provider that cannot be instantiated");
        } else {
            iProviderWrapperInstantiateProvider.logout();
        }
    }

    public static String getPath() {
        return "gigya.providers";
    }
}
