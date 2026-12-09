package com.gigya.android.sdk.ui.plugin.webbridgetmanager;

import com.gigya.android.sdk.GigyaCallback;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.account.models.GigyaAccount;
import com.gigya.android.sdk.api.IBusinessApiService;
import com.gigya.android.sdk.network.GigyaError;
import com.gigya.android.sdk.ui.plugin.GigyaPluginFragment;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class WebBridgeForceLoginResolver<A extends GigyaAccount> implements IWebBridgeInterruptionResolver<A> {
    private static final String FINALIZE_API = "accounts.finalizeRegistration";
    private static final String LOGIN_MODE_CONNECT = "connect";
    private static final String LOGIN_MODE_KEY = "loginMode";
    private static final String LOG_TAG = "WebBridgeForceLoginResolver";
    private boolean active = true;
    private final IBusinessApiService<A> businessApiService;
    private final IWebBridgeInterruptionResolverDispose dispose;

    public WebBridgeForceLoginResolver(IBusinessApiService<A> iBusinessApiService, IWebBridgeInterruptionResolverDispose iWebBridgeInterruptionResolverDispose) {
        this.businessApiService = iBusinessApiService;
        this.dispose = iWebBridgeInterruptionResolverDispose;
    }

    @Override // com.gigya.android.sdk.ui.plugin.webbridgetmanager.IWebBridgeInterruptionResolver
    public void resolve(String str, Map<String, Object> map, A a, GigyaPluginFragment.IBridgeCallbacks<A> iBridgeCallbacks) {
        if (str == null) {
            return;
        }
        GigyaLogger.debug(LOG_TAG, "api = " + str);
        if (str.equals("accounts.finalizeRegistration")) {
            getAccountAndNotify(iBridgeCallbacks);
            return;
        }
        if (map.containsKey(LOGIN_MODE_KEY)) {
            String str2 = (String) map.get(LOGIN_MODE_KEY);
            StringBuilder sb = new StringBuilder("resolve with loginMode = ");
            sb.append(str2 != null ? str2 : "null");
            GigyaLogger.debug(LOG_TAG, sb.toString());
            if (str2 == null || !str2.equals(LOGIN_MODE_CONNECT)) {
                return;
            }
            getAccountAndNotify(iBridgeCallbacks);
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
    private void getAccountAndNotify(final GigyaPluginFragment.IBridgeCallbacks<A> iBridgeCallbacks) {
        this.businessApiService.getAccount(true, (GigyaCallback) new GigyaCallback<A>() { // from class: com.gigya.android.sdk.ui.plugin.webbridgetmanager.WebBridgeForceLoginResolver.1
            @Override // com.gigya.android.sdk.GigyaCallback
            public void onSuccess(A a) {
                GigyaLogger.debug(WebBridgeForceLoginResolver.LOG_TAG, "resolve: end flow. notify dispose");
                iBridgeCallbacks.onPluginAuthEvent("login", a);
                WebBridgeForceLoginResolver.this.active = false;
                WebBridgeForceLoginResolver.this.dispose.dispose(iBridgeCallbacks, true);
            }

            @Override // com.gigya.android.sdk.GigyaCallback
            public void onError(GigyaError gigyaError) {
                GigyaLogger.debug(WebBridgeForceLoginResolver.LOG_TAG, "error:\n" + gigyaError.toString());
                WebBridgeForceLoginResolver.this.active = false;
                WebBridgeForceLoginResolver.this.dispose.dispose(iBridgeCallbacks, true);
            }
        });
    }

    @Override // com.gigya.android.sdk.ui.plugin.webbridgetmanager.IWebBridgeInterruptionResolver
    public boolean isActive() {
        return this.active;
    }
}
