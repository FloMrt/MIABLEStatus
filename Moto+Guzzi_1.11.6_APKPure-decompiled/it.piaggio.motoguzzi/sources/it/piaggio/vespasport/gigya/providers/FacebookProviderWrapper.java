package it.piaggio.vespasport.gigya.providers;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.facebook.AccessToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.login.LoginBehavior;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.gigya.android.sdk.providers.external.IProviderWrapper;
import com.gigya.android.sdk.providers.external.IProviderWrapperCallback;
import com.gigya.android.sdk.providers.external.ProviderWrapper;
import com.gigya.android.sdk.ui.HostActivity;
import com.piaggio.bike.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class FacebookProviderWrapper extends ProviderWrapper implements IProviderWrapper {
    private static final String[] DEFAULT_READ_PERMISSIONS = {"email"};
    private final CallbackManager callbackManager;

    public FacebookProviderWrapper(Context context) {
        super(context, R.string.facebook_app_id);
        this.callbackManager = CallbackManager.Factory.create();
    }

    @Override // com.gigya.android.sdk.providers.external.IProviderWrapper
    public void login(Context context, final Map<String, Object> params, final IProviderWrapperCallback wrapperCallback) {
        final List<String> listAsList = Arrays.asList(DEFAULT_READ_PERMISSIONS);
        AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
        if (currentAccessToken != null && !currentAccessToken.isExpired() && permissionsGranted(listAsList)) {
            HashMap map = new HashMap();
            map.put("token", currentAccessToken.getToken());
            map.put("expiration", Long.valueOf(currentAccessToken.getExpires().getTime() / 1000));
            wrapperCallback.onLogin(map);
            return;
        }
        HostActivity.present(context, new HostActivity.HostActivityLifecycleCallbacks() { // from class: it.piaggio.vespasport.gigya.providers.FacebookProviderWrapper.1
            @Override // com.gigya.android.sdk.ui.HostActivity.HostActivityLifecycleCallbacks
            public void onCreate(final AppCompatActivity activity, Bundle savedInstanceState) {
                final LoginManager loginManager = LoginManager.getInstance();
                LoginBehavior loginBehavior = LoginBehavior.NATIVE_WITH_FALLBACK;
                Map map2 = params;
                if (map2 != null && map2.containsKey("facebookLoginBehavior")) {
                    Object obj = params.get("facebookLoginBehavior");
                    if (obj instanceof LoginBehavior) {
                        loginBehavior = (LoginBehavior) obj;
                    }
                }
                loginManager.setLoginBehavior(loginBehavior);
                loginManager.registerCallback(FacebookProviderWrapper.this.callbackManager, new FacebookCallback<LoginResult>() { // from class: it.piaggio.vespasport.gigya.providers.FacebookProviderWrapper.1.1
                    @Override // com.facebook.FacebookCallback
                    public void onSuccess(LoginResult loginResult) {
                        loginManager.unregisterCallback(FacebookProviderWrapper.this.callbackManager);
                        AccessToken currentAccessToken2 = AccessToken.getCurrentAccessToken();
                        HashMap map3 = new HashMap();
                        map3.put("token", currentAccessToken2.getToken());
                        map3.put("expiration", Long.valueOf(currentAccessToken2.getExpires().getTime() / 1000));
                        wrapperCallback.onLogin(map3);
                        activity.finish();
                    }

                    @Override // com.facebook.FacebookCallback
                    public void onCancel() {
                        loginManager.unregisterCallback(FacebookProviderWrapper.this.callbackManager);
                        wrapperCallback.onCanceled();
                        activity.finish();
                    }

                    @Override // com.facebook.FacebookCallback
                    public void onError(FacebookException error) {
                        loginManager.unregisterCallback(FacebookProviderWrapper.this.callbackManager);
                        wrapperCallback.onFailed(error.getLocalizedMessage());
                        activity.finish();
                    }
                });
                loginManager.logInWithReadPermissions(activity, listAsList);
            }

            @Override // com.gigya.android.sdk.ui.HostActivity.HostActivityLifecycleCallbacks
            public void onActivityResult(AppCompatActivity activity, int requestCode, int resultCode, Intent data) {
                FacebookProviderWrapper.this.callbackManager.onActivityResult(requestCode, resultCode, data);
            }
        });
    }

    @Override // com.gigya.android.sdk.providers.external.IProviderWrapper
    public void logout() {
        if (AccessToken.getCurrentAccessToken() != null) {
            LoginManager.getInstance().logOut();
        }
    }

    private boolean permissionsGranted(List<String> permissions) {
        Set<String> permissions2 = AccessToken.getCurrentAccessToken().getPermissions();
        Iterator<String> it2 = permissions.iterator();
        while (it2.hasNext()) {
            if (!permissions2.contains(it2.next())) {
                return false;
            }
        }
        return true;
    }
}
