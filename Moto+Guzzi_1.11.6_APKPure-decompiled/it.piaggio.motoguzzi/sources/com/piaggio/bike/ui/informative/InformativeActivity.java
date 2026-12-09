package com.piaggio.bike.ui.informative;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.preference.Preference;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.databinding.ActivitySettingsBinding;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: InformativeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/informative/InformativeActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivitySettingsBinding;", "Lcom/piaggio/bike/ui/informative/InformativeFragment$ActionListener;", "<init>", "()V", "mCountry", "Lcom/piaggio/bike/data/entities/Country;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPreferenceClicked", "", "preference", "Landroidx/preference/Preference;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InformativeActivity extends BaseViewBindingActivity<ActivitySettingsBinding> implements InformativeFragment.ActionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Country mCountry;

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.informative.InformativeActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: InformativeActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivitySettingsBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivitySettingsBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivitySettingsBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivitySettingsBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivitySettingsBinding.inflate(p0);
        }
    }

    public InformativeActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: InformativeActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/informative/InformativeActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) InformativeActivity.class));
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InformativeActivity informativeActivity = this;
        AppBarLayout root = getViewBinding().toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(informativeActivity, root, false, 2, null);
        FrameLayout container = getViewBinding().container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        BaseActivity.spacingWithNavigationBar$default(informativeActivity, container, false, 2, null);
        setSupportActionBar(getViewBinding().toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        ActivityExtensionKt.replaceFragment$default(this, R.id.container, new InformativeFragment(), null, 0, 0, 0, 0, false, 252, null);
        this.mCountry = DataManager.INSTANCE.getCountry();
    }

    @Override // com.piaggio.bike.ui.informative.InformativeFragment.ActionListener
    public boolean onPreferenceClicked(Preference preference) {
        String privacyUrl;
        String legalUrl;
        Intrinsics.checkNotNullParameter(preference, "preference");
        String key = preference.getKey();
        if (Intrinsics.areEqual(key, getString(R.string.KEY_PREF_INFORMATIVE_TERMS_CONDITIONS))) {
            Country country = this.mCountry;
            if (country != null && (legalUrl = country.getLegalUrl()) != null) {
                WebViewActivity.INSTANCE.start(this, legalUrl);
            }
            return true;
        }
        if (Intrinsics.areEqual(key, getString(R.string.KEY_PREF_INFORMATIVE_PRIVACY))) {
            Country country2 = this.mCountry;
            if (country2 != null && (privacyUrl = country2.getPrivacyUrl()) != null) {
                WebViewActivity.INSTANCE.start(this, privacyUrl);
            }
            return true;
        }
        if (!Intrinsics.areEqual(key, getString(R.string.KEY_PREF_INFORMATIVE_NAVIGATOR))) {
            return false;
        }
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        InformativeActivity informativeActivity = this;
        String string = getString(R.string.url_navigator_terms);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        companion.start(informativeActivity, string);
        return true;
    }
}
