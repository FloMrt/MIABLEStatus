package com.piaggio.bike.ui.navigator.gpx;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.databinding.ActivityGpxBinding;
import com.piaggio.bike.ui.navigator.gpx.routes.GpxRoutesFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: GpxActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\"\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bJ\u0006\u0010\f\u001a\u00020\u0006¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/GpxActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityGpxBinding;", "<init>", "()V", "bindView", "", "setupRightToolbarButton", "text", "", "onClickListener", "Lkotlin/Function0;", "hideRightToolbarButton", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class GpxActivity extends Hilt_GpxActivity<ActivityGpxBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final Intent newIntent(Context context) {
        return INSTANCE.newIntent(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.gpx.GpxActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: GpxActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityGpxBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityGpxBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityGpxBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityGpxBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityGpxBinding.inflate(p0);
        }
    }

    public GpxActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: GpxActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/GpxActivity$Companion;", "", "<init>", "()V", "newIntent", "Landroid/content/Intent;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent newIntent(Context context) {
            return new Intent(context, (Class<?>) GpxActivity.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        super.bindView();
        GpxActivity gpxActivity = this;
        AppBarLayout root = ((ActivityGpxBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(gpxActivity, root, false, 2, null);
        FrameLayout container = ((ActivityGpxBinding) getViewBinding()).container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        BaseActivity.spacingWithNavigationBar$default(gpxActivity, container, false, 2, null);
        setSupportActionBar(((ActivityGpxBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowTitleEnabled(false);
        }
        ActivityExtensionKt.replaceFragment$default(this, R.id.container, GpxRoutesFragment.INSTANCE.newInstance(), "GpxRoutesFragment", 0, 0, 0, 0, false, 248, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setupRightToolbarButton$default(GpxActivity gpxActivity, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        gpxActivity.setupRightToolbarButton(i, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setupRightToolbarButton(int text, final Function0<Unit> onClickListener) {
        MaterialButton btnRightToolbar = ((ActivityGpxBinding) getViewBinding()).btnRightToolbar;
        Intrinsics.checkNotNullExpressionValue(btnRightToolbar, "btnRightToolbar");
        ViewExtensionKt.show(btnRightToolbar);
        ((ActivityGpxBinding) getViewBinding()).btnRightToolbar.setText(text);
        ((ActivityGpxBinding) getViewBinding()).btnRightToolbar.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.gpx.GpxActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GpxActivity.setupRightToolbarButton$lambda$0(onClickListener, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupRightToolbarButton$lambda$0(Function0 function0, View view) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideRightToolbarButton() {
        if (!isFinishing()) {
            MaterialButton btnRightToolbar = ((ActivityGpxBinding) getViewBinding()).btnRightToolbar;
            Intrinsics.checkNotNullExpressionValue(btnRightToolbar, "btnRightToolbar");
            ViewExtensionKt.hide(btnRightToolbar);
            ((ActivityGpxBinding) getViewBinding()).btnRightToolbar.setOnClickListener(null);
        }
        MaterialButton btnRightToolbar2 = ((ActivityGpxBinding) getViewBinding()).btnRightToolbar;
        Intrinsics.checkNotNullExpressionValue(btnRightToolbar2, "btnRightToolbar");
        ViewExtensionKt.hide(btnRightToolbar2);
        ((ActivityGpxBinding) getViewBinding()).btnRightToolbar.setOnClickListener(null);
    }
}
