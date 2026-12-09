package com.gigya.android.sdk.auth;

import android.content.Intent;
import android.util.Base64;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import com.gigya.android.sdk.GigyaCallback;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.GigyaLoginCallback;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.api.GigyaApiResponse;
import com.gigya.android.sdk.api.IBusinessApiService;
import com.gigya.android.sdk.auth.models.WebAuthnAssertionResponse;
import com.gigya.android.sdk.auth.models.WebAuthnAttestationResponse;
import com.gigya.android.sdk.auth.models.WebAuthnGetOptionsResponseModel;
import com.gigya.android.sdk.auth.models.WebAuthnInitRegisterResponseModel;
import com.gigya.android.sdk.auth.models.WebAuthnKeyModel;
import com.gigya.android.sdk.auth.models.WebAuthnOptionsBinding;
import com.gigya.android.sdk.auth.models.WebAuthnOptionsModel;
import com.gigya.android.sdk.containers.IoCContainer;
import com.gigya.android.sdk.network.GigyaError;
import com.gigya.android.sdk.network.adapter.RestAdapter;
import com.gigya.android.sdk.persistence.IPersistenceService;
import com.gigya.android.sdk.session.ISessionService;
import com.gigya.android.sdk.session.SessionInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class WebAuthnService<A extends GigyaAccount> implements IWebAuthnService<A> {
    public static final String LOG_TAG = "WebAuthnService";
    private final IBusinessApiService<A> businessApiService;
    private final IoCContainer container = new IoCContainer();
    private final IFidoApiService fidoApiService;
    private final IOauthService oauthService;
    private final IPersistenceService persistenceService;
    private final ISessionService sessionService;

    public WebAuthnService(IOauthService iOauthService, IFidoApiService iFidoApiService, ISessionService iSessionService, IPersistenceService iPersistenceService, IBusinessApiService<A> iBusinessApiService) {
        this.oauthService = iOauthService;
        this.fidoApiService = iFidoApiService;
        this.sessionService = iSessionService;
        this.persistenceService = iPersistenceService;
        this.businessApiService = iBusinessApiService;
    }

    private enum WebAuthnApis {
        initRegisterCredentials("accounts.auth.fido.initRegisterCredentials"),
        getAssertionOptions("accounts.auth.fido.getAssertionOptions"),
        registerCredentials("accounts.auth.fido.registerCredentials"),
        verifyAssertion("accounts.auth.fido.verifyAssertion"),
        removeCredential("accounts.auth.fido.removeCredential");

        final String api;

        WebAuthnApis(String str) {
            this.api = str;
        }

        public String api() {
            return this.api;
        }
    }

    private void initRegistration(GigyaCallback<WebAuthnInitRegisterResponseModel> gigyaCallback) {
        this.businessApiService.send(WebAuthnApis.initRegisterCredentials.api, new HashMap(), RestAdapter.HttpMethod.POST.intValue(), WebAuthnInitRegisterResponseModel.class, gigyaCallback);
    }

    private void registerCredentials(Map<String, Object> map, GigyaCallback<GigyaApiResponse> gigyaCallback) {
        this.businessApiService.send(WebAuthnApis.registerCredentials.api, map, RestAdapter.HttpMethod.POST.intValue(), GigyaApiResponse.class, gigyaCallback);
    }

    private void getAssertionOptions(GigyaCallback<WebAuthnGetOptionsResponseModel> gigyaCallback) {
        this.businessApiService.send(WebAuthnApis.getAssertionOptions.api, new HashMap(), RestAdapter.HttpMethod.POST.intValue(), WebAuthnGetOptionsResponseModel.class, gigyaCallback);
    }

    private void verifyAssertion(Map<String, Object> map, GigyaCallback<GigyaApiResponse> gigyaCallback) {
        this.businessApiService.send(WebAuthnApis.verifyAssertion.api, map, RestAdapter.HttpMethod.POST.intValue(), GigyaApiResponse.class, gigyaCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCredential(Map<String, Object> map, GigyaCallback<GigyaApiResponse> gigyaCallback) {
        this.businessApiService.send(WebAuthnApis.removeCredential.api, map, RestAdapter.HttpMethod.POST.intValue(), GigyaApiResponse.class, gigyaCallback);
    }

    @Override // com.gigya.android.sdk.auth.IWebAuthnService
    public void register(final ActivityResultLauncher<IntentSenderRequest> activityResultLauncher, GigyaCallback<GigyaApiResponse> gigyaCallback) {
        this.container.bind(GigyaCallback.class, gigyaCallback);
        initRegistration(new GigyaCallback<WebAuthnInitRegisterResponseModel>() { // from class: com.gigya.android.sdk.auth.WebAuthnService.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(WebAuthnInitRegisterResponseModel webAuthnInitRegisterResponseModel) {
                if (webAuthnInitRegisterResponseModel == null) {
                    GigyaLogger.error(WebAuthnService.LOG_TAG, "initRegistration webAuthnInitRegisterResponseModel parse error");
                    WebAuthnService.this.notifyError(new GigyaError(200001, "initRegistration webAuthnInitRegisterResponseModel parse error"));
                } else {
                    WebAuthnOptionsModel options = webAuthnInitRegisterResponseModel.parseOptions();
                    WebAuthnService.this.container.bind(WebAuthnOptionsBinding.class, new WebAuthnOptionsBinding(webAuthnInitRegisterResponseModel.token, FidoApiService.FidoApiServiceCodes.REQUEST_CODE_REGISTER.code(), options.authenticatorSelection.authenticatorAttachment, options.user));
                    WebAuthnService.this.fidoApiService.register(activityResultLauncher, webAuthnInitRegisterResponseModel, new IFidoApiFlowError() { // from class: com.gigya.android.sdk.auth.WebAuthnService.1.1
                        @Override // com.gigya.android.sdk.auth.IFidoApiFlowError
                        public void onFlowFailedWith(GigyaError gigyaError) {
                            WebAuthnService.this.notifyError(gigyaError);
                        }
                    });
                }
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError gigyaError) {
                GigyaLogger.error(WebAuthnService.LOG_TAG, "initRegistration error:\n" + gigyaError.getData());
                WebAuthnService.this.notifyError(gigyaError);
            }
        });
    }

    public void onRegistration(WebAuthnOptionsBinding webAuthnOptionsBinding, byte[] bArr, byte[] bArr2) {
        WebAuthnAttestationResponse webAuthnAttestationResponseOnRegisterResponse = this.fidoApiService.onRegisterResponse(bArr, bArr2);
        HashMap map = new HashMap();
        map.put("attestation", webAuthnAttestationResponseOnRegisterResponse.getAttestation());
        map.put("token", webAuthnOptionsBinding.token);
        registerCredentials(map, new AnonymousClass2(webAuthnOptionsBinding, webAuthnAttestationResponseOnRegisterResponse));
    }

    /* JADX INFO: renamed from: com.gigya.android.sdk.auth.WebAuthnService$2, reason: invalid class name */
    class AnonymousClass2 extends GigyaCallback<GigyaApiResponse> {
        final /* synthetic */ WebAuthnOptionsBinding val$optionsBinding;
        final /* synthetic */ WebAuthnAttestationResponse val$webAuthnAttestationResponse;

        AnonymousClass2(WebAuthnOptionsBinding webAuthnOptionsBinding, WebAuthnAttestationResponse webAuthnAttestationResponse) {
            this.val$optionsBinding = webAuthnOptionsBinding;
            this.val$webAuthnAttestationResponse = webAuthnAttestationResponse;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.gigya.android.sdk.GigyaCallback
        public void onSuccess(GigyaApiResponse gigyaApiResponse) {
            GigyaLogger.debug(WebAuthnService.LOG_TAG, "registerCredentials success:\n" + gigyaApiResponse.asJson());
            if (gigyaApiResponse.getErrorCode() != 0) {
                GigyaLogger.error(WebAuthnService.LOG_TAG, "Response error: \n" + gigyaApiResponse.asJson());
                WebAuthnService.this.notifyError(GigyaError.fromResponse(gigyaApiResponse));
                return;
            }
            final String str = (String) gigyaApiResponse.getField("idToken", String.class);
            if (str != null) {
                WebAuthnService.this.businessApiService.getAccount(new GigyaCallback<A>() { // from class: com.gigya.android.sdk.auth.WebAuthnService.2.1
                    @Override // com.gigya.android.sdk.GigyaCallback
                    public void onSuccess(final A a) {
                        WebAuthnService.this.oauthService.connect(str, new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.auth.WebAuthnService.2.1.1
                            @Override // com.gigya.android.sdk.GigyaCallback
                            public void onSuccess(GigyaApiResponse gigyaApiResponse2) {
                                GigyaLogger.debug(WebAuthnService.LOG_TAG, "connect api success response:\n" + gigyaApiResponse2.asJson());
                                WebAuthnKeyModel passKey = WebAuthnService.this.getPassKey();
                                WebAuthnService.this.storePassKey(new WebAuthnKeyModel(AnonymousClass2.this.val$optionsBinding.userModel.name, AnonymousClass2.this.val$optionsBinding.userModel.displayName, a.getUID(), AnonymousClass2.this.val$optionsBinding.type, AnonymousClass2.this.val$webAuthnAttestationResponse.rawIdBase64));
                                if (gigyaApiResponse2.getErrorCode() == 0) {
                                    WebAuthnService.this.notifySuccess(gigyaApiResponse2);
                                    if (passKey == null) {
                                        return;
                                    }
                                    byte[] bArrDecode = Base64.decode(passKey.key.getBytes(), 11);
                                    HashMap map = new HashMap();
                                    map.put("credentialId", Base64.encodeToString(bArrDecode, 2).trim());
                                    WebAuthnService.this.removeCredential(map, new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.auth.WebAuthnService.2.1.1.1
                                        @Override // com.gigya.android.sdk.GigyaCallback
                                        public void onSuccess(GigyaApiResponse gigyaApiResponse3) {
                                            if (gigyaApiResponse3.getErrorCode() != 0) {
                                                GigyaLogger.error(WebAuthnService.LOG_TAG, "Response error: \n" + gigyaApiResponse3.asJson());
                                            }
                                        }

                                        @Override // com.gigya.android.sdk.GigyaCallback
                                        public void onError(GigyaError gigyaError) {
                                            GigyaLogger.error(WebAuthnService.LOG_TAG, "removeCredential api error: \n" + gigyaError.getData());
                                        }
                                    });
                                    return;
                                }
                                GigyaLogger.error(WebAuthnService.LOG_TAG, "Response error: \n" + gigyaApiResponse2.asJson());
                                WebAuthnService.this.notifyError(GigyaError.fromResponse(gigyaApiResponse2));
                            }

                            @Override // com.gigya.android.sdk.GigyaCallback
                            public void onError(GigyaError gigyaError) {
                                GigyaLogger.error(WebAuthnService.LOG_TAG, "connect api error: \n" + gigyaError.getData());
                                WebAuthnService.this.notifyError(gigyaError);
                            }
                        });
                    }

                    @Override // com.gigya.android.sdk.GigyaCallback
                    public void onError(GigyaError gigyaError) {
                        GigyaLogger.error(WebAuthnService.LOG_TAG, "registerCredentials: Failed to obtain account information");
                        WebAuthnService.this.notifyError(gigyaError);
                    }
                });
            } else {
                GigyaLogger.error(WebAuthnService.LOG_TAG, "registerCredentials: missing idToken");
                WebAuthnService.this.notifyError(new GigyaError(200001, "registerCredentials: missing idToken"));
            }
        }

        @Override // com.gigya.android.sdk.GigyaCallback
        public void onError(GigyaError gigyaError) {
            GigyaLogger.error(WebAuthnService.LOG_TAG, "registerCredentials error:\n" + gigyaError.getData());
            WebAuthnService.this.notifyError(gigyaError);
        }
    }

    @Override // com.gigya.android.sdk.auth.IWebAuthnService
    public void login(final ActivityResultLauncher<IntentSenderRequest> activityResultLauncher, GigyaLoginCallback<A> gigyaLoginCallback) {
        final List<WebAuthnKeyModel> passKeys = getPassKeys();
        if (passKeys.isEmpty()) {
            GigyaLogger.debug(LOG_TAG, "login error : PassKey not available");
            gigyaLoginCallback.onError(new GigyaError(200001, "PassKey not available"));
        } else {
            this.container.bind(GigyaLoginCallback.class, gigyaLoginCallback);
            getAssertionOptions(new GigyaCallback<WebAuthnGetOptionsResponseModel>() { // from class: com.gigya.android.sdk.auth.WebAuthnService.3
                @Override // com.gigya.android.sdk.GigyaCallback
                public void onSuccess(WebAuthnGetOptionsResponseModel webAuthnGetOptionsResponseModel) {
                    GigyaLogger.debug(WebAuthnService.LOG_TAG, "getAssertionOptions success:\n");
                    if (webAuthnGetOptionsResponseModel == null) {
                        GigyaLogger.error(WebAuthnService.LOG_TAG, "getAssertionOptions webAuthnGetOptionsResponseModel parse error");
                        WebAuthnService.this.notifyLoginError(new GigyaError(200001, "getAssertionOptions webAuthnGetOptionsResponseModel parse error"));
                    } else {
                        WebAuthnService.this.container.bind(WebAuthnOptionsBinding.class, new WebAuthnOptionsBinding(webAuthnGetOptionsResponseModel.token, FidoApiService.FidoApiServiceCodes.REQUEST_CODE_SIGN.code()));
                        WebAuthnService.this.fidoApiService.sign(activityResultLauncher, webAuthnGetOptionsResponseModel, passKeys, new IFidoApiFlowError() { // from class: com.gigya.android.sdk.auth.WebAuthnService.3.1
                            @Override // com.gigya.android.sdk.auth.IFidoApiFlowError
                            public void onFlowFailedWith(GigyaError gigyaError) {
                                WebAuthnService.this.notifyLoginError(gigyaError);
                            }
                        });
                    }
                }

                @Override // com.gigya.android.sdk.GigyaCallback
                public void onError(GigyaError gigyaError) {
                    GigyaLogger.error(WebAuthnService.LOG_TAG, "getAssertionOptions error:\n" + gigyaError.getData());
                    WebAuthnService.this.notifyLoginError(gigyaError);
                }
            });
        }
    }

    @Override // com.gigya.android.sdk.auth.IWebAuthnService
    public void login(ActivityResultLauncher<IntentSenderRequest> activityResultLauncher, Map<String, Object> map, GigyaLoginCallback<A> gigyaLoginCallback) {
        this.oauthService.setLoginParams(map);
        login(activityResultLauncher, gigyaLoginCallback);
    }

    public void onLogin(WebAuthnOptionsBinding webAuthnOptionsBinding, byte[] bArr, byte[] bArr2) {
        WebAuthnAssertionResponse webAuthnAssertionResponseOnSignResponse = this.fidoApiService.onSignResponse(bArr, bArr2);
        HashMap map = new HashMap();
        map.put("authenticatorAssertion", webAuthnAssertionResponseOnSignResponse.getAssertion());
        map.put("token", webAuthnOptionsBinding.token);
        verifyAssertion(map, new AnonymousClass4());
    }

    /* JADX INFO: renamed from: com.gigya.android.sdk.auth.WebAuthnService$4, reason: invalid class name */
    class AnonymousClass4 extends GigyaCallback<GigyaApiResponse> {
        AnonymousClass4() {
        }

        @Override // com.gigya.android.sdk.GigyaCallback
        public void onSuccess(GigyaApiResponse gigyaApiResponse) {
            GigyaLogger.debug(WebAuthnService.LOG_TAG, "verifyAssertion success:\n" + gigyaApiResponse.asJson());
            if (gigyaApiResponse.getErrorCode() != 0) {
                GigyaLogger.error(WebAuthnService.LOG_TAG, "Response error: \n" + gigyaApiResponse.asJson());
                WebAuthnService.this.notifyLoginError(GigyaError.fromResponse(gigyaApiResponse));
                return;
            }
            String str = (String) gigyaApiResponse.getField("idToken", String.class);
            if (str != null) {
                WebAuthnService.this.oauthService.authorize(str, new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.auth.WebAuthnService.4.1
                    @Override // com.gigya.android.sdk.GigyaCallback
                    public void onSuccess(GigyaApiResponse gigyaApiResponse2) {
                        GigyaLogger.debug(WebAuthnService.LOG_TAG, "authorize api success response:\n" + gigyaApiResponse2.asJson());
                        if (gigyaApiResponse2.getErrorCode() != 0) {
                            GigyaLogger.error(WebAuthnService.LOG_TAG, "Response error: \n" + gigyaApiResponse2.asJson());
                            WebAuthnService.this.notifyLoginError(GigyaError.fromResponse(gigyaApiResponse2));
                            return;
                        }
                        if (gigyaApiResponse2.contains("code")) {
                            WebAuthnService.this.oauthService.token((String) gigyaApiResponse2.getField("code", String.class), new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.auth.WebAuthnService.4.1.1
                                @Override // com.gigya.android.sdk.GigyaCallback
                                public void onSuccess(GigyaApiResponse gigyaApiResponse3) {
                                    GigyaLogger.debug(WebAuthnService.LOG_TAG, "token api success response:\n" + gigyaApiResponse3.asJson());
                                    if (gigyaApiResponse3.getErrorCode() == 0) {
                                        WebAuthnService.this.oauthService.clearLoginParams();
                                        WebAuthnService.this.notifySession(gigyaApiResponse3);
                                    } else {
                                        GigyaLogger.error(WebAuthnService.LOG_TAG, "Response error: \n" + gigyaApiResponse3.asJson());
                                        WebAuthnService.this.notifyLoginError(GigyaError.fromResponse(gigyaApiResponse3));
                                    }
                                }

                                @Override // com.gigya.android.sdk.GigyaCallback
                                public void onError(GigyaError gigyaError) {
                                    GigyaLogger.error(WebAuthnService.LOG_TAG, "token api error: \n" + gigyaError.getData());
                                    WebAuthnService.this.notifyLoginError(gigyaError);
                                }
                            });
                        }
                    }

                    @Override // com.gigya.android.sdk.GigyaCallback
                    public void onError(GigyaError gigyaError) {
                        GigyaLogger.error(WebAuthnService.LOG_TAG, "authorize api error: \n" + gigyaError.getData());
                        WebAuthnService.this.notifyLoginError(gigyaError);
                    }
                });
            } else {
                GigyaLogger.error(WebAuthnService.LOG_TAG, "verifyAssertion: missing idToken");
                WebAuthnService.this.notifyLoginError(new GigyaError(200001, "verifyAssertion: missing idToken"));
            }
        }

        @Override // com.gigya.android.sdk.GigyaCallback
        public void onError(GigyaError gigyaError) {
            GigyaLogger.error(WebAuthnService.LOG_TAG, "verifyAssertion error:\n" + gigyaError.getData());
            WebAuthnService.this.notifyLoginError(gigyaError);
        }
    }

    @Override // com.gigya.android.sdk.auth.IWebAuthnService
    public void revoke(final GigyaCallback<GigyaApiResponse> gigyaCallback) {
        WebAuthnKeyModel passKey = getPassKey();
        if (passKey == null) {
            GigyaLogger.error(LOG_TAG, "PassKey not available");
            gigyaCallback.onError(new GigyaError(200001, "PassKey not available"));
        } else {
            byte[] bArrDecode = Base64.decode(passKey.key.getBytes(), 11);
            HashMap map = new HashMap();
            map.put("credentialId", Base64.encodeToString(bArrDecode, 2).trim());
            removeCredential(map, new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.auth.WebAuthnService.5
                @Override // com.gigya.android.sdk.GigyaCallback
                public void onSuccess(GigyaApiResponse gigyaApiResponse) {
                    WebAuthnService.this.clearPassKey();
                    gigyaCallback.onSuccess(gigyaApiResponse);
                }

                @Override // com.gigya.android.sdk.GigyaCallback
                public void onError(GigyaError gigyaError) {
                    gigyaCallback.onError(gigyaError);
                }
            });
        }
    }

    @Override // com.gigya.android.sdk.auth.IWebAuthnService
    public void handleFidoResult(ActivityResult activityResult) {
        int resultCode = activityResult.getResultCode();
        if (resultCode != -1) {
            if (resultCode != 0) {
                return;
            }
            GigyaLogger.error(LOG_TAG, "Fido result error: result canceled");
            notifyError(new GigyaError(200001, "Fido result error: result canceled"));
            return;
        }
        Intent data = activityResult.getData();
        if (data == null) {
            GigyaLogger.error(LOG_TAG, "Fido result error : null intent");
            notifyError(new GigyaError(200001, "Fido result error : null intent"));
            return;
        }
        if (data.hasExtra("FIDO2_ERROR_EXTRA")) {
            notifyError(this.fidoApiService.onFidoError(data.getByteArrayExtra("FIDO2_ERROR_EXTRA")));
            return;
        }
        if (data.hasExtra("FIDO2_RESPONSE_EXTRA")) {
            byte[] byteArrayExtra = data.getByteArrayExtra("FIDO2_RESPONSE_EXTRA");
            byte[] byteArrayExtra2 = data.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA");
            WebAuthnOptionsBinding webAuthnOptionsBinding = getWebAuthnOptionsBinding();
            if (webAuthnOptionsBinding == null) {
                GigyaLogger.error(LOG_TAG, "Failed to fetch options token from container");
                notifyError(new GigyaError(200001, "Failed to fetch options token from container"));
            } else if (webAuthnOptionsBinding.requestCode == FidoApiService.FidoApiServiceCodes.REQUEST_CODE_REGISTER.code()) {
                onRegistration(webAuthnOptionsBinding, byteArrayExtra, byteArrayExtra2);
            } else if (webAuthnOptionsBinding.requestCode == FidoApiService.FidoApiServiceCodes.REQUEST_CODE_SIGN.code()) {
                onLogin(webAuthnOptionsBinding, byteArrayExtra, byteArrayExtra2);
            }
        }
    }

    private void clearContainerCallbacks() {
        this.container.clear();
    }

    private WebAuthnOptionsBinding getWebAuthnOptionsBinding() {
        try {
            return (WebAuthnOptionsBinding) this.container.get(WebAuthnOptionsBinding.class);
        } catch (Exception e) {
            GigyaLogger.error(LOG_TAG, "currentToken: Unable to get options token from container");
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifySession(GigyaApiResponse gigyaApiResponse) {
        this.sessionService.setSession((SessionInfo) gigyaApiResponse.getField("sessionInfo", SessionInfo.class));
        try {
            this.businessApiService.getAccount((GigyaLoginCallback) this.container.get(GigyaLoginCallback.class));
        } catch (Exception e) {
            GigyaLogger.error(LOG_TAG, "notifySuccess: Unable to get login callback instance.");
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> void notifySuccess(T t) {
        try {
            ((GigyaCallback) this.container.get(GigyaCallback.class)).onSuccess(t);
        } catch (Exception e) {
            GigyaLogger.error(LOG_TAG, "notifySuccess: Unable to get login callback instance.");
            e.printStackTrace();
        }
        clearContainerCallbacks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyError(GigyaError gigyaError) {
        try {
            ((GigyaCallback) this.container.get(GigyaCallback.class)).onError(gigyaError);
        } catch (Exception e) {
            GigyaLogger.error(LOG_TAG, "notifyError: Unable to get login callback instance.");
            e.printStackTrace();
        }
        clearContainerCallbacks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyLoginError(GigyaError gigyaError) {
        try {
            ((GigyaLoginCallback) this.container.get(GigyaLoginCallback.class)).onError(gigyaError);
        } catch (Exception e) {
            GigyaLogger.error(LOG_TAG, "notifyError: Unable to get login callback instance.");
            e.printStackTrace();
        }
        clearContainerCallbacks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void storePassKey(WebAuthnKeyModel webAuthnKeyModel) {
        List<WebAuthnKeyModel> passKeys = getPassKeys();
        passKeys.clear();
        passKeys.add(webAuthnKeyModel);
        String jsonList = WebAuthnKeyModel.toJsonList(passKeys);
        this.persistenceService.savePassKeys(jsonList);
        GigyaLogger.debug(LOG_TAG, "storePassKey: " + jsonList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPassKey() {
        this.persistenceService.clearPassKeys();
    }

    public List<WebAuthnKeyModel> getPassKeys() {
        List<WebAuthnKeyModel> list = WebAuthnKeyModel.parseList(this.persistenceService.getPassKeys());
        GigyaLogger.debug(LOG_TAG, "getPassKeys: " + list.toString());
        return list;
    }

    public boolean passkeyForUser(String str) {
        if (str == null) {
            return false;
        }
        List<WebAuthnKeyModel> passKeys = getPassKeys();
        if (passKeys.size() > 0) {
            return passKeys.get(0).uid.equals(str);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebAuthnKeyModel getPassKey() {
        List<WebAuthnKeyModel> passKeys = getPassKeys();
        if (passKeys.isEmpty()) {
            return null;
        }
        return passKeys.get(0);
    }
}
