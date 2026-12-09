package com.gigya.android.sdk.api;

import com.gigya.android.sdk.Gigya;
import com.gigya.android.sdk.GigyaCallback;
import com.gigya.android.sdk.GigyaDefinitions;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.GigyaLoginCallback;
import com.gigya.android.sdk.account.IAccountService;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.interruption.IInterruptionResolverFactory;
import com.gigya.android.sdk.interruption.tfa.models.TFAProvidersModel;
import com.gigya.android.sdk.network.GigyaError;
import com.gigya.android.sdk.network.adapter.RestAdapter;
import com.gigya.android.sdk.providers.IProviderFactory;
import com.gigya.android.sdk.providers.IProviderPermissionsCallback;
import com.gigya.android.sdk.providers.provider.Provider;
import com.gigya.android.sdk.providers.provider.ProviderCallback;
import com.gigya.android.sdk.reporting.ReportingManager;
import com.gigya.android.sdk.schema.GigyaSchema;
import com.gigya.android.sdk.session.ISessionService;
import com.gigya.android.sdk.session.SessionInfo;
import com.gigya.android.sdk.utils.DeviceUtils;
import com.gigya.android.sdk.utils.ObjectUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class BusinessApiService<A extends GigyaAccount> implements IBusinessApiService<A> {
    private static final String LOG_TAG = "BusinessApiService";
    private final IAccountService<A> _accountService;
    private final IApiService _apiService;
    private final IInterruptionResolverFactory _interruptionsHandler;
    private final IProviderFactory _providerFactory;
    private final IApiRequestFactory _reqFactory;
    protected final ISessionService _sessionService;

    public BusinessApiService(ISessionService iSessionService, IAccountService<A> iAccountService, IApiService iApiService, IApiRequestFactory iApiRequestFactory, IProviderFactory iProviderFactory, IInterruptionResolverFactory iInterruptionResolverFactory) {
        this._sessionService = iSessionService;
        this._accountService = iAccountService;
        this._apiService = iApiService;
        this._reqFactory = iApiRequestFactory;
        this._providerFactory = iProviderFactory;
        this._interruptionsHandler = iInterruptionResolverFactory;
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void getSDKConfig() {
        this._apiService.getSdkConfig(new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.1
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                GigyaLogger.debug(BusinessApiService.LOG_TAG, "getSDKConfig: success");
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                GigyaLogger.error(BusinessApiService.LOG_TAG, "getSDKConfig: failed to fetch configuration");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWithNewSession(GigyaApiResponse gigyaApiResponse) {
        if (gigyaApiResponse.containsNested("sessionInfo.sessionSecret")) {
            this._sessionService.setSession((SessionInfo) gigyaApiResponse.getField("sessionInfo", SessionInfo.class));
            this._accountService.invalidateAccount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCachedAccount(GigyaApiResponse gigyaApiResponse) {
        this._accountService.setAccount(gigyaApiResponse.asJson());
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void handleAccountApiResponse(GigyaApiResponse gigyaApiResponse, GigyaLoginCallback<A> gigyaLoginCallback) {
        if (gigyaApiResponse.getErrorCode() != 0) {
            if (gigyaLoginCallback != null) {
                this._interruptionsHandler.resolve(gigyaApiResponse, gigyaLoginCallback);
                return;
            }
            return;
        }
        GigyaAccount gigyaAccount = (GigyaAccount) gigyaApiResponse.parseAccountTo(this._accountService.getAccountSchema());
        if (gigyaAccount == null) {
            gigyaLoginCallback.onError(GigyaError.cancelledOperationWith("Operation cancelled: account failed to parse"));
            return;
        }
        updateWithNewSession(gigyaApiResponse);
        updateCachedAccount(gigyaApiResponse);
        if (gigyaLoginCallback != null) {
            gigyaLoginCallback.onSuccess(gigyaAccount);
        }
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public IAccountService<A> getAccountService() {
        return this._accountService;
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public <V> void send(String str, Map<String, Object> map, int i, final Class<V> cls, final GigyaCallback<V> gigyaCallback) {
        this._apiService.send(this._reqFactory.create(str, map, RestAdapter.HttpMethod.fromInt(i)), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.2
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    Class cls2 = cls;
                    if (cls2 == GigyaApiResponse.class) {
                        gigyaCallback.onSuccess(gigyaApiResponse);
                        return;
                    } else {
                        gigyaCallback.onSuccess(gigyaApiResponse.parseTo(cls2));
                        return;
                    }
                }
                gigyaCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public <V> void send(String str, Map<String, Object> map, Map<String, String> map2, final Class<V> cls, final GigyaCallback<V> gigyaCallback) {
        this._apiService.send(this._reqFactory.create(str, map, RestAdapter.HttpMethod.POST, new HashMap<>(map2)), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.3
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    Class cls2 = cls;
                    if (cls2 == GigyaApiResponse.class) {
                        gigyaCallback.onSuccess(gigyaApiResponse);
                        return;
                    } else {
                        gigyaCallback.onSuccess(gigyaApiResponse.parseTo(cls2));
                        return;
                    }
                }
                gigyaCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void logout(final GigyaCallback<GigyaApiResponse> gigyaCallback) {
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_LOGOUT, null, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.4
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                GigyaLogger.debug(BusinessApiService.LOG_TAG, "logOut: Success");
                GigyaCallback gigyaCallback2 = gigyaCallback;
                if (gigyaCallback2 != null) {
                    gigyaCallback2.onSuccess(gigyaApiResponse);
                }
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                ReportingManager.get().error(Gigya.VERSION, "core", "Logout request failed");
                GigyaLogger.error(BusinessApiService.LOG_TAG, "logOut: Failed");
                GigyaCallback gigyaCallback2 = gigyaCallback;
                if (gigyaCallback2 != null) {
                    gigyaCallback2.onError(gigyaError);
                }
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void login(Map<String, Object> map, final GigyaLoginCallback<A> gigyaLoginCallback) {
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_LOGIN, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.5
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                BusinessApiService.this.handleAccountApiResponse(gigyaApiResponse, gigyaLoginCallback);
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaLoginCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void login(String str, Map<String, Object> map, final GigyaLoginCallback<A> gigyaLoginCallback) {
        String str2;
        map.put("provider", str);
        Provider providerProviderFor = this._providerFactory.providerFor(str, new ProviderCallback() { // from class: com.gigya.android.sdk.api.BusinessApiService.6
            @Override // com.gigya.android.sdk.providers.provider.ProviderCallback
            public void onProviderSession(String str3, SessionInfo sessionInfo, Runnable runnable) {
                GigyaLoginCallback gigyaLoginCallback2 = gigyaLoginCallback;
                if (gigyaLoginCallback2 != null) {
                    gigyaLoginCallback2.onIntermediateLoad();
                }
                BusinessApiService.this._sessionService.setSession(sessionInfo);
                runnable.run();
                BusinessApiService.this._accountService.invalidateAccount();
                BusinessApiService.this.getAccount(gigyaLoginCallback);
            }

            @Override // com.gigya.android.sdk.providers.provider.ProviderCallback
            public void onProviderSessions(Map<String, Object> map2, Runnable runnable) {
                GigyaLoginCallback gigyaLoginCallback2 = gigyaLoginCallback;
                if (gigyaLoginCallback2 != null) {
                    gigyaLoginCallback2.onIntermediateLoad();
                }
                BusinessApiService.this.notifyNativeSocialLogin(map2, gigyaLoginCallback, runnable);
            }

            @Override // com.gigya.android.sdk.providers.provider.ProviderCallback
            public void onCanceled() {
                GigyaLoginCallback gigyaLoginCallback2 = gigyaLoginCallback;
                if (gigyaLoginCallback2 != null) {
                    gigyaLoginCallback2.onOperationCanceled();
                }
            }

            @Override // com.gigya.android.sdk.providers.provider.ProviderCallback
            public void onError(GigyaApiResponse gigyaApiResponse) {
                BusinessApiService.this.handleAccountApiResponse(gigyaApiResponse, gigyaLoginCallback);
            }
        });
        if (map.containsKey("regToken")) {
            providerProviderFor.setRegToken((String) map.get("regToken"));
        }
        if (!map.containsKey("loginMode")) {
            str2 = "standard";
        } else {
            str2 = (String) map.get("loginMode");
        }
        providerProviderFor.login(map, str2);
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void verifyLogin(String str, GigyaCallback<A> gigyaCallback) {
        verifyLogin(str, new HashMap(), gigyaCallback);
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void verifyLogin(String str, Map<String, Object> map, final GigyaCallback<A> gigyaCallback) {
        if (!this._sessionService.isValid()) {
            GigyaLogger.error(LOG_TAG, "Action requires a valid session");
            if (gigyaCallback != null) {
                gigyaCallback.onError(GigyaError.unauthorizedUser());
            }
        }
        if (str != null) {
            map.put("UID", str);
        }
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_VERIFY_LOGIN, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.7
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    GigyaAccount gigyaAccount = (GigyaAccount) gigyaApiResponse.parseAccountTo(BusinessApiService.this._accountService.getAccountSchema());
                    if (gigyaAccount != null) {
                        BusinessApiService.this.updateWithNewSession(gigyaApiResponse);
                        BusinessApiService.this.updateCachedAccount(gigyaApiResponse);
                        gigyaCallback.onSuccess(gigyaAccount);
                        return;
                    }
                    gigyaCallback.onError(GigyaError.cancelledOperationWith("Operation cancelled: account failed to parse"));
                    return;
                }
                gigyaCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void notifyNativeSocialLogin(Map<String, Object> map, final GigyaLoginCallback<A> gigyaLoginCallback, final Runnable runnable) {
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_NOTIFY_SOCIAL_LOGIN, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.8
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    BusinessApiService.this.updateWithNewSession(gigyaApiResponse);
                    BusinessApiService.this.getAccount(gigyaLoginCallback);
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                        return;
                    }
                    return;
                }
                BusinessApiService.this.handleAccountApiResponse(gigyaApiResponse, gigyaLoginCallback);
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaLoginCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void finalizeRegistration(Map<String, Object> map, final GigyaLoginCallback<A> gigyaLoginCallback) {
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_FINALIZE_REGISTRATION, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.9
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                BusinessApiService.this.handleAccountApiResponse(gigyaApiResponse, gigyaLoginCallback);
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaLoginCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void register(final Map<String, Object> map, final GigyaLoginCallback<A> gigyaLoginCallback) {
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_INIT_REGISTRATION, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.10
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    String str = (String) gigyaApiResponse.getField("regToken", String.class);
                    if (str != null) {
                        map.put("regToken", str);
                        if (!map.containsKey("finalizeRegistration")) {
                            map.put("finalizeRegistration", true);
                        }
                        BusinessApiService.this._apiService.send(BusinessApiService.this._reqFactory.create(GigyaDefinitions.API.API_REGISTER, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.10.1
                            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
                            public void onApiSuccess(GigyaApiResponse gigyaApiResponse2) {
                                BusinessApiService.this.handleAccountApiResponse(gigyaApiResponse2, gigyaLoginCallback);
                            }

                            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
                            public void onApiError(GigyaError gigyaError) {
                                gigyaLoginCallback.onError(gigyaError);
                            }
                        });
                        return;
                    }
                    ReportingManager.get().error(Gigya.VERSION, "core", "initRegistration produced null regToken");
                    GigyaLogger.error(BusinessApiService.LOG_TAG, "register: ionitRegistration produced null regToken");
                    gigyaLoginCallback.onError(GigyaError.generalError());
                    return;
                }
                gigyaLoginCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaLoginCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void getAccount(GigyaCallback<A> gigyaCallback) {
        getAccount((Map<String, Object>) null, gigyaCallback);
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void getAccount(boolean z, GigyaCallback<A> gigyaCallback) {
        if (z) {
            this._accountService.invalidateAccount();
        }
        getAccount(gigyaCallback);
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    @Deprecated
    public void getAccount(String[] strArr, String[] strArr2, GigyaCallback<A> gigyaCallback) {
        String strCommaConcat = ObjectUtils.commaConcat(strArr);
        String strCommaConcat2 = ObjectUtils.commaConcat(strArr2);
        HashMap map = new HashMap();
        map.put("include", strCommaConcat);
        map.put("extraProfileFields", strCommaConcat2);
        getAccount(map, gigyaCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void getAccount(Map<String, Object> map, final GigyaCallback<A> gigyaCallback) {
        if (gigyaCallback == 0) {
            return;
        }
        if (!this._sessionService.isValid() && map != null && !map.containsKey("regToken")) {
            GigyaLogger.error(LOG_TAG, "Action requires a valid session");
            gigyaCallback.onError(GigyaError.unauthorizedUser());
        } else if (this._accountService.isCachedAccount()) {
            GigyaLogger.debug(LOG_TAG, "getAccount: Cached account used");
            gigyaCallback.onSuccess(this._accountService.getAccount());
        } else {
            this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_GET_ACCOUNT_INFO, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.11
                @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
                public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                    if (gigyaApiResponse.getErrorCode() == 0) {
                        GigyaAccount gigyaAccount = (GigyaAccount) gigyaApiResponse.parseAccountTo(BusinessApiService.this._accountService.getAccountSchema());
                        if (gigyaAccount != null) {
                            BusinessApiService.this.updateCachedAccount(gigyaApiResponse);
                            gigyaCallback.onSuccess(gigyaAccount);
                            return;
                        } else {
                            gigyaCallback.onError(GigyaError.cancelledOperationWith("Operation cancelled: account failed to parse"));
                            return;
                        }
                    }
                    gigyaCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
                }

                @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
                public void onApiError(GigyaError gigyaError) {
                    gigyaCallback.onError(gigyaError);
                }
            });
        }
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void setAccount(A a, final GigyaCallback<A> gigyaCallback) {
        if (gigyaCallback == null) {
            return;
        }
        if (!this._sessionService.isValid()) {
            GigyaLogger.error(LOG_TAG, "Action requires a valid session");
            gigyaCallback.onError(GigyaError.unauthorizedUser());
        }
        IAccountService<A> iAccountService = this._accountService;
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_SET_ACCOUNT_INFO, iAccountService.calculateDiff(iAccountService.getAccount(), a), RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.12
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    BusinessApiService.this._accountService.invalidateAccount();
                    BusinessApiService.this.getAccount(gigyaCallback);
                } else {
                    gigyaCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
                }
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void setAccount(Map<String, Object> map, final GigyaCallback<A> gigyaCallback) {
        if (!this._sessionService.isValid()) {
            GigyaLogger.error(LOG_TAG, "Action requires a valid session");
            if (gigyaCallback != null) {
                gigyaCallback.onError(GigyaError.unauthorizedUser());
            }
        }
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_SET_ACCOUNT_INFO, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.13
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    BusinessApiService.this._accountService.invalidateAccount();
                    BusinessApiService.this.getAccount(gigyaCallback);
                } else {
                    gigyaCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
                }
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void verifySession(final GigyaCallback<GigyaApiResponse> gigyaCallback) {
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_IS_SESSION_VALID, new HashMap(), RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.14
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    gigyaCallback.onSuccess(gigyaApiResponse);
                } else {
                    gigyaCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
                }
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void refreshNativeProviderSession(Map<String, Object> map, final IProviderPermissionsCallback iProviderPermissionsCallback) {
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_REFRESH_PROVIDER_SESSION, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.15
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    BusinessApiService.this._accountService.invalidateAccount();
                    iProviderPermissionsCallback.granted();
                } else {
                    iProviderPermissionsCallback.failed(GigyaError.fromResponse(gigyaApiResponse).getLocalizedMessage());
                }
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                iProviderPermissionsCallback.failed(gigyaError.getLocalizedMessage());
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void forgotPassword(Map<String, Object> map, final GigyaCallback<GigyaApiResponse> gigyaCallback) {
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_RESET_PASSWORD, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.16
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    gigyaCallback.onSuccess(gigyaApiResponse);
                } else {
                    gigyaCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
                }
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void addConnection(String str, GigyaLoginCallback<A> gigyaLoginCallback) {
        addConnection(str, new HashMap(), gigyaLoginCallback);
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void addConnection(String str, Map<String, Object> map, final GigyaLoginCallback<A> gigyaLoginCallback) {
        if (!this._sessionService.isValid()) {
            GigyaLogger.error(LOG_TAG, "Action requires a valid session");
            if (gigyaLoginCallback != null) {
                gigyaLoginCallback.onError(GigyaError.unauthorizedUser());
            }
        }
        map.put("provider", str);
        this._providerFactory.providerFor(str, new ProviderCallback() { // from class: com.gigya.android.sdk.api.BusinessApiService.17
            @Override // com.gigya.android.sdk.providers.provider.ProviderCallback
            public void onProviderSession(String str2, SessionInfo sessionInfo, Runnable runnable) {
                GigyaLoginCallback gigyaLoginCallback2 = gigyaLoginCallback;
                if (gigyaLoginCallback2 != null) {
                    gigyaLoginCallback2.onIntermediateLoad();
                }
                runnable.run();
                BusinessApiService.this._accountService.invalidateAccount();
                BusinessApiService.this.getAccount(gigyaLoginCallback);
            }

            @Override // com.gigya.android.sdk.providers.provider.ProviderCallback
            public void onProviderSessions(Map<String, Object> map2, Runnable runnable) {
                GigyaLoginCallback gigyaLoginCallback2 = gigyaLoginCallback;
                if (gigyaLoginCallback2 != null) {
                    gigyaLoginCallback2.onIntermediateLoad();
                }
                BusinessApiService.this.notifyNativeSocialLogin(map2, gigyaLoginCallback, runnable);
            }

            @Override // com.gigya.android.sdk.providers.provider.ProviderCallback
            public void onCanceled() {
                GigyaLoginCallback gigyaLoginCallback2 = gigyaLoginCallback;
                if (gigyaLoginCallback2 != null) {
                    gigyaLoginCallback2.onOperationCanceled();
                }
            }

            @Override // com.gigya.android.sdk.providers.provider.ProviderCallback
            public void onError(GigyaApiResponse gigyaApiResponse) {
                BusinessApiService.this.handleAccountApiResponse(gigyaApiResponse, gigyaLoginCallback);
            }
        }).login(map, "connect");
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void removeConnection(String str, GigyaCallback<GigyaApiResponse> gigyaCallback) {
        if (!this._sessionService.isValid()) {
            GigyaLogger.error(LOG_TAG, "Action requires a valid session");
            if (gigyaCallback != null) {
                gigyaCallback.onError(GigyaError.unauthorizedUser());
            }
        }
        HashMap map = new HashMap();
        map.put("provider", str);
        removeConnection(map, gigyaCallback);
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void removeConnection(Map<String, Object> map, final GigyaCallback<GigyaApiResponse> gigyaCallback) {
        if (!this._sessionService.isValid()) {
            GigyaLogger.error(LOG_TAG, "Action requires a valid session");
            if (gigyaCallback != null) {
                gigyaCallback.onError(GigyaError.unauthorizedUser());
            }
        }
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_REMOVE_CONNECTION, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.18
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    gigyaCallback.onSuccess(gigyaApiResponse);
                } else {
                    gigyaCallback.onError(GigyaError.fromResponse(gigyaApiResponse));
                }
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void isAvailableLoginId(String str, final GigyaCallback<Boolean> gigyaCallback) {
        HashMap map = new HashMap();
        map.put("loginID", str);
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_IS_AVAILABLE_LOGIN_ID, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.19
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                Boolean bool = (Boolean) gigyaApiResponse.getField("isAvailable", Boolean.class);
                bool.booleanValue();
                gigyaCallback.onSuccess(bool);
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void getSchema(Map<String, Object> map, GigyaCallback<GigyaSchema> gigyaCallback) {
        if (map == null) {
            map = new HashMap<>();
        }
        send(GigyaDefinitions.API.API_GET_SCHEMA, map, RestAdapter.HttpMethod.POST.intValue(), GigyaSchema.class, gigyaCallback);
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void getConflictingAccounts(String str, final GigyaCallback<GigyaApiResponse> gigyaCallback) {
        HashMap map = new HashMap();
        map.put("regToken", str);
        this._apiService.send(this._reqFactory.create(GigyaDefinitions.API.API_GET_CONFLICTING_ACCOUNTS, map, RestAdapter.HttpMethod.POST), false, new ApiService.IApiServiceResponse() { // from class: com.gigya.android.sdk.api.BusinessApiService.20
            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiSuccess(GigyaApiResponse gigyaApiResponse) {
                gigyaCallback.onSuccess(gigyaApiResponse);
            }

            @Override // com.gigya.android.sdk.api.ApiService.IApiServiceResponse
            public void onApiError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void getTFAProviders(String str, GigyaCallback<TFAProvidersModel> gigyaCallback) {
        HashMap map = new HashMap();
        map.put("regToken", str);
        send(GigyaDefinitions.API.API_TFA_GET_PROVIDERS, map, RestAdapter.POST, TFAProvidersModel.class, gigyaCallback);
    }

    @Override // com.gigya.android.sdk.api.IBusinessApiService
    public void updateDevice(String str, final GigyaCallback<GigyaApiResponse> gigyaCallback) {
        if (!this._sessionService.isValid()) {
            gigyaCallback.onError(GigyaError.unauthorizedUser());
            return;
        }
        HashMap map = new HashMap();
        map.put("platform", "android");
        map.put("man", DeviceUtils.getManufacturer());
        map.put("os", DeviceUtils.getOsVersion());
        map.put("pushToken", str);
        send(GigyaDefinitions.API.API_AUTH_UPDATE_DEVICE, map, RestAdapter.POST, GigyaApiResponse.class, new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.api.BusinessApiService.21
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(GigyaApiResponse gigyaApiResponse) {
                gigyaCallback.onSuccess(gigyaApiResponse);
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError gigyaError) {
                gigyaCallback.onError(gigyaError);
            }
        });
    }
}
