package com.gigya.android.sdk.ui.plugin;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.gigya.android.sdk.Config;
import com.gigya.android.sdk.GigyaCallback;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.GigyaLoginCallback;
import com.gigya.android.sdk.GigyaPluginCallback;
import com.gigya.android.sdk.account.IAccountService;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.api.GigyaApiResponse;
import com.gigya.android.sdk.api.IBusinessApiService;
import com.gigya.android.sdk.network.GigyaError;
import com.gigya.android.sdk.network.adapter.RestAdapter;
import com.gigya.android.sdk.providers.IProviderFactory;
import com.gigya.android.sdk.session.ISessionService;
import com.gigya.android.sdk.session.ISessionVerificationService;
import com.gigya.android.sdk.session.SessionInfo;
import com.gigya.android.sdk.ui.plugin.webbridgetmanager.IWebBridgeInterruptionManager;
import com.gigya.android.sdk.utils.ObjectUtils;
import com.gigya.android.sdk.utils.UrlUtils;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaWebBridge<A extends GigyaAccount> implements IGigyaWebBridge<A> {
    private static final String EVALUATE_JS_PATH = "gigya._.apiAdapters.mobile.mobileCallbacks";
    private static final String LOG_TAG = "GigyaWebBridge";
    private final IAccountService<A> _accountService;
    private final IBusinessApiService<A> _businessApiService;
    private final Config _config;
    private final Context _context;
    private GigyaPluginFragment.IBridgeCallbacks<A> _invocationCallback;
    private boolean _obfuscation = false;
    private final IProviderFactory _providerFactory;
    private final ISessionService _sessionService;
    private final ISessionVerificationService _sessionVerificationService;
    private final IWebBridgeInterruptionManager<A> _webBridgeInterruptionManager;

    public enum Feature {
        IS_SESSION_VALID("IS_SESSION_VALID"),
        SEND_REQUEST("SEND_REQUEST"),
        SEND_OAUTH_REQUEST("SEND_OAUTH_REQUEST"),
        GET_IDS("GET_IDS"),
        ON_PLUGIN_EVENT("ON_PLUGIN_EVENT"),
        ON_CUSTOM_EVENT("ON_CUSTOM_EVENT"),
        REGISTER_FOR_NAMESPACE_EVENTS("REGISTER_FOR_NAMESPACE_EVENTS"),
        ON_JS_EXCEPTION("ON_JS_EXCEPTION");

        private String value;

        Feature(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return getValue();
        }
    }

    public GigyaWebBridge(Context context, Config config, ISessionService iSessionService, IBusinessApiService<A> iBusinessApiService, IAccountService<A> iAccountService, ISessionVerificationService iSessionVerificationService, IProviderFactory iProviderFactory, IWebBridgeInterruptionManager iWebBridgeInterruptionManager) {
        this._context = context;
        this._config = config;
        this._sessionService = iSessionService;
        this._businessApiService = iBusinessApiService;
        this._accountService = iAccountService;
        this._sessionVerificationService = iSessionVerificationService;
        this._providerFactory = iProviderFactory;
        this._webBridgeInterruptionManager = iWebBridgeInterruptionManager;
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public IGigyaWebBridge<A> withObfuscation(boolean z) {
        this._obfuscation = z;
        return this;
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public void setInvocationCallback(GigyaPluginFragment.IBridgeCallbacks<A> iBridgeCallbacks) {
        this._invocationCallback = iBridgeCallbacks;
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public boolean invoke(String str, String str2, String str3) {
        if (str == null) {
            return false;
        }
        HashMap map = new HashMap();
        UrlUtils.parseUrlParameters(map, str3);
        HashMap map2 = new HashMap();
        UrlUtils.parseUrlParameters(map2, deobfuscate((String) map.get("params")));
        UrlUtils.parseUrlParameters(new HashMap(), (String) map.get("settings"));
        Feature featureValueOf = Feature.valueOf(str.toUpperCase(Locale.ENGLISH));
        String str4 = (String) map.get("callbackID");
        int i = AnonymousClass9.$SwitchMap$com$gigya$android$sdk$ui$plugin$GigyaWebBridge$Feature[featureValueOf.ordinal()];
        if (i == 1) {
            getIds(str4);
        } else if (i == 2) {
            isSessionValid(str4);
        } else if (i == 3 || i == 4) {
            mapApisToRequests(featureValueOf, str4, str2, map2);
        } else if (i == 5) {
            onPluginEvent(map2);
        }
        return true;
    }

    /* JADX INFO: renamed from: com.gigya.android.sdk.ui.plugin.GigyaWebBridge$9, reason: invalid class name */
    static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] $SwitchMap$com$gigya$android$sdk$ui$plugin$GigyaWebBridge$Feature;

        static {
            int[] iArr = new int[Feature.values().length];
            $SwitchMap$com$gigya$android$sdk$ui$plugin$GigyaWebBridge$Feature = iArr;
            try {
                iArr[Feature.GET_IDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$gigya$android$sdk$ui$plugin$GigyaWebBridge$Feature[Feature.IS_SESSION_VALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$gigya$android$sdk$ui$plugin$GigyaWebBridge$Feature[Feature.SEND_REQUEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$gigya$android$sdk$ui$plugin$GigyaWebBridge$Feature[Feature.SEND_OAUTH_REQUEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$gigya$android$sdk$ui$plugin$GigyaWebBridge$Feature[Feature.ON_PLUGIN_EVENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public boolean invoke(String str) {
        Uri uri = Uri.parse(str);
        if (uri == null || !UrlUtils.isGigyaScheme(uri.getScheme()) || uri.getPath() == null) {
            return false;
        }
        return invoke(uri.getHost(), uri.getPath().replace("/", ""), uri.getEncodedQuery());
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public void invokeWebViewCallback(String str, String str2) {
        GigyaLogger.debug(LOG_TAG, "evaluateJS: " + str2);
        String str3 = String.format("javascript:%s['%s'](%s);", EVALUATE_JS_PATH, str, obfuscate(str2, true));
        GigyaPluginFragment.IBridgeCallbacks<A> iBridgeCallbacks = this._invocationCallback;
        if (iBridgeCallbacks != null) {
            iBridgeCallbacks.invokeCallback(str3);
        }
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public void getIds(String str) {
        String str2 = "{\"ucid\":\"" + this._config.getUcid() + "\", \"gmid\":\"" + this._config.getGmid() + "\"}";
        GigyaLogger.debug(LOG_TAG, "getIds: " + str2);
        invokeWebViewCallback(str, str2);
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public void isSessionValid(String str) {
        boolean zIsValid = this._sessionService.isValid();
        GigyaLogger.debug(LOG_TAG, "isSessionValid: " + zIsValid);
        invokeWebViewCallback(str, String.valueOf(zIsValid));
    }

    private void mapApisToRequests(Feature feature, String str, String str2, Map<String, Object> map) {
        GigyaLogger.debug(LOG_TAG, "mapApisToRequests with api: " + str2 + " and params:\n<<<<" + map.toString() + "\n>>>>");
        str2.hashCode();
        switch (str2) {
            case "socialize.addConnection":
            case "accounts.addConnection":
                addConnection(str, (String) map.get("provider"));
                break;
            case "accounts.logout":
            case "socialize.logout":
                logout(str);
                break;
            case "socialize.removeConnection":
                removeConnection(str, map);
                break;
            default:
                if (feature.equals(Feature.SEND_REQUEST)) {
                    sendRequest(str, str2, map);
                    break;
                } else {
                    if (feature.equals(Feature.SEND_OAUTH_REQUEST)) {
                        sendOAuthRequest(str, str2, map);
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public void sendOAuthRequest(final String str, final String str2, final Map<String, Object> map) {
        GigyaLogger.debug(LOG_TAG, "sendOAuthRequest with api: " + str2 + " and params:\n<<<<" + map.toString() + "\n>>>>");
        String str3 = (String) ObjectUtils.firstNonNull((String) map.get("provider"), "");
        if (str3.isEmpty()) {
            return;
        }
        GigyaPluginFragment.IBridgeCallbacks<A> iBridgeCallbacks = this._invocationCallback;
        if (iBridgeCallbacks != null) {
            iBridgeCallbacks.onPluginAuthEvent(PluginAuthEventDef.LOGIN_STARTED, null);
        }
        this._businessApiService.login(str3, map, new GigyaLoginCallback<A>() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(A a) {
                GigyaLogger.debug(GigyaWebBridge.LOG_TAG, "sendOAuthRequest: onSuccess with:\n" + a.toString());
                GigyaWebBridge.this.invokeWebViewCallback(str, "{\"errorCode\":" + a.getErrorCode() + ",\"userInfo\":" + new Gson().toJson(a) + "}");
                if (GigyaWebBridge.this._invocationCallback != null) {
                    GigyaWebBridge.this._webBridgeInterruptionManager.responseManager(str2, map, a, GigyaWebBridge.this._invocationCallback);
                }
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError gigyaError) {
                GigyaWebBridge.this._webBridgeInterruptionManager.interruptionHandler(gigyaError);
                GigyaWebBridge.this.invokeWebViewCallback(str, gigyaError.getData());
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onOperationCanceled() {
                GigyaWebBridge.this.invokeWebViewCallback(str, GigyaError.cancelledOperation().getData());
                if (GigyaWebBridge.this._invocationCallback != null) {
                    GigyaWebBridge.this._invocationCallback.onPluginAuthEvent("canceled", null);
                }
            }
        });
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public void onPluginEvent(Map<String, Object> map) {
        GigyaPluginFragment.IBridgeCallbacks<A> iBridgeCallbacks;
        String str = (String) map.get("sourceContainerID");
        if (str == null || (iBridgeCallbacks = this._invocationCallback) == null) {
            return;
        }
        iBridgeCallbacks.onPluginEvent(new GigyaPluginEvent(map), str);
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public void sendRequest(final String str, final String str2, final Map<String, Object> map) {
        this._businessApiService.send(str2, map, RestAdapter.POST, GigyaApiResponse.class, new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    if (gigyaApiResponse.containsNested("sessionInfo.sessionSecret")) {
                        GigyaAccount gigyaAccount = (GigyaAccount) gigyaApiResponse.parseAccountTo(GigyaWebBridge.this._accountService.getAccountSchema());
                        GigyaWebBridge.this._sessionService.setSession((SessionInfo) gigyaApiResponse.getField("sessionInfo", SessionInfo.class));
                        GigyaWebBridge.this._accountService.setAccount(gigyaApiResponse.asJson());
                        if (GigyaWebBridge.this._invocationCallback != null) {
                            GigyaWebBridge.this._webBridgeInterruptionManager.responseManager(str2, map, gigyaAccount, GigyaWebBridge.this._invocationCallback);
                        }
                    }
                    GigyaWebBridge.this.invokeWebViewCallback(str, gigyaApiResponse.asJson());
                    return;
                }
                onError(GigyaError.fromResponse(gigyaApiResponse));
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError gigyaError) {
                GigyaWebBridge.this._webBridgeInterruptionManager.interruptionHandler(gigyaError);
                GigyaWebBridge.this.invokeWebViewCallback(str, gigyaError.getData());
            }
        });
    }

    private void logout(final String str) {
        GigyaLogger.debug(LOG_TAG, "Sending logout request");
        this._businessApiService.logout(new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.3
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    GigyaWebBridge.this.invokeWebViewCallback(str, gigyaApiResponse.asJson());
                    if (GigyaWebBridge.this._invocationCallback != null) {
                        GigyaWebBridge.this._invocationCallback.onPluginAuthEvent(PluginAuthEventDef.LOGOUT, null);
                    }
                    GigyaWebBridge.this._sessionService.cancelSessionCountdownTimer();
                    GigyaWebBridge.this._sessionService.clear(true);
                    GigyaWebBridge.this._sessionService.clearCookiesOnLogout();
                    GigyaWebBridge.this._providerFactory.logoutFromUsedSocialProviders();
                    GigyaWebBridge.this._sessionVerificationService.stop();
                    return;
                }
                onError(GigyaError.fromResponse(gigyaApiResponse));
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError gigyaError) {
                GigyaWebBridge.this.invokeWebViewCallback(str, gigyaError.getData());
            }
        });
    }

    private void removeConnection(final String str, Map<String, Object> map) {
        GigyaLogger.debug(LOG_TAG, "Sending removeConnection api request with provider: " + map.get("provider"));
        this._businessApiService.removeConnection(map, new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.4
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(GigyaApiResponse gigyaApiResponse) {
                if (gigyaApiResponse.getErrorCode() == 0) {
                    GigyaWebBridge.this.invokeWebViewCallback(str, gigyaApiResponse.asJson());
                    if (GigyaWebBridge.this._invocationCallback != null) {
                        GigyaWebBridge.this._invocationCallback.onPluginAuthEvent(PluginAuthEventDef.REMOVE_CONNECTION, null);
                        return;
                    }
                    return;
                }
                onError(GigyaError.fromResponse(gigyaApiResponse));
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError gigyaError) {
                GigyaWebBridge.this.invokeWebViewCallback(str, gigyaError.getData());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void addConnection(final String str, String str2) {
        GigyaLogger.debug(LOG_TAG, "Sending addConnection api request with provider: " + str2);
        this._businessApiService.addConnection(str2, new GigyaLoginCallback<A>() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.5
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(A a) {
                GigyaWebBridge.this.getUserInfoAndInvoke(str);
                if (GigyaWebBridge.this._invocationCallback != null) {
                    GigyaWebBridge.this._invocationCallback.onPluginAuthEvent(PluginAuthEventDef.ADD_CONNECTION, a);
                }
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError gigyaError) {
                GigyaWebBridge.this.invokeWebViewCallback(str, gigyaError.getData());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserInfoAndInvoke(final String str) {
        this._businessApiService.send("socialize.getUserInfo", (Map<String, Object>) null, RestAdapter.POST, GigyaApiResponse.class, new GigyaCallback<GigyaApiResponse>() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.6
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(GigyaApiResponse gigyaApiResponse) {
                GigyaWebBridge.this.invokeWebViewCallback(str, gigyaApiResponse.asJson());
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError gigyaError) {
                GigyaWebBridge.this.invokeWebViewCallback(str, gigyaError.getData());
            }
        });
    }

    private String obfuscate(String str, boolean z) {
        if (this._obfuscation && str != null) {
            try {
                String strEncodeToString = Base64.encodeToString(str.getBytes("UTF-8"), 2);
                if (!z) {
                    return strEncodeToString;
                }
                return "\"" + strEncodeToString + "\"";
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return str;
    }

    private String deobfuscate(String str) {
        if (this._obfuscation && str != null) {
            try {
                return new String(Base64.decode(str, 2), "UTF-8");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return str;
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public void attachTo(final WebView webView, final GigyaPluginCallback<A> gigyaPluginCallback, final View view) {
        webView.addJavascriptInterface(new Object() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.7
            private static final String ADAPTER_NAME = "mobile";

            @JavascriptInterface
            public String getAPIKey() {
                return GigyaWebBridge.this._config.getApiKey();
            }

            @JavascriptInterface
            public String getAdapterName() {
                return ADAPTER_NAME;
            }

            @JavascriptInterface
            public String getObfuscationStrategy() {
                return GigyaWebBridge.this._obfuscation ? "base64" : "";
            }

            @JavascriptInterface
            public String getFeatures() {
                JSONArray jSONArray = new JSONArray();
                for (Feature feature : Feature.values()) {
                    jSONArray.put(feature.toString().toLowerCase(Locale.ENGLISH));
                }
                return jSONArray.toString();
            }

            @JavascriptInterface
            public boolean sendToMobile(String str, String str2, String str3) {
                return GigyaWebBridge.this.invoke(str, str2, str3);
            }
        }, "__gigAPIAdapterSettings");
        this._invocationCallback = (GigyaPluginFragment.IBridgeCallbacks<A>) new GigyaPluginFragment.IBridgeCallbacks<A>() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.8
            @Override // com.gigya.android.sdk.ui.plugin.GigyaPluginFragment.IBridgeCallbacks
            public void invokeCallback(final String str) {
                webView.post(new Runnable() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        webView.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.8.1.1
                            @Override // android.webkit.ValueCallback
                            public void onReceiveValue(String str2) {
                                GigyaLogger.debug("evaluateJavascript Callback", str2);
                            }
                        });
                    }
                });
            }

            @Override // com.gigya.android.sdk.ui.plugin.GigyaPluginFragment.IBridgeCallbacks
            public void onPluginEvent(final GigyaPluginEvent gigyaPluginEvent, String str) {
                final String event = gigyaPluginEvent.getEvent();
                if (event == null) {
                    return;
                }
                webView.post(new Runnable() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.8.2
                    @Override // java.lang.Runnable
                    public void run() {
                        String str2 = event;
                        str2.hashCode();
                        switch (str2) {
                            case "beforeScreenLoad":
                                if (view != null) {
                                    view.setVisibility(0);
                                }
                                gigyaPluginCallback.onBeforeScreenLoad(gigyaPluginEvent);
                                break;
                            case "submit":
                                gigyaPluginCallback.onSubmit(gigyaPluginEvent);
                                break;
                            case "afterScreenLoad":
                                if (view != null) {
                                    view.setVisibility(4);
                                }
                                gigyaPluginCallback.onAfterScreenLoad(gigyaPluginEvent);
                                break;
                            case "beforeValidation":
                                gigyaPluginCallback.onBeforeValidation(gigyaPluginEvent);
                                break;
                            case "afterValidation":
                                gigyaPluginCallback.onAfterValidation(gigyaPluginEvent);
                                break;
                            case "hide":
                                if (!GigyaWebBridge.this._webBridgeInterruptionManager.overrideEvent(PluginEventDef.HIDE)) {
                                    gigyaPluginCallback.onHide(gigyaPluginEvent, (String) gigyaPluginEvent.getEventMap().get("reason"));
                                    break;
                                }
                                break;
                            case "load":
                                if (view != null) {
                                    view.setVisibility(4);
                                    break;
                                }
                                break;
                            case "beforeSubmit":
                                gigyaPluginCallback.onBeforeSubmit(gigyaPluginEvent);
                                break;
                            case "error":
                                gigyaPluginCallback.onError(gigyaPluginEvent);
                                break;
                            case "afterSubmit":
                                gigyaPluginCallback.onAfterSubmit(gigyaPluginEvent);
                                break;
                            case "fieldChanged":
                                gigyaPluginCallback.onFieldChanged(gigyaPluginEvent);
                                break;
                        }
                    }
                });
            }

            @Override // com.gigya.android.sdk.ui.plugin.GigyaPluginFragment.IBridgeCallbacks
            public void onPluginAuthEvent(final String str, final A a) {
                webView.post(new Runnable() { // from class: com.gigya.android.sdk.ui.plugin.GigyaWebBridge.8.3
                    @Override // java.lang.Runnable
                    public void run() {
                        String str2 = str;
                        str2.hashCode();
                        switch (str2) {
                            case "logout":
                                gigyaPluginCallback.onLogout();
                                break;
                            case "addConnection":
                                gigyaPluginCallback.onConnectionAdded();
                                break;
                            case "login_started":
                                if (view != null) {
                                    view.setVisibility(0);
                                    break;
                                }
                                break;
                            case "canceled":
                                if (view != null) {
                                    view.setVisibility(4);
                                }
                                gigyaPluginCallback.onCanceled();
                                break;
                            case "login":
                                if (view != null) {
                                    view.setVisibility(4);
                                }
                                if (a != null) {
                                    gigyaPluginCallback.onLogin(a);
                                    break;
                                }
                                break;
                            case "removeConnection":
                                gigyaPluginCallback.onConnectionRemoved();
                                break;
                        }
                    }
                });
            }
        };
    }

    @Override // com.gigya.android.sdk.ui.plugin.IGigyaWebBridge
    public void detachFrom(WebView webView) {
        webView.loadUrl("about:blank");
        webView.setWebViewClient(null);
        webView.setWebChromeClient(null);
        if (this._invocationCallback != null) {
            this._invocationCallback = null;
        }
    }
}
