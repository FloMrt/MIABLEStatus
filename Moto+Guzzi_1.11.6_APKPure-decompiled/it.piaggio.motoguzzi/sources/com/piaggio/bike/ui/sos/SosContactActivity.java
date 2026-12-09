package com.piaggio.bike.ui.sos;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.databinding.ActivitySosBinding;
import com.piaggio.bike.ui.sos.main.SosFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SosContactActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0014¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/sos/SosContactActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivitySosBinding;", "<init>", "()V", "bindView", "", "onNewIntent", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SosContactActivity extends Hilt_SosContactActivity<ActivitySosBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXTRA_SOS_NOTIFICATION_TYPE = "EXTRA_SOS_NOTIFICATION_TYPE";

    @JvmStatic
    public static final Intent createSosContactIntent(Context context, String str) {
        return INSTANCE.createSosContactIntent(context, str);
    }

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.SosContactActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosContactActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivitySosBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivitySosBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivitySosBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivitySosBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivitySosBinding.inflate(p0);
        }
    }

    public SosContactActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: SosContactActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/sos/SosContactActivity$Companion;", "", "<init>", "()V", SosContactActivity.EXTRA_SOS_NOTIFICATION_TYPE, "", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "createSosContactIntent", "Landroid/content/Intent;", "sosNotificationType", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intent intent = new Intent(context, (Class<?>) SosContactActivity.class);
            if (context != null) {
                context.startActivity(intent);
            }
        }

        @JvmStatic
        public final Intent createSosContactIntent(Context context, String sosNotificationType) {
            Intent intent = new Intent(context, (Class<?>) SosContactActivity.class);
            intent.putExtra(SosContactActivity.EXTRA_SOS_NOTIFICATION_TYPE, sosNotificationType);
            return intent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        super.bindView();
        ViewCompat.setOnApplyWindowInsetsListener(((ActivitySosBinding) getViewBinding()).getRoot(), new OnApplyWindowInsetsListener() { // from class: com.piaggio.bike.ui.sos.SosContactActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return SosContactActivity.bindView$lambda$0(this.f$0, view, windowInsetsCompat);
            }
        });
        setSupportActionBar(((ActivitySosBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowTitleEnabled(false);
        }
        String stringExtra = getIntent().getStringExtra(EXTRA_SOS_NOTIFICATION_TYPE);
        if (stringExtra == null) {
            stringExtra = "";
        }
        ActivityExtensionKt.replaceFragment$default(this, R.id.sos_mainContainer, SosFragment.INSTANCE.newInstance(stringExtra), null, 0, 0, 0, 0, false, 252, null);
        PiaggioAnalyticsKt.setScreen(getFirebaseAnalytics(), this, "sos_contact");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat bindView$lambda$0(SosContactActivity sosContactActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        AppBarLayout root = ((ActivitySosBinding) sosContactActivity.getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        AppBarLayout appBarLayout = root;
        appBarLayout.setPadding(appBarLayout.getPaddingLeft(), insets2.top, appBarLayout.getPaddingRight(), appBarLayout.getPaddingBottom());
        Insets insets3 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        FrameLayout sosMainContainer = ((ActivitySosBinding) sosContactActivity.getViewBinding()).sosMainContainer;
        Intrinsics.checkNotNullExpressionValue(sosMainContainer, "sosMainContainer");
        FrameLayout frameLayout = sosMainContainer;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), insets3.bottom);
        return WindowInsetsCompat.CONSUMED;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra(EXTRA_SOS_NOTIFICATION_TYPE);
        if (stringExtra == null) {
            stringExtra = "";
        }
        ActivityExtensionKt.replaceFragment$default(this, R.id.sos_mainContainer, SosFragment.INSTANCE.newInstance(stringExtra), null, 0, 0, 0, 0, false, 252, null);
    }
}
