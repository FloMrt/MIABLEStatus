package com.piaggio.bike.ui.navigator.detail;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.databinding.ActivityNavigatorLicenseDetailBinding;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: NavigatorLicenseDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/detail/NavigatorLicenseDetailActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityNavigatorLicenseDetailBinding;", "<init>", "()V", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorLicenseDetailActivity extends Hilt_NavigatorLicenseDetailActivity<ActivityNavigatorLicenseDetailBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.detail.NavigatorLicenseDetailActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLicenseDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityNavigatorLicenseDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityNavigatorLicenseDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityNavigatorLicenseDetailBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityNavigatorLicenseDetailBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityNavigatorLicenseDetailBinding.inflate(p0);
        }
    }

    public NavigatorLicenseDetailActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: NavigatorLicenseDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/detail/NavigatorLicenseDetailActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intent intent = new Intent(context, (Class<?>) NavigatorLicenseDetailActivity.class);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (savedInstanceState == null) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.container, NavigatorLicenseDetailFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        NavigatorLicenseDetailActivity navigatorLicenseDetailActivity = this;
        AppBarLayout root = ((ActivityNavigatorLicenseDetailBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(navigatorLicenseDetailActivity, root, false, 2, null);
        FrameLayout container = ((ActivityNavigatorLicenseDetailBinding) getViewBinding()).container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        BaseActivity.spacingWithNavigationBar$default(navigatorLicenseDetailActivity, container, false, 2, null);
        setSupportActionBar(((ActivityNavigatorLicenseDetailBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
    }
}
