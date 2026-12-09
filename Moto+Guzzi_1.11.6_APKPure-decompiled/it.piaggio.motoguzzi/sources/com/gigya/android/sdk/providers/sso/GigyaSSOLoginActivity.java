package com.gigya.android.sdk.providers.sso;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabsIntent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.ui.Presenter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: GigyaSSOLoginActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0002 !B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0012\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0012\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0016H\u0014J\b\u0010\u001f\u001a\u00020\u0016H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/gigya/android/sdk/providers/sso/GigyaSSOLoginActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "_ssoLoginLifecycleCallbacks", "Lcom/gigya/android/sdk/providers/sso/GigyaSSOLoginActivity$SSOLoginActivityCallback;", "_ssoLoginLifecycleCallbacksId", "", "_uri", "", "builder", "Landroidx/browser/customtabs/CustomTabsIntent$Builder;", "getBuilder", "()Landroidx/browser/customtabs/CustomTabsIntent$Builder;", "setBuilder", "(Landroidx/browser/customtabs/CustomTabsIntent$Builder;)V", "pausedState", "", "getPausedState", "()Z", "setPausedState", "(Z)V", "finish", "", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "onPause", "onResume", "Companion", "SSOLoginActivityCallback", "gigya-android-sdk-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GigyaSSOLoginActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXTRA_LIFECYCLE_CALLBACK_ID = "sso_login_lifecycle_callback";
    private static final String EXTRA_URI = "sso_login_uri";
    private static final String LOG_TAG = "GigyaSSOLoginActivity";
    private SSOLoginActivityCallback _ssoLoginLifecycleCallbacks;
    private String _uri;
    private boolean pausedState;
    private CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
    private int _ssoLoginLifecycleCallbacksId = -1;

    /* JADX INFO: compiled from: GigyaSSOLoginActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/gigya/android/sdk/providers/sso/GigyaSSOLoginActivity$SSOLoginActivityCallback;", "", "onCancelled", "", "onResult", "activity", "Landroid/app/Activity;", "uri", "Landroid/net/Uri;", "gigya-android-sdk-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface SSOLoginActivityCallback {
        void onCancelled();

        void onResult(Activity activity, Uri uri);
    }

    /* JADX INFO: compiled from: GigyaSSOLoginActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/gigya/android/sdk/providers/sso/GigyaSSOLoginActivity$Companion;", "", "()V", "EXTRA_LIFECYCLE_CALLBACK_ID", "", "EXTRA_URI", "LOG_TAG", "present", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "uri", "lifecycleCallback", "Lcom/gigya/android/sdk/providers/sso/GigyaSSOLoginActivity$SSOLoginActivityCallback;", "gigya-android-sdk-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void present(Context context, String uri, SSOLoginActivityCallback lifecycleCallback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(lifecycleCallback, "lifecycleCallback");
            Intent intent = new Intent(context, (Class<?>) GigyaSSOLoginActivity.class);
            intent.putExtra(GigyaSSOLoginActivity.EXTRA_LIFECYCLE_CALLBACK_ID, Presenter.addSSOLoginLifecycleCallback(lifecycleCallback));
            intent.putExtra(GigyaSSOLoginActivity.EXTRA_URI, uri);
            intent.setFlags(268500992);
            context.startActivity(intent);
        }
    }

    public final boolean getPausedState() {
        return this.pausedState;
    }

    public final void setPausedState(boolean z) {
        this.pausedState = z;
    }

    public final CustomTabsIntent.Builder getBuilder() {
        return this.builder;
    }

    public final void setBuilder(CustomTabsIntent.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<set-?>");
        this.builder = builder;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getIntent() == null) {
            GigyaLogger.debug(LOG_TAG, "Intent null");
            finish();
            return;
        }
        if (getIntent().getExtras() == null) {
            GigyaLogger.debug(LOG_TAG, "Intent extras null");
            finish();
            return;
        }
        int intExtra = getIntent().getIntExtra(EXTRA_LIFECYCLE_CALLBACK_ID, -1);
        this._ssoLoginLifecycleCallbacksId = intExtra;
        if (intExtra == -1) {
            GigyaLogger.debug(LOG_TAG, "web_login_lifecycle_callback null");
            finish();
            return;
        }
        String stringExtra = getIntent().getStringExtra(EXTRA_URI);
        this._uri = stringExtra;
        if (stringExtra == null) {
            GigyaLogger.debug(LOG_TAG, "web_login_uri null");
            finish();
        } else {
            this._ssoLoginLifecycleCallbacks = Presenter.getSSOLoginCallback(this._ssoLoginLifecycleCallbacksId);
            CustomTabsIntent customTabsIntentBuild = this.builder.build();
            Intrinsics.checkNotNullExpressionValue(customTabsIntentBuild, "builder.build()");
            customTabsIntentBuild.launchUrl(this, Uri.parse(this._uri));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.pausedState) {
            SSOLoginActivityCallback sSOLoginActivityCallback = this._ssoLoginLifecycleCallbacks;
            if (sSOLoginActivityCallback != null) {
                sSOLoginActivityCallback.onCancelled();
            }
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        this.pausedState = true;
        super.onPause();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.pausedState = false;
        Uri data = intent != null ? intent.getData() : null;
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type android.net.Uri");
        SSOLoginActivityCallback sSOLoginActivityCallback = this._ssoLoginLifecycleCallbacks;
        if (sSOLoginActivityCallback != null) {
            sSOLoginActivityCallback.onResult(this, data);
        }
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SSOLoginActivityCallback sSOLoginActivityCallback;
        if (!isFinishing() && (sSOLoginActivityCallback = this._ssoLoginLifecycleCallbacks) != null) {
            sSOLoginActivityCallback.onCancelled();
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public void finish() {
        Presenter.flushSSOLoginLifecycleCallback(this._ssoLoginLifecycleCallbacksId);
        super.finish();
        overridePendingTransition(0, 0);
    }
}
